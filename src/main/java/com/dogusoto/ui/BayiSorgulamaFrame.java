package com.dogusoto.ui;

import com.dogusoto.data.DataLoader;
import com.dogusoto.model.CarColor;
import com.dogusoto.model.Dealership;
import com.dogusoto.model.Vehicle;
import com.dogusoto.service.InventoryManager;
import com.dogusoto.service.SearchCriteria;
import com.dogusoto.service.SearchService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * Doğuş Otomotiv Bayi ve Araç Sorgulama Grafik Kullanıcı Arayüzü (GUI).
 * 4 ana marka (Volkswagen, Audi, Cupra, Porsche) için özel showroomları ve modelleri listeler.
 * Bayiye tıklandığında Google Maps üzerinde o bayinin resmi showroom sayfasını açar.
 */
public class BayiSorgulamaFrame extends JFrame {
    private final SearchService searchService;
    private final InventoryManager inventoryManager;

    private JComboBox<String> brandCombo;
    private JComboBox<String> modelCombo;
    private JComboBox<String> colorCombo;
    private JComboBox<String> cityCombo;

    private JTable resultTable;
    private DefaultTableModel tableModel;
    private List<Dealership> currentResults;

    public BayiSorgulamaFrame(SearchService searchService, InventoryManager inventoryManager) {
        this.searchService = searchService;
        this.inventoryManager = inventoryManager;

        setTitle("Doğuş Otomotiv - Bayi & Model Sorgulama Sistemi");
        setSize(980, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        performSearch(); // İlk açılışta tüm bayileri listele
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        // Üst Filtre Paneli
        JPanel filterPanel = new JPanel(new GridLayout(2, 5, 8, 8));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Arama ve Filtreleme Kriterleri (Marka / Model / Renk / Şehir)"));

        filterPanel.add(new JLabel("Araç Markası:"));
        filterPanel.add(new JLabel("Araç Modeli:"));
        filterPanel.add(new JLabel("Renk Seçeneği:"));
        filterPanel.add(new JLabel("Bulunduğu Şehir:"));
        filterPanel.add(new JLabel("")); // Boşluk

        brandCombo = new JComboBox<>(new String[]{"Tümü", "Volkswagen", "Audi", "Cupra", "Porsche"});
        modelCombo = new JComboBox<>(new String[]{"Tümü", "Golf", "Tayron", "A5 Sportback", "e-tron GT", "Leon", "Born", "Panamera", "Cayenne Coupé"});
        colorCombo = new JComboBox<>(new String[]{"Tümü", "SIYAH", "MAVI"});
        cityCombo = new JComboBox<>(new String[]{"Tümü", "İstanbul", "Ankara", "İzmir", "Bursa"});

        // Marka değiştiğinde modellere filtre uygula
        brandCombo.addActionListener(e -> updateModelOptions());

        JButton searchButton = new JButton("🔍 Stok Sorgula");
        searchButton.setBackground(new Color(30, 144, 255));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        searchButton.addActionListener(e -> performSearch());

        filterPanel.add(brandCombo);
        filterPanel.add(modelCombo);
        filterPanel.add(colorCombo);
        filterPanel.add(cityCombo);
        filterPanel.add(searchButton);

        add(filterPanel, BorderLayout.NORTH);

        // Orta Tablo Paneli
        String[] columns = {"ID", "Bayi / Showroom Adı", "Şehir", "Adres", "Stok Durumu", "Yetkili Markalar"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        resultTable = new JTable(tableModel);
        resultTable.setRowHeight(30);
        resultTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        resultTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Çift tıklamayla Google Maps açma
        resultTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && resultTable.getSelectedRow() != -1) {
                    openSelectedDealerInMaps();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(resultTable);
        add(scrollPane, BorderLayout.CENTER);

        // Alt Buton ve Bilgi Paneli
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        JLabel infoLabel = new JLabel("💡 İpucu: Listeden bir bayiye çift tıklayarak veya seçip sağdaki butona basarak resmi Google Maps profilini açabilirsiniz.");
        infoLabel.setForeground(new Color(80, 80, 80));

        JButton openMapsButton = new JButton("🗺️ Google Maps'te Bayiyi Aç");
        openMapsButton.setBackground(new Color(46, 139, 87));
        openMapsButton.setForeground(Color.WHITE);
        openMapsButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        openMapsButton.addActionListener(e -> openSelectedDealerInMaps());

        bottomPanel.add(infoLabel, BorderLayout.WEST);
        bottomPanel.add(openMapsButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void updateModelOptions() {
        String selectedBrand = (String) brandCombo.getSelectedItem();
        modelCombo.removeAllItems();
        modelCombo.addItem("Tümü");

        if ("Volkswagen".equalsIgnoreCase(selectedBrand)) {
            modelCombo.addItem("Golf");
            modelCombo.addItem("Tayron");
        } else if ("Audi".equalsIgnoreCase(selectedBrand)) {
            modelCombo.addItem("A5 Sportback");
            modelCombo.addItem("e-tron GT");
        } else if ("Cupra".equalsIgnoreCase(selectedBrand)) {
            modelCombo.addItem("Leon");
            modelCombo.addItem("Born");
        } else if ("Porsche".equalsIgnoreCase(selectedBrand)) {
            modelCombo.addItem("Panamera");
            modelCombo.addItem("Cayenne Coupé");
        } else {
            modelCombo.addItem("Golf");
            modelCombo.addItem("Tayron");
            modelCombo.addItem("A5 Sportback");
            modelCombo.addItem("e-tron GT");
            modelCombo.addItem("Leon");
            modelCombo.addItem("Born");
            modelCombo.addItem("Panamera");
            modelCombo.addItem("Cayenne Coupé");
        }
    }

    private void performSearch() {
        String selectedBrand = (String) brandCombo.getSelectedItem();
        String selectedModel = (String) modelCombo.getSelectedItem();
        String selectedColorStr = (String) colorCombo.getSelectedItem();
        String selectedCity = (String) cityCombo.getSelectedItem();

        CarColor color = null;
        if (!"Tümü".equalsIgnoreCase(selectedColorStr)) {
            color = CarColor.valueOf(selectedColorStr);
        }

        SearchCriteria criteria = new SearchCriteria(
                "Tümü".equalsIgnoreCase(selectedBrand) ? null : selectedBrand,
                "Tümü".equalsIgnoreCase(selectedModel) ? null : selectedModel,
                color,
                "Tümü".equalsIgnoreCase(selectedCity) ? null : selectedCity
        );

        currentResults = searchService.search(criteria);
        tableModel.setRowCount(0);

        for (Dealership dealer : currentResults) {
            String stockInfo;
            if (!"Tümü".equalsIgnoreCase(selectedModel) && color != null) {
                int stock = inventoryManager.getStock(dealer.getId(), selectedModel, color);
                stockInfo = stock + " Adet (" + selectedColorStr + " " + selectedModel + ")";
            } else if (!"Tümü".equalsIgnoreCase(selectedModel)) {
                List<CarColor> colors = inventoryManager.getAvailableColors(dealer.getId(), selectedModel);
                stockInfo = colors.isEmpty() ? "Stok Yok" : colors.size() + " Renk Mevcut";
            } else {
                stockInfo = "Stokta Araç Var";
            }

            tableModel.addRow(new Object[]{
                    dealer.getId(),
                    dealer.getName(),
                    dealer.getLocation().getCity(),
                    dealer.getLocation().getAddress(),
                    stockInfo,
                    String.join(", ", dealer.getAuthorizedBrands())
            });
        }
    }

    private void openSelectedDealerInMaps() {
        int selectedRow = resultTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Lütfen haritada açmak için listeden bir bayi seçin.",
                    "Bayi Seçilmedi",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Dealership dealer = currentResults.get(selectedRow);
        boolean opened = dealer.openInMaps();
        if (opened) {
            JOptionPane.showMessageDialog(this,
                    dealer.getName() + " için resmi Google Maps sayfası açılıyor:\n" + dealer.getGoogleMapsUrl(),
                    "Google Maps Açılıyor",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            List<Vehicle> vehicles = DataLoader.createInitialVehicles();
            List<Dealership> dealerships = DataLoader.createInitialDealerships();
            InventoryManager inventoryManager = DataLoader.createInitialInventory();
            SearchService searchService = new SearchService(dealerships, vehicles, inventoryManager);

            BayiSorgulamaFrame frame = new BayiSorgulamaFrame(searchService, inventoryManager);
            frame.setVisible(true);
        });
    }
}
