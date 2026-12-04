package com.dogusoto.ui;

import com.dogusoto.data.DataLoader;
import com.dogusoto.model.*;
import com.dogusoto.service.InventoryManager;
import com.dogusoto.service.SearchCriteria;
import com.dogusoto.service.SearchService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.net.URL;
import java.util.*;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Doğuş Otomotiv Kurumsal Web Portalı Arayüzü.
 * Sunum notu: Swing kütüphanesindeki JFrame sınıfından kalıtım (extends) alarak masaüstü penceremizi oluşturduk.
 * İçeride BorderLayout, JPanel, JTable, JEditorPane gibi görsel bileşenler ve SearchService/InventoryManager servisleri çalışıyor.
 */
public class DogusOtoPortalFrame extends JFrame {

    private final SearchService searchService;
    private final InventoryManager inventoryManager;
    // Hızlı arama yapmak için marka ve araç nesnelerini Map (anahtar-değer) yapısında tutuyoruz
    private final Map<String, Brand> brandsMap;
    private final Map<String, Vehicle> vehiclesMap;

    // Aktif seçim durumu
    private String selectedBrand = "Cupra";
    private String selectedModel = "Born";
    private String selectedTrimName = "e-Boost Pack";
    private CarColor selectedColor = CarColor.SIYAH;
    private String selectedAngle = "side"; // side, front, rear, interior
    private String selectedCity = "Tümü";

    // Arayüz bileşenleri
    private JPanel brandButtonContainer;
    private JPanel carGalleryPanel;
    private JPanel trimButtonsPanel;
    private JPanel angleButtonsPanel;
    private JLabel mainCarImageLabel;
    private JEditorPane brandInfoPane;
    private JEditorPane vehicleSpecsPane;
    private JRadioButton blackColorRadio;
    private JRadioButton blueColorRadio;
    private JComboBox<String> cityFilterComboBox;
    private JTable stockTable;
    private DefaultTableModel tableModel;
    private JLabel resultStatusLabel;
    private List<Dealership> currentFilteredDealers;

    // Kurumsal Renk Paleti
    private static final Color DOGUS_NAVY = new Color(10, 30, 60);       // Kurumsal Lacivert
    private static final Color DOGUS_BLUE = new Color(0, 102, 204);      // Doğuş Mavi
    private static final Color BG_LIGHT = new Color(245, 247, 250);      // Sayfa Arka Planı
    private static final Color CARD_BG = Color.WHITE;                    // Kart Arka Planı
    private static final Color ACCENT_GREEN = new Color(34, 139, 34);    // Başarı Yeşili
    private static final Color BORDER_GRAY = new Color(225, 230, 238);

    public DogusOtoPortalFrame(SearchService searchService, InventoryManager inventoryManager) {
        this.searchService = searchService;
        this.inventoryManager = inventoryManager;

        this.brandsMap = DataLoader.createInitialBrands().stream()
                .collect(Collectors.toMap(Brand::getName, Function.identity()));

        this.vehiclesMap = DataLoader.createInitialVehicles().stream()
                .collect(Collectors.toMap(Vehicle::getModel, Function.identity()));

        initFrameSettings();
        buildUI();

        // Başlangıç seçimi
        onBrandSelected("Cupra");
    }

