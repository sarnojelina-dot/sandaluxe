package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class HomeForm extends javax.swing.JFrame {
    private javax.swing.JPanel bound_productHost;
    private javax.swing.JButton bound_shopButton;
    private javax.swing.JButton bound_viewButton;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_productHost = Bindings.get(getContentPane(), "sandaluxe.productHost", javax.swing.JPanel.class, () -> new javax.swing.JPanel());
        bound_shopButton = Bindings.get(getContentPane(), "sandaluxe.shopButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_viewButton = Bindings.get(getContentPane(), "sandaluxe.viewButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
    }

    private Session s;
    public HomeForm() {
        initComponents();
        bindControls();
        
        
    }
    HomeForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Home"); }
    private void setup() throws Exception{
        List<List<Product>> groups=ProductCardForm.groups(s.store.products(),"","All categories","All sizes");
        ProductCardForm.fill(bound_productHost,s,groups,0,4);UI.action(bound_shopButton,this,()->s.go("Shop"));UI.action(bound_viewButton,this,()->s.go("Shop"));
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Home", false); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        heroBrand = new javax.swing.JLabel();
        heroTitle = new javax.swing.JLabel();
        heroSub = new javax.swing.JLabel();
        shopButton = new javax.swing.JButton();
        heroImage = new javax.swing.JLabel();
        heroPanel = new javax.swing.JPanel();
        featured = new javax.swing.JLabel();
        viewButton = new javax.swing.JButton();
        productHost = new javax.swing.JPanel();
        productCard1 = new javax.swing.JPanel();
        photo1 = new javax.swing.JLabel();
        nameLabel1 = new javax.swing.JLabel();
        priceLabel1 = new javax.swing.JLabel();
        stockLabel1 = new javax.swing.JLabel();
        addButton1 = new javax.swing.JButton();
        productCard2 = new javax.swing.JPanel();
        photo2 = new javax.swing.JLabel();
        nameLabel2 = new javax.swing.JLabel();
        priceLabel2 = new javax.swing.JLabel();
        stockLabel2 = new javax.swing.JLabel();
        addButton2 = new javax.swing.JButton();
        productCard3 = new javax.swing.JPanel();
        photo3 = new javax.swing.JLabel();
        nameLabel3 = new javax.swing.JLabel();
        priceLabel3 = new javax.swing.JLabel();
        stockLabel3 = new javax.swing.JLabel();
        addButton3 = new javax.swing.JButton();
        productCard4 = new javax.swing.JPanel();
        photo4 = new javax.swing.JLabel();
        nameLabel4 = new javax.swing.JLabel();
        priceLabel4 = new javax.swing.JLabel();
        stockLabel4 = new javax.swing.JLabel();
        addButton4 = new javax.swing.JButton();
        sideSidebarArt = new javax.swing.JLabel();
        sideSidebar = new javax.swing.JPanel();
        sideBrand = new javax.swing.JLabel();
        sideUserLabel = new javax.swing.JLabel();
        sideModeLabel = new javax.swing.JLabel();
        sideNav0 = new javax.swing.JButton();
        sideNav1 = new javax.swing.JButton();
        sideNav2 = new javax.swing.JButton();
        sideNav3 = new javax.swing.JButton();
        sideNav4 = new javax.swing.JButton();
        sideNav5 = new javax.swing.JButton();
        sideNav6 = new javax.swing.JButton();
        sideLogoutButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Home");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(null);

        titleLabel.setText("Home");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel);
        titleLabel.setBounds(244, 22, 980, 42);

        subLabel.setText("Explore the SANDALUXE collection.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel);
        subLabel.setBounds(246, 66, 980, 24);

        heroBrand.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        heroBrand.setForeground(new java.awt.Color(244, 199, 213));
        heroBrand.setText("SANDALUXE");
        heroBrand.setName("sandaluxe.heroBrand"); // NOI18N
        workspacePanel.add(heroBrand);
        heroBrand.setBounds(264, 122, 450, 26);

        heroTitle.setText("NEW COLLECTION");
        heroTitle.setFont(new java.awt.Font("SansSerif", 1, 37)); // NOI18N
        heroTitle.setForeground(new java.awt.Color(255, 255, 255));
        heroTitle.setName("sandaluxe.heroTitle"); // NOI18N
        workspacePanel.add(heroTitle);
        heroTitle.setBounds(264, 159, 470, 55);

        heroSub.setText("Modern fits. Everyday essentials.");
        heroSub.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        heroSub.setForeground(new java.awt.Color(255, 255, 255));
        heroSub.setName("sandaluxe.heroSub"); // NOI18N
        workspacePanel.add(heroSub);
        heroSub.setBounds(266, 224, 450, 30);

        shopButton.setText("Shop now  →");
        shopButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        shopButton.setBackground(new java.awt.Color(244, 199, 213));
        shopButton.setForeground(new java.awt.Color(94, 47, 67));
        shopButton.setFocusPainted(false);
        shopButton.setBorderPainted(false);
        shopButton.setName("sandaluxe.shopButton"); // NOI18N
        workspacePanel.add(shopButton);
        shopButton.setBounds(266, 278, 190, 40);

        heroImage.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        heroImage.setForeground(new java.awt.Color(94, 47, 67));
        heroImage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        heroImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_hero_518x226.jpg"))); // NOI18N
        heroImage.setName("sandaluxe.heroImage"); // NOI18N
        workspacePanel.add(heroImage);
        heroImage.setBounds(718, 108, 518, 226);

        heroPanel.setBackground(new java.awt.Color(94, 47, 67));
        heroPanel.setName("sandaluxe.heroPanel"); // NOI18N
        heroPanel.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(heroPanel);
        heroPanel.setBounds(240, 110, 992, 226);

        featured.setText("Featured products");
        featured.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
        featured.setForeground(new java.awt.Color(94, 47, 67));
        featured.setName("sandaluxe.featured"); // NOI18N
        workspacePanel.add(featured);
        featured.setBounds(244, 352, 620, 39);

        viewButton.setText("View all  →");
        viewButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        viewButton.setBackground(new java.awt.Color(235, 231, 226));
        viewButton.setForeground(new java.awt.Color(94, 47, 67));
        viewButton.setFocusPainted(false);
        viewButton.setBorderPainted(false);
        viewButton.setName("sandaluxe.viewButton"); // NOI18N
        workspacePanel.add(viewButton);
        viewButton.setBounds(1080, 351, 156, 38);

        productHost.setBackground(new java.awt.Color(255, 244, 247));
        productHost.setName("sandaluxe.productHost"); // NOI18N
        productHost.setLayout(null);
        
        productCard1.setBackground(new java.awt.Color(255, 255, 255));
        productCard1.setName("sandaluxe.productCard1");
        productCard1.setLayout(null);
        photo1.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo1.setForeground(new java.awt.Color(94, 47, 67));
        photo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product1.jpg"))); // NOI18N
        photo1.setName("sandaluxe.photo1"); // NOI18N
        productCard1.add(photo1);
        photo1.setBounds(8, 7, 223, 168);
        nameLabel1.setText("Pearl Bow Slides");
        nameLabel1.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel1.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel1.setName("sandaluxe.nameLabel1"); // NOI18N
        productCard1.add(nameLabel1);
        nameLabel1.setBounds(10, 183, 219, 24);
        priceLabel1.setText("₱799.00");
        priceLabel1.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel1.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel1.setName("sandaluxe.priceLabel1"); // NOI18N
        productCard1.add(priceLabel1);
        priceLabel1.setBounds(10, 214, 138, 20);
        stockLabel1.setText("In stock");
        stockLabel1.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel1.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel1.setName("sandaluxe.stockLabel1"); // NOI18N
        productCard1.add(stockLabel1);
        stockLabel1.setBounds(151, 214, 78, 20);
        addButton1.setText("Add to Cart");
        addButton1.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton1.setBackground(new java.awt.Color(94, 47, 67));
        addButton1.setForeground(new java.awt.Color(255, 255, 255));
        addButton1.setFocusPainted(false);
        addButton1.setBorderPainted(false);
        addButton1.setName("sandaluxe.addButton1"); // NOI18N
        productCard1.add(addButton1);
        addButton1.setBounds(10, 243, 219, 31);
        productHost.add(productCard1);
        productCard1.setBounds(0, 0, 239, 280);
        
        productCard2.setBackground(new java.awt.Color(255, 255, 255));
        productCard2.setName("sandaluxe.productCard2");
        productCard2.setLayout(null);
        photo2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo2.setForeground(new java.awt.Color(94, 47, 67));
        photo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product2.jpg"))); // NOI18N
        photo2.setName("sandaluxe.photo2"); // NOI18N
        productCard2.add(photo2);
        photo2.setBounds(8, 7, 223, 168);
        nameLabel2.setText("Luna Strappy Sandals");
        nameLabel2.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel2.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel2.setName("sandaluxe.nameLabel2"); // NOI18N
        productCard2.add(nameLabel2);
        nameLabel2.setBounds(10, 183, 219, 24);
        priceLabel2.setText("₱1,799.00");
        priceLabel2.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel2.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel2.setName("sandaluxe.priceLabel2"); // NOI18N
        productCard2.add(priceLabel2);
        priceLabel2.setBounds(10, 214, 138, 20);
        stockLabel2.setText("In stock");
        stockLabel2.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel2.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel2.setName("sandaluxe.stockLabel2"); // NOI18N
        productCard2.add(stockLabel2);
        stockLabel2.setBounds(151, 214, 78, 20);
        addButton2.setText("Add to Cart");
        addButton2.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton2.setBackground(new java.awt.Color(94, 47, 67));
        addButton2.setForeground(new java.awt.Color(255, 255, 255));
        addButton2.setFocusPainted(false);
        addButton2.setBorderPainted(false);
        addButton2.setName("sandaluxe.addButton2"); // NOI18N
        productCard2.add(addButton2);
        addButton2.setBounds(10, 243, 219, 31);
        productHost.add(productCard2);
        productCard2.setBounds(251, 0, 239, 280);
        
        productCard3.setBackground(new java.awt.Color(255, 255, 255));
        productCard3.setName("sandaluxe.productCard3");
        productCard3.setLayout(null);
        photo3.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo3.setForeground(new java.awt.Color(94, 47, 67));
        photo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product3.jpg"))); // NOI18N
        photo3.setName("sandaluxe.photo3"); // NOI18N
        productCard3.add(photo3);
        photo3.setBounds(8, 7, 223, 168);
        nameLabel3.setText("Bella Wedge Sandals");
        nameLabel3.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel3.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel3.setName("sandaluxe.nameLabel3"); // NOI18N
        productCard3.add(nameLabel3);
        nameLabel3.setBounds(10, 183, 219, 24);
        priceLabel3.setText("₱1,499.00");
        priceLabel3.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel3.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel3.setName("sandaluxe.priceLabel3"); // NOI18N
        productCard3.add(priceLabel3);
        priceLabel3.setBounds(10, 214, 138, 20);
        stockLabel3.setText("In stock");
        stockLabel3.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel3.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel3.setName("sandaluxe.stockLabel3"); // NOI18N
        productCard3.add(stockLabel3);
        stockLabel3.setBounds(151, 214, 78, 20);
        addButton3.setText("Add to Cart");
        addButton3.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton3.setBackground(new java.awt.Color(94, 47, 67));
        addButton3.setForeground(new java.awt.Color(255, 255, 255));
        addButton3.setFocusPainted(false);
        addButton3.setBorderPainted(false);
        addButton3.setName("sandaluxe.addButton3"); // NOI18N
        productCard3.add(addButton3);
        addButton3.setBounds(10, 243, 219, 31);
        productHost.add(productCard3);
        productCard3.setBounds(502, 0, 239, 280);
        
        productCard4.setBackground(new java.awt.Color(255, 255, 255));
        productCard4.setName("sandaluxe.productCard4");
        productCard4.setLayout(null);
        photo4.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo4.setForeground(new java.awt.Color(94, 47, 67));
        photo4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product4.jpg"))); // NOI18N
        photo4.setName("sandaluxe.photo4"); // NOI18N
        productCard4.add(photo4);
        photo4.setBounds(8, 7, 223, 168);
        nameLabel4.setText("Aurora Block Heels");
        nameLabel4.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel4.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel4.setName("sandaluxe.nameLabel4"); // NOI18N
        productCard4.add(nameLabel4);
        nameLabel4.setBounds(10, 183, 219, 24);
        priceLabel4.setText("₱2,499.00");
        priceLabel4.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel4.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel4.setName("sandaluxe.priceLabel4"); // NOI18N
        productCard4.add(priceLabel4);
        priceLabel4.setBounds(10, 214, 138, 20);
        stockLabel4.setText("In stock");
        stockLabel4.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel4.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel4.setName("sandaluxe.stockLabel4"); // NOI18N
        productCard4.add(stockLabel4);
        stockLabel4.setBounds(151, 214, 78, 20);
        addButton4.setText("Add to Cart");
        addButton4.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton4.setBackground(new java.awt.Color(94, 47, 67));
        addButton4.setForeground(new java.awt.Color(255, 255, 255));
        addButton4.setFocusPainted(false);
        addButton4.setBorderPainted(false);
        addButton4.setName("sandaluxe.addButton4"); // NOI18N
        productCard4.add(addButton4);
        addButton4.setBounds(10, 243, 219, 31);
        productHost.add(productCard4);
        productCard4.setBounds(753, 0, 239, 280);
        workspacePanel.add(productHost);
        productHost.setBounds(244, 402, 992, 280);

        sideSidebarArt.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        workspacePanel.add(sideSidebarArt);
        sideSidebarArt.setBounds(0, 586, 220, 144);

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 20, 220, -1));

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Customer");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("CUSTOMER");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 200, 22));

        sideNav0.setBackground(new java.awt.Color(244, 199, 213));
        sideNav0.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(94, 47, 67));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-dark.png"))); // NOI18N
        sideNav0.setText("Home");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 196, 43));

        sideNav1.setBackground(new java.awt.Color(94, 47, 67));
        sideNav1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(255, 255, 255));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-light.png"))); // NOI18N
        sideNav1.setText("Shop");
        sideNav1.setBorderPainted(false);
        sideNav1.setFocusPainted(false);
        sideNav1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav1.setIconTextGap(10);
        sideNav1.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav1.setName("sandaluxe.sideNav1"); // NOI18N
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 196, 43));

        sideNav2.setBackground(new java.awt.Color(94, 47, 67));
        sideNav2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav2.setForeground(new java.awt.Color(255, 255, 255));
        sideNav2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-2-light.png"))); // NOI18N
        sideNav2.setText("Shopping Cart (0)");
        sideNav2.setBorderPainted(false);
        sideNav2.setFocusPainted(false);
        sideNav2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav2.setIconTextGap(10);
        sideNav2.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav2.setName("sandaluxe.sideNav2"); // NOI18N
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 196, 43));

        sideNav3.setBackground(new java.awt.Color(94, 47, 67));
        sideNav3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav3.setForeground(new java.awt.Color(255, 255, 255));
        sideNav3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-3-light.png"))); // NOI18N
        sideNav3.setText("Checkout");
        sideNav3.setBorderPainted(false);
        sideNav3.setFocusPainted(false);
        sideNav3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav3.setIconTextGap(10);
        sideNav3.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav3.setName("sandaluxe.sideNav3"); // NOI18N
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 196, 43));

        sideNav4.setBackground(new java.awt.Color(94, 47, 67));
        sideNav4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav4.setForeground(new java.awt.Color(255, 255, 255));
        sideNav4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-4-light.png"))); // NOI18N
        sideNav4.setText("My Orders");
        sideNav4.setBorderPainted(false);
        sideNav4.setFocusPainted(false);
        sideNav4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav4.setIconTextGap(10);
        sideNav4.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav4.setName("sandaluxe.sideNav4"); // NOI18N
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 196, 43));

        sideNav5.setBackground(new java.awt.Color(94, 47, 67));
        sideNav5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav5.setForeground(new java.awt.Color(255, 255, 255));
        sideNav5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-5-light.png"))); // NOI18N
        sideNav5.setText("Purchase History");
        sideNav5.setBorderPainted(false);
        sideNav5.setFocusPainted(false);
        sideNav5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav5.setIconTextGap(10);
        sideNav5.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav5.setName("sandaluxe.sideNav5"); // NOI18N
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 196, 43));

        sideNav6.setBackground(new java.awt.Color(94, 47, 67));
        sideNav6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav6.setForeground(new java.awt.Color(255, 255, 255));
        sideNav6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-6-light.png"))); // NOI18N
        sideNav6.setText("My Profile");
        sideNav6.setBorderPainted(false);
        sideNav6.setFocusPainted(false);
        sideNav6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav6.setIconTextGap(10);
        sideNav6.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav6.setName("sandaluxe.sideNav6"); // NOI18N
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, 196, 43));

        sideLogoutButton.setBackground(new java.awt.Color(94, 47, 67));
        sideLogoutButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideLogoutButton.setForeground(new java.awt.Color(255, 255, 255));
        sideLogoutButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-7-light.png"))); // NOI18N
        sideLogoutButton.setText("Logout");
        sideLogoutButton.setBorderPainted(false);
        sideLogoutButton.setFocusPainted(false);
        sideLogoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideLogoutButton.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideLogoutButton.setName("sandaluxe.sideLogoutButton"); // NOI18N
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 520, 196, 43));

        workspacePanel.add(sideSidebar);
        sideSidebar.setBounds(0, 0, 220, 730);

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel featured;
    private javax.swing.JLabel heroBrand;
    private javax.swing.JLabel heroImage;
    private javax.swing.JPanel heroPanel;
    private javax.swing.JLabel heroSub;
    private javax.swing.JLabel heroTitle;
    private javax.swing.JPanel productHost;
    private javax.swing.JPanel productCard1;
    private javax.swing.JLabel photo1;
    private javax.swing.JLabel nameLabel1;
    private javax.swing.JLabel priceLabel1;
    private javax.swing.JLabel stockLabel1;
    private javax.swing.JButton addButton1;
    private javax.swing.JPanel productCard2;
    private javax.swing.JLabel photo2;
    private javax.swing.JLabel nameLabel2;
    private javax.swing.JLabel priceLabel2;
    private javax.swing.JLabel stockLabel2;
    private javax.swing.JButton addButton2;
    private javax.swing.JPanel productCard3;
    private javax.swing.JLabel photo3;
    private javax.swing.JLabel nameLabel3;
    private javax.swing.JLabel priceLabel3;
    private javax.swing.JLabel stockLabel3;
    private javax.swing.JButton addButton3;
    private javax.swing.JPanel productCard4;
    private javax.swing.JLabel photo4;
    private javax.swing.JLabel nameLabel4;
    private javax.swing.JLabel priceLabel4;
    private javax.swing.JLabel stockLabel4;
    private javax.swing.JButton addButton4;
    private javax.swing.JButton shopButton;
    private javax.swing.JLabel sideBrand;
    private javax.swing.JButton sideLogoutButton;
    private javax.swing.JLabel sideModeLabel;
    private javax.swing.JButton sideNav0;
    private javax.swing.JButton sideNav1;
    private javax.swing.JButton sideNav2;
    private javax.swing.JButton sideNav3;
    private javax.swing.JButton sideNav4;
    private javax.swing.JButton sideNav5;
    private javax.swing.JButton sideNav6;
    private javax.swing.JPanel sideSidebar;
    private javax.swing.JLabel sideSidebarArt;
    private javax.swing.JLabel sideUserLabel;
    private javax.swing.JLabel subLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton viewButton;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