    private void initFrameSettings() {
        setTitle("Doğuş Otomotiv - Görsel Araç, Paket & Bayi Stok Portalı");
        setSize(1380, 880);
        setMinimumSize(new Dimension(1200, 780));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void buildUI() {
        JPanel rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(BG_LIGHT);

        rootPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        rootPanel.add(createMainContentPanel(), BorderLayout.CENTER);
        rootPanel.add(createFooterPanel(), BorderLayout.SOUTH);

        setContentPane(rootPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(DOGUS_NAVY);
        headerPanel.setBorder(new EmptyBorder(12, 25, 12, 25));

        JPanel brandLogoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        brandLogoPanel.setOpaque(false);

        JLabel logoText = new JLabel("DOĞUŞ OTOMOTİV");
        logoText.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logoText.setForeground(Color.WHITE);

        JLabel subText = new JLabel("|  Resmi Görsel Araç & Paket Stok Platformu");
        subText.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subText.setForeground(new Color(180, 200, 220));

        brandLogoPanel.add(logoText);
        brandLogoPanel.add(subText);
        headerPanel.add(brandLogoPanel, BorderLayout.WEST);

        JPanel navMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        navMenuPanel.setOpaque(false);

        navMenuPanel.add(createMockNavButton("Hakkımızda"));
        navMenuPanel.add(createMockNavButton("Markalarımız"));
        navMenuPanel.add(createMockNavButton("Sürdürülebilirlik"));
        navMenuPanel.add(createMockNavButton("Yatırımcı İlişkileri"));
        navMenuPanel.add(createMockNavButton("İletişim"));

        JButton activeServiceBtn = new JButton("● Donanım & Stok Sorgulama (Aktif)");
        activeServiceBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        activeServiceBtn.setForeground(Color.WHITE);
        activeServiceBtn.setBackground(DOGUS_BLUE);
        activeServiceBtn.setFocusPainted(false);
        activeServiceBtn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(51, 153, 255), 1, true),
                new EmptyBorder(6, 12, 6, 12)
        ));
        navMenuPanel.add(activeServiceBtn);

        headerPanel.add(navMenuPanel, BorderLayout.EAST);
        return headerPanel;
    }

    private JButton createMockNavButton(String title) {
        JButton btn = new JButton(title);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btn.setForeground(new Color(210, 225, 245));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "'" + title + "' bölümü Doğuş Otomotiv kurumsal web sitesi vitrini amacıyla eklenmiştir.\n\n" +
                        "Şu an aktif modül: 'Görsel Donanım Paketi & Stok Sorgulama' sistemidir.",
                "Doğuş Otomotiv Kurumsal",
                JOptionPane.INFORMATION_MESSAGE));

        return btn;
    }

    private JPanel createMainContentPanel() {
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        contentPanel.setBackground(BG_LIGHT);
        contentPanel.setBorder(new EmptyBorder(14, 18, 14, 18));

        // SOL PANEL: Marka Logoları, Açı Galerisi, Donanım Paketleri & Detaylar
        contentPanel.add(createLeftPanel());

        // SAĞ PANEL: Seçilen Pakete Göre Stoktaki Bayiler & Google Maps
        contentPanel.add(createRightStockAndMapPanel());

        return contentPanel;
    }

    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(BG_LIGHT);

        // 1. MARKA LOGOLARI (Logolar yazının üstünde)
        JPanel brandSection = new JPanel(new BorderLayout(5, 5));
        brandSection.setBackground(CARD_BG);
        brandSection.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));

        JLabel brandSectionTitle = new JLabel("1. Marka Seçimi (Logolar)");
        brandSectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        brandSectionTitle.setForeground(DOGUS_NAVY);
        brandSection.add(brandSectionTitle, BorderLayout.NORTH);

        brandButtonContainer = new JPanel(new GridLayout(1, 4, 10, 0));
        brandButtonContainer.setOpaque(false);
        brandSection.add(brandButtonContainer, BorderLayout.CENTER);

        leftPanel.add(brandSection);
        leftPanel.add(Box.createVerticalStrut(10));

        // 2. MODEL VE FARKLI AÇILARDA FOTOĞRAF GALERİSİ
        JPanel gallerySection = new JPanel(new BorderLayout(5, 5));
        gallerySection.setBackground(CARD_BG);
        gallerySection.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));

        JPanel galleryHeader = new JPanel(new BorderLayout());
        galleryHeader.setOpaque(false);

        JLabel galleryTitle = new JLabel("2. Araç Modeli ve Kamera Açıları");
        galleryTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        galleryTitle.setForeground(DOGUS_NAVY);

        // Renk Seçimi
        JPanel colorPalette = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        colorPalette.setOpaque(false);
        colorPalette.add(new JLabel("Renk:"));

        blackColorRadio = new JRadioButton("⬛ Siyah", true);
        blueColorRadio = new JRadioButton("🟦 Mavi");
        blackColorRadio.setFont(new Font("Segoe UI", Font.BOLD, 12));
        blueColorRadio.setFont(new Font("Segoe UI", Font.BOLD, 12));
        blackColorRadio.setOpaque(false);
        blueColorRadio.setOpaque(false);

        ButtonGroup colorGroup = new ButtonGroup();
        colorGroup.add(blackColorRadio);
        colorGroup.add(blueColorRadio);

        blackColorRadio.addActionListener(e -> {
            selectedColor = CarColor.SIYAH;
            updateMainCarImage();
            refreshCarGalleryMini();
            updateVehicleSpecs();
            updateStockResults();
        });

        blueColorRadio.addActionListener(e -> {
            selectedColor = CarColor.MAVI;
            updateMainCarImage();
            refreshCarGalleryMini();
            updateVehicleSpecs();
            updateStockResults();
        });

        colorPalette.add(blackColorRadio);
        colorPalette.add(blueColorRadio);

        galleryHeader.add(galleryTitle, BorderLayout.WEST);
        galleryHeader.add(colorPalette, BorderLayout.EAST);
        gallerySection.add(galleryHeader, BorderLayout.NORTH);

        // Model Seçim Butonları / Mini Galeri
        carGalleryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        carGalleryPanel.setOpaque(false);

        // Büyük Araç Görseli
        mainCarImageLabel = new JLabel();
        mainCarImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainCarImageLabel.setPreferredSize(new Dimension(320, 175));

        // Açı Butonları (Ön, Yan, Arka, Kokpit)
        angleButtonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        angleButtonsPanel.setOpaque(false);

        JPanel imageAndAnglesContainer = new JPanel(new BorderLayout());
        imageAndAnglesContainer.setOpaque(false);
        imageAndAnglesContainer.add(carGalleryPanel, BorderLayout.NORTH);
        imageAndAnglesContainer.add(mainCarImageLabel, BorderLayout.CENTER);
        imageAndAnglesContainer.add(angleButtonsPanel, BorderLayout.SOUTH);

        gallerySection.add(imageAndAnglesContainer, BorderLayout.CENTER);
        leftPanel.add(gallerySection);
        leftPanel.add(Box.createVerticalStrut(10));

        // 3. DONANIM PAKETLERİ (TRIMS) & FİYATLAR
        JPanel trimSection = new JPanel(new BorderLayout(5, 5));
        trimSection.setBackground(CARD_BG);
        trimSection.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));

        JLabel trimTitle = new JLabel("3. Donanım Paketi Seçimi (Pakete Göre Stok Değişir)");
        trimTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        trimTitle.setForeground(DOGUS_NAVY);
        trimSection.add(trimTitle, BorderLayout.NORTH);

        trimButtonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        trimButtonsPanel.setOpaque(false);
        trimSection.add(trimButtonsPanel, BorderLayout.CENTER);

        leftPanel.add(trimSection);
        leftPanel.add(Box.createVerticalStrut(10));

        // 4. MARKA VE ARAÇ BİLGİ KARTLARI
        JPanel infoSection = new JPanel(new GridLayout(2, 1, 0, 8));
        infoSection.setBackground(CARD_BG);
        infoSection.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));

        brandInfoPane = new JEditorPane("text/html", "");
        brandInfoPane.setEditable(false);
        brandInfoPane.setBackground(CARD_BG);

        vehicleSpecsPane = new JEditorPane("text/html", "");
        vehicleSpecsPane.setEditable(false);
        vehicleSpecsPane.setBackground(CARD_BG);

        infoSection.add(new JScrollPane(brandInfoPane));
        infoSection.add(new JScrollPane(vehicleSpecsPane));

        leftPanel.add(infoSection);

        return leftPanel;
    }

    private JPanel createRightStockAndMapPanel() {
        JPanel rightPanel = new JPanel(new BorderLayout(0, 10));
        rightPanel.setBackground(CARD_BG);
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(14, 16, 14, 16)
        ));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel panelTitle = new JLabel("4. Adım: Bu Pakette Stok Bulunan Bayiler (Google Maps)");
        panelTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panelTitle.setForeground(DOGUS_NAVY);

        JPanel filterCityPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        filterCityPanel.setOpaque(false);
        filterCityPanel.add(new JLabel("Şehir Filtrele:"));

        List<String> cities = searchService.getDealerships().stream()
                .map(d -> d.getLocation().getCity())
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        cityFilterComboBox = new JComboBox<>();
        cityFilterComboBox.addItem("Tümü");
        for (String c : cities) {
            cityFilterComboBox.addItem(c);
        }
        cityFilterComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cityFilterComboBox.addActionListener(e -> {
            selectedCity = (String) cityFilterComboBox.getSelectedItem();
            updateStockResults();
        });
        filterCityPanel.add(cityFilterComboBox);

        headerPanel.add(panelTitle, BorderLayout.WEST);
        headerPanel.add(filterCityPanel, BorderLayout.EAST);
        rightPanel.add(headerPanel, BorderLayout.NORTH);

        String[] columns = {"Yetkili Showroom / Bayi Adı", "Şehir", "Paket Stok Durumu", "İlçe / Adres"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        stockTable = new JTable(tableModel);
        stockTable.setRowHeight(34);
        stockTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        stockTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stockTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        stockTable.getTableHeader().setBackground(new Color(240, 244, 248));

        DefaultTableCellRenderer stockRenderer = new DefaultTableCellRenderer();
        stockRenderer.setForeground(ACCENT_GREEN);
        stockRenderer.setFont(new Font("Segoe UI", Font.BOLD, 13));
        stockTable.getColumnModel().getColumn(2).setCellRenderer(stockRenderer);

        stockTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && stockTable.getSelectedRow() != -1) {
                    openSelectedDealerInMaps();
                }
            }
        });

        rightPanel.add(new JScrollPane(stockTable), BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new BorderLayout(10, 5));
        actionPanel.setOpaque(false);

        resultStatusLabel = new JLabel("Lütfen seçim yapınız.");
        resultStatusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        resultStatusLabel.setForeground(new Color(100, 100, 100));

        JButton openMapsBtn = new JButton("🗺️ Seçilen Bayiyi Google Maps'te Aç");
        openMapsBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        openMapsBtn.setBackground(DOGUS_BLUE);
        openMapsBtn.setForeground(Color.WHITE);
        openMapsBtn.setFocusPainted(false);
        openMapsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        openMapsBtn.setBorder(new EmptyBorder(8, 16, 8, 16));
        openMapsBtn.addActionListener(e -> openSelectedDealerInMaps());

        actionPanel.add(resultStatusLabel, BorderLayout.WEST);
        actionPanel.add(openMapsBtn, BorderLayout.EAST);

        rightPanel.add(actionPanel, BorderLayout.SOUTH);
        return rightPanel;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setBackground(DOGUS_NAVY);
        footer.setBorder(new EmptyBorder(8, 0, 8, 0));

        JLabel footerText = new JLabel("© 2026 Doğuş Otomotiv Servis ve Ticaret A.Ş. | Java OOP Projesi - Seher Berra Demirel");
        footerText.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerText.setForeground(new Color(180, 200, 220));
        footer.add(footerText);

        return footer;
    }

    // ==========================================
    // ETKİLEŞİM VE İŞ MANTIĞI
    // ==========================================

    private void onBrandSelected(String brand) {
        this.selectedBrand = brand;

        if ("Volkswagen".equalsIgnoreCase(brand)) selectedModel = "Golf";
        else if ("Audi".equalsIgnoreCase(brand)) selectedModel = "A5 Sportback";
        else if ("Cupra".equalsIgnoreCase(brand)) selectedModel = "Born";
        else if ("Porsche".equalsIgnoreCase(brand)) selectedModel = "Panamera";

        Vehicle v = vehiclesMap.get(selectedModel);
        if (v != null && v.getDefaultTrim() != null) {
            selectedTrimName = v.getDefaultTrim().getName();
        }

        refreshBrandButtons();
        refreshCarGalleryMini();
        refreshAngleButtons();
        refreshTrimButtons();
        updateMainCarImage();
        updateBrandInfo();
        updateVehicleSpecs();
        updateStockResults();
    }

    /**
     * Marka Butonları (Logo yazının üstünde)
     */
    private void refreshBrandButtons() {
        brandButtonContainer.removeAll();
        String[] brands = {"Volkswagen", "Audi", "Cupra", "Porsche"};

        for (String brand : brands) {
            JButton btn = new JButton();
            btn.setLayout(new BorderLayout(0, 4));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            boolean isSelected = brand.equalsIgnoreCase(selectedBrand);

            // Logo İkonu (Yazının Üstünde)
            ImageIcon logoIcon = loadBrandLogo(brand);
            JLabel iconLabel = new JLabel(logoIcon, SwingConstants.CENTER);

            // Marka Adı (Yazı)
            JLabel nameLabel = new JLabel(brand.toUpperCase(), SwingConstants.CENTER);
            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            nameLabel.setForeground(isSelected ? Color.WHITE : DOGUS_NAVY);

            btn.add(iconLabel, BorderLayout.CENTER);
            btn.add(nameLabel, BorderLayout.SOUTH);

            if (isSelected) {
                btn.setBackground(DOGUS_BLUE);
                btn.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(DOGUS_NAVY, 2, true),
                        new EmptyBorder(6, 4, 6, 4)
                ));
            } else {
                btn.setBackground(Color.WHITE);
                btn.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(BORDER_GRAY, 1, true),
                        new EmptyBorder(6, 4, 6, 4)
                ));
            }

            btn.addActionListener(e -> onBrandSelected(brand));
            brandButtonContainer.add(btn);
        }
        brandButtonContainer.revalidate();
        brandButtonContainer.repaint();
    }

    private ImageIcon loadBrandLogo(String brand) {
        String slug = brand.toLowerCase();
        String file = "brand_logo_" + slug + ".png";
        return loadImageSafely(file, 130, 52);
    }

    /**
     * Seçilen markanın modelleri
     */
    private void refreshCarGalleryMini() {
        carGalleryPanel.removeAll();

        List<Vehicle> brandVehicles = searchService.getVehicles().stream()
                .filter(v -> v.getBrand().equalsIgnoreCase(selectedBrand))
                .collect(Collectors.toList());

        for (Vehicle v : brandVehicles) {
            boolean isSelected = v.getModel().equalsIgnoreCase(selectedModel);

            JButton modelBtn = new JButton((isSelected ? "✔ " : "") + v.getModel());
            modelBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            modelBtn.setFocusPainted(false);
            modelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            if (isSelected) {
                modelBtn.setBackground(DOGUS_BLUE);
                modelBtn.setForeground(Color.WHITE);
                modelBtn.setBorder(new EmptyBorder(6, 14, 6, 14));
            } else {
                modelBtn.setBackground(new Color(240, 244, 250));
                modelBtn.setForeground(DOGUS_NAVY);
                modelBtn.setBorder(new EmptyBorder(6, 14, 6, 14));
            }

            modelBtn.addActionListener(e -> {
                selectedModel = v.getModel();
                if (v.getDefaultTrim() != null) {
                    selectedTrimName = v.getDefaultTrim().getName();
                }
                refreshCarGalleryMini();
                refreshTrimButtons();
                updateMainCarImage();
                updateVehicleSpecs();
                updateStockResults();
            });

            carGalleryPanel.add(modelBtn);
        }

        carGalleryPanel.revalidate();
        carGalleryPanel.repaint();
    }

    /**
     * Farklı kamera açıları (Ön, Yan, Arka, Kokpit)
     */
    private void refreshAngleButtons() {
        angleButtonsPanel.removeAll();

        String[][] angles = {
                {"side", "📐 Yan Profil"},
                {"front", "📸 Ön Çapraz"},
                {"rear", "🔍 Arka Çapraz"},
                {"interior", "💺 Kokpit & İç Mekan"}
        };

        for (String[] angle : angles) {
            String code = angle[0];
            String label = angle[1];
            boolean isSelected = code.equalsIgnoreCase(selectedAngle);

            JButton btn = new JButton(label);
            btn.setFont(new Font("Segoe UI", isSelected ? Font.BOLD : Font.PLAIN, 11));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            if (isSelected) {
                btn.setBackground(DOGUS_NAVY);
                btn.setForeground(Color.WHITE);
                btn.setBorder(new EmptyBorder(5, 10, 5, 10));
            } else {
                btn.setBackground(new Color(240, 243, 248));
                btn.setForeground(new Color(60, 70, 85));
                btn.setBorder(new EmptyBorder(5, 10, 5, 10));
            }

            btn.addActionListener(e -> {
                selectedAngle = code;
                refreshAngleButtons();
                updateMainCarImage();
            });

            angleButtonsPanel.add(btn);
        }

        angleButtonsPanel.revalidate();
        angleButtonsPanel.repaint();
    }

    /**
     * Donanım Paketleri (Trims) Butonları
     */
    private void refreshTrimButtons() {
        trimButtonsPanel.removeAll();

        Vehicle vehicle = vehiclesMap.get(selectedModel);
        if (vehicle != null) {
            for (Trim trim : vehicle.getTrims()) {
                boolean isSelected = trim.getName().equalsIgnoreCase(selectedTrimName);

                JButton trimBtn = new JButton(String.format(" %s - %,.0f TL ", trim.getName(), trim.getPrice()));
                trimBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
                trimBtn.setFocusPainted(false);
                trimBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

                if (isSelected) {
                    trimBtn.setBackground(new Color(0, 128, 80)); // Yeşil vurgulu
                    trimBtn.setForeground(Color.WHITE);
                    trimBtn.setBorder(new EmptyBorder(7, 12, 7, 12));
                } else {
                    trimBtn.setBackground(new Color(242, 245, 250));
                    trimBtn.setForeground(DOGUS_NAVY);
                    trimBtn.setBorder(BorderFactory.createCompoundBorder(
                            new LineBorder(BORDER_GRAY, 1, true),
                            new EmptyBorder(6, 11, 6, 11)
                    ));
                }

                trimBtn.addActionListener(e -> {
                    selectedTrimName = trim.getName();
                    refreshTrimButtons();
                    updateVehicleSpecs();
                    updateStockResults();
                });

                trimButtonsPanel.add(trimBtn);
            }
        }

        trimButtonsPanel.revalidate();
        trimButtonsPanel.repaint();
    }

    private void updateMainCarImage() {
        String slug = getModelSlug(selectedModel);
        String colorStr = (selectedColor == CarColor.SIYAH) ? "siyah" : "mavi";
        String fileName = slug + "_" + colorStr + "_" + selectedAngle + ".png";

        ImageIcon icon = loadImageSafely(fileName, 320, 180);
        if (icon != null) {
            mainCarImageLabel.setIcon(icon);
            mainCarImageLabel.setText("");
        } else {
            mainCarImageLabel.setIcon(null);
            mainCarImageLabel.setText("[ " + selectedModel + " - " + selectedAngle + " ]");
        }
    }

    private ImageIcon loadImageSafely(String fileName, int width, int height) {
        // .png istendi ama .jpg/.jpeg de olabilir — tüm uzantıları dene
        String base = fileName.endsWith(".png") ? fileName.substring(0, fileName.length() - 4) : fileName;
        String[] candidates = { base + ".png", base + ".jpg", base + ".jpeg" };

        for (String name : candidates) {
            // 1) Classpath (target/classes/images/)
            URL res = getClass().getResource("/images/" + name);
            if (res != null) {
                Image img = new ImageIcon(res).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }

            // 2) Relative path
            File f = new File("src/main/resources/images/" + name);
            if (f.exists()) {
                Image img = new ImageIcon(f.getAbsolutePath()).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }

            // 3) Absolute path
            File fAbs = new File("C:/Users/HP/.gemini/antigravity/scratch/dogus-bayi-projesi/src/main/resources/images/" + name);
            if (fAbs.exists()) {
                Image img = new ImageIcon(fAbs.getAbsolutePath()).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        }

        return null;
    }

    private String getModelSlug(String modelName) {
        if (modelName == null) return "golf";
        return switch (modelName.toLowerCase()) {
            case "leon" -> "leon";
            case "born" -> "born";
            case "panamera" -> "panamera";
            case "cayenne coupé", "cayenne coupe" -> "cayenne_coupe";
            case "a5 sportback" -> "a5_sportback";
            case "e-tron gt" -> "e-tron_gt";
            case "tayron" -> "tayron";
            default -> "golf";
        };
    }

    private void updateBrandInfo() {
        Brand brand = brandsMap.get(selectedBrand);
        if (brand != null) {
            String html = String.format(
                    "<html><body style='font-family:Segoe UI, sans-serif; font-size:11px; color:#222; margin:3px;'>" +
                            "<div style='font-size:13px; font-weight:bold; color:#0A192F;'>%s</div>" +
                            "<div style='color:#0066CC; font-style:italic;'>\"%s\"</div>" +
                            "<div style='margin-top:2px;'><b>Menşei:</b> %s</div>" +
                            "<p style='margin-top:2px;'>%s</p>" +
                            "<div style='background-color:#EBF3FA; padding:4px; border-left:3px solid #0066CC; margin-top:2px;'>" +
                            "<b>Doğuş Otomotiv Distribütörlüğü:</b> %s" +
                            "</div>" +
                            "</body></html>",
                    brand.getName(),
                    brand.getSlogan(),
                    brand.getOrigin(),
                    brand.getDescription(),
                    brand.getDogusInfo()
            );
            brandInfoPane.setText(html);
        }
    }

    private void updateVehicleSpecs() {
        Vehicle vehicle = vehiclesMap.get(selectedModel);
        if (vehicle != null) {
            Trim trim = vehicle.getTrim(selectedTrimName);
            double price = trim != null ? trim.getPrice() : vehicle.getBasePrice();
            double tax = (vehicle instanceof ElectricVehicle) ? price * 0.1 : price * 0.5;

            String featuresHtml = "";
            if (trim != null && !trim.getKeyFeatures().isEmpty()) {
                featuresHtml = "<div style='margin-top:4px;'><b>Paket Donanımları:</b> " +
                        String.join(" • ", trim.getKeyFeatures()) + "</div>";
            }

            String chargeableExtra = "";
            if (vehicle instanceof Chargeable c) {
                chargeableExtra = String.format(
                        "<div style='color:#007E33; font-weight:bold; margin-top:2px;'>" +
                                "⚡ %s Batarya Kapasitesi | %d km Menzil (Elektrikli)</div>",
                        c.getBatteryKwh() + " kWh",
                        c.getRangeKm()
                );
            }

            String colorLabel = (selectedColor == CarColor.SIYAH) ? "Siyah" : "Mavi";

            String specsHtml = String.format(
                    "<html><body style='font-family:Segoe UI, sans-serif; font-size:11px; color:#222; margin:3px;'>" +
                            "<div style='font-size:13px; font-weight:bold; color:#0A192F;'>%s %s - %s Paketi (%s)</div>" +
                            "<div style='color:#666;'>Kasa Tipi: <b>%s</b> | Motor/Güç: <b>%s</b></div>" +
                            "%s" +
                            "%s" +
                            "<div style='margin-top:4px; font-size:12px; background:#F5F8FC; padding:4px; border-radius:4px;'>" +
                            "Paket Fiyatı: <b style='color:#0066CC;'>%,.0f TL</b> | Simülasyon Vergisi: <b>%,.0f TL</b>" +
                            "</div>" +
                            "</body></html>",
                    vehicle.getBrand(),
                    vehicle.getModel(),
                    trim != null ? trim.getName() : "Standart",
                    colorLabel,
                    vehicle.getBodyType(),
                    vehicle.getSpecs(),
                    chargeableExtra,
                    featuresHtml,
                    price,
                    tax
            );
            vehicleSpecsPane.setText(specsHtml);
        }
    }

    /**
     * Sunum notu: Kullanıcı arayüzden marka/model/paket/renk veya şehir değiştirdiğinde bu metot tetiklenir.
     * SearchCriteria nesnesi oluşturup SearchService.search() ile filtreler ve JTable (tableModel) satırlarını yeniler.
     */
    private void updateStockResults() {
        SearchCriteria criteria = new SearchCriteria(
                selectedBrand,
                selectedModel,
                selectedTrimName,
                selectedColor,
                "Tümü".equalsIgnoreCase(selectedCity) ? null : selectedCity
        );

        List<Dealership> matchedDealers = searchService.search(criteria);

        // Stream filter ile sadece seçili pakette stoğu 0'dan büyük olan bayileri bırakıyoruz
        currentFilteredDealers = matchedDealers.stream()
                .filter(d -> inventoryManager.getStock(d.getId(), selectedModel, selectedTrimName, selectedColor) > 0)
                .collect(Collectors.toList());

        // Tabloyu temizleyip (setRowCount(0)) eşleşen yeni satırları for-each ile ekliyoruz
        tableModel.setRowCount(0);

        String colorName = (selectedColor == CarColor.SIYAH) ? "Siyah" : "Mavi";

        if (currentFilteredDealers.isEmpty()) {
            resultStatusLabel.setText(String.format("❌ %s paketinde ve %s renginde %s %s için stok bulunamadı.",
                    selectedTrimName, colorName, selectedBrand, selectedModel));
        } else {
            resultStatusLabel.setText(String.format("✅ %d adet yetkili bayide %s %s [%s Paketi - %s] stoğu mevcut.",
                    currentFilteredDealers.size(), selectedBrand, selectedModel, selectedTrimName, colorName));

            for (Dealership dealer : currentFilteredDealers) {
                int stockCount = inventoryManager.getStock(dealer.getId(), selectedModel, selectedTrimName, selectedColor);
                tableModel.addRow(new Object[]{
                        dealer.getName(),
                        dealer.getLocation().getCity(),
                        "✅ " + stockCount + " Adet (" + selectedTrimName + ")",
                        dealer.getLocation().getAddress()
                });
            }
        }
    }

    private void openSelectedDealerInMaps() {
        int selectedRow = stockTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Lütfen haritada açmak için listedeki bir bayiye tıklayınız.",
                    "Bayi Seçilmedi",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Dealership dealer = currentFilteredDealers.get(selectedRow);
        boolean opened = dealer.openInMaps();
        if (opened) {
            JOptionPane.showMessageDialog(this,
                    dealer.getName() + " Google Maps sayfası açılıyor:\n\n" +
                            "Adres: " + dealer.getLocation().getAddress() + "\n" +
                            "Bağlantı: " + dealer.getGoogleMapsUrl(),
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

            DogusOtoPortalFrame frame = new DogusOtoPortalFrame(searchService, inventoryManager);
            frame.setVisible(true);
        });
    }
}
