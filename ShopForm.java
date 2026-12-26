package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class ShopForm extends javax.swing.JFrame {
    private javax.swing.JComboBox<String> bound_categoryBox;
    private javax.swing.JLabel bound_countLabel;
    private javax.swing.JButton bound_nextButton;
    private javax.swing.JButton bound_prevButton;
    private javax.swing.JPanel bound_productHost;
    private javax.swing.JButton bound_searchButton;
    private javax.swing.JTextField bound_searchField;
    private javax.swing.JComboBox<String> bound_sizeBox;
    private javax.swing.JComboBox<String> bound_sortBox;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_categoryBox = Bindings.get(getContentPane(), "sandaluxe.categoryBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_countLabel = Bindings.get(getContentPane(), "sandaluxe.countLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_nextButton = Bindings.get(getContentPane(), "sandaluxe.nextButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_prevButton = Bindings.get(getContentPane(), "sandaluxe.prevButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_productHost = Bindings.get(getContentPane(), "sandaluxe.productHost", javax.swing.JPanel.class, () -> new javax.swing.JPanel());
        bound_searchButton = Bindings.get(getContentPane(), "sandaluxe.searchButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_searchField = Bindings.get(getContentPane(), "sandaluxe.searchField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_sizeBox = Bindings.get(getContentPane(), "sandaluxe.sizeBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_sortBox = Bindings.get(getContentPane(), "sandaluxe.sortBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
    }

    private Session s;
    public ShopForm() {
        initComponents();
        bindControls();
          
        
    }
    ShopForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Shop"); }
    private int page=0;private List<List<Product>> groups;
    private void setup()throws Exception{
        refresh();UI.action(bound_searchButton,this,()->{page=0;refresh();});
        bound_searchField.addActionListener(e->UI.safe(this,()->{page=0;refresh();}));
        bound_categoryBox.addActionListener(e->UI.safe(this,()->{page=0;refresh();}));bound_sizeBox.addActionListener(e->UI.safe(this,()->{page=0;refresh();}));bound_sortBox.addActionListener(e->UI.safe(this,()->{page=0;refresh();}));
        UI.action(bound_prevButton,this,()->{if(page>0)page--;refresh();});UI.action(bound_nextButton,this,()->{page++;refresh();});
    }
    private void refresh()throws Exception{
        groups=ProductCardForm.groups(s.store.products(),bound_searchField.getText(),bound_categoryBox.getSelectedItem().toString(),bound_sizeBox.getSelectedItem().toString());
        String sort=bound_sortBox.getSelectedItem().toString();if(!sort.equals("Default"))groups.sort((a,b)->(sort.equals("Price: low to high")?1:-1)*a.get(0).price.compareTo(b.get(0).price));
        int pages=Math.max(1,(groups.size()+7)/8);page=Math.max(0,Math.min(page,pages-1));
        bound_countLabel.setText(groups.size()+" products  |  Page "+(page+1)+" of "+pages);bound_prevButton.setEnabled(page>0);bound_nextButton.setEnabled(page+1<pages);
        ProductCardForm.fill(bound_productHost,s,groups,page*8,8);
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Shop", false); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        categoryBox = new javax.swing.JComboBox();
        sizeBox = new javax.swing.JComboBox();
        sortBox = new javax.swing.JComboBox();
        searchButton = new javax.swing.JButton();
        countLabel = new javax.swing.JLabel();
        prevButton = new javax.swing.JButton();
        nextButton = new javax.swing.JButton();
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
        productCard5 = new javax.swing.JPanel();
        photo5 = new javax.swing.JLabel();
        nameLabel5 = new javax.swing.JLabel();
        priceLabel5 = new javax.swing.JLabel();
        stockLabel5 = new javax.swing.JLabel();
        addButton5 = new javax.swing.JButton();
        productCard6 = new javax.swing.JPanel();
        photo6 = new javax.swing.JLabel();
        nameLabel6 = new javax.swing.JLabel();
        priceLabel6 = new javax.swing.JLabel();
        stockLabel6 = new javax.swing.JLabel();
        addButton6 = new javax.swing.JButton();
        productCard7 = new javax.swing.JPanel();
        photo7 = new javax.swing.JLabel();
        nameLabel7 = new javax.swing.JLabel();
        priceLabel7 = new javax.swing.JLabel();
        stockLabel7 = new javax.swing.JLabel();
        addButton7 = new javax.swing.JButton();
        productCard8 = new javax.swing.JPanel();
        photo8 = new javax.swing.JLabel();
        nameLabel8 = new javax.swing.JLabel();
        priceLabel8 = new javax.swing.JLabel();
        stockLabel8 = new javax.swing.JLabel();
        addButton8 = new javax.swing.JButton();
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
        sideSidebarArt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Shop");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(null);

        titleLabel.setText("Shop");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel);
        titleLabel.setBounds(244, 22, 980, 42);

        subLabel.setText("Browse our sandals collection and find your style.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel);
        subLabel.setBounds(246, 66, 980, 24);

        searchField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchField.setName("sandaluxe.searchField"); // NOI18N
        workspacePanel.add(searchField);
        searchField.setBounds(244, 110, 320, 38);

        categoryBox.setModel(new javax.swing.DefaultComboBoxModel(new String[]{"All categories","Slides","Strappy Sandals","Wedges and Platforms","Heeled Sandals","Other Sandals"}));
        categoryBox.setName("sandaluxe.categoryBox"); // NOI18N
        workspacePanel.add(categoryBox);
        categoryBox.setBounds(574, 110, 180, 38);

        sizeBox.setModel(new javax.swing.DefaultComboBoxModel(new String[]{"All sizes","35","36","37","38","39","40","One size"}));
        sizeBox.setName("sandaluxe.sizeBox"); // NOI18N
        workspacePanel.add(sizeBox);
        sizeBox.setBounds(764, 110, 125, 38);

        sortBox.setModel(new javax.swing.DefaultComboBoxModel(new String[]{"Default","Price: low to high","Price: high to low"}));
        sortBox.setName("sandaluxe.sortBox"); // NOI18N
        workspacePanel.add(sortBox);
        sortBox.setBounds(899, 110, 170, 38);

        searchButton.setText("Search");
        searchButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        searchButton.setBackground(new java.awt.Color(94, 47, 67));
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(false);
        searchButton.setName("sandaluxe.searchButton"); // NOI18N
        workspacePanel.add(searchButton);
        searchButton.setBounds(1079, 110, 157, 38);

        countLabel.setText("8 products  |  Page 1 of 1");
        countLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        countLabel.setForeground(new java.awt.Color(99, 98, 96));
        countLabel.setName("sandaluxe.countLabel"); // NOI18N
        workspacePanel.add(countLabel);
        countLabel.setBounds(244, 162, 660, 30);

        prevButton.setText("Previous");
        prevButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        prevButton.setBackground(new java.awt.Color(235, 231, 226));
        prevButton.setForeground(new java.awt.Color(94, 47, 67));
        prevButton.setFocusPainted(false);
        prevButton.setBorderPainted(false);
        prevButton.setName("sandaluxe.prevButton"); // NOI18N
        workspacePanel.add(prevButton);
        prevButton.setBounds(979, 160, 117, 33);

        nextButton.setText("Next");
        nextButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        nextButton.setBackground(new java.awt.Color(235, 231, 226));
        nextButton.setForeground(new java.awt.Color(94, 47, 67));
        nextButton.setFocusPainted(false);
        nextButton.setBorderPainted(false);
        nextButton.setName("sandaluxe.nextButton"); // NOI18N
        workspacePanel.add(nextButton);
        nextButton.setBounds(1108, 160, 128, 33);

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
        photo1.setBounds(8, 7, 223, 142);
        nameLabel1.setText("Pearl Bow Slides");
        nameLabel1.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel1.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel1.setName("sandaluxe.nameLabel1"); // NOI18N
        productCard1.add(nameLabel1);
        nameLabel1.setBounds(10, 157, 219, 24);
        priceLabel1.setText("₱799.00");
        priceLabel1.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel1.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel1.setName("sandaluxe.priceLabel1"); // NOI18N
        productCard1.add(priceLabel1);
        priceLabel1.setBounds(10, 188, 138, 20);
        stockLabel1.setText("In stock");
        stockLabel1.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel1.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel1.setName("sandaluxe.stockLabel1"); // NOI18N
        productCard1.add(stockLabel1);
        stockLabel1.setBounds(151, 188, 78, 20);
        addButton1.setText("Add to Cart");
        addButton1.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton1.setBackground(new java.awt.Color(94, 47, 67));
        addButton1.setForeground(new java.awt.Color(255, 255, 255));
        addButton1.setFocusPainted(false);
        addButton1.setBorderPainted(false);
        addButton1.setName("sandaluxe.addButton1"); // NOI18N
        productCard1.add(addButton1);
        addButton1.setBounds(10, 217, 219, 26);
        productHost.add(productCard1);
        productCard1.setBounds(0, 0, 239, 247);
        
        productCard2.setBackground(new java.awt.Color(255, 255, 255));
        productCard2.setName("sandaluxe.productCard2");
        productCard2.setLayout(null);
        photo2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo2.setForeground(new java.awt.Color(94, 47, 67));
        photo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product2.jpg"))); // NOI18N
        photo2.setName("sandaluxe.photo2"); // NOI18N
        productCard2.add(photo2);
        photo2.setBounds(8, 7, 223, 142);
        nameLabel2.setText("Luna Strappy Sandals");
        nameLabel2.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel2.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel2.setName("sandaluxe.nameLabel2"); // NOI18N
        productCard2.add(nameLabel2);
        nameLabel2.setBounds(10, 157, 219, 24);
        priceLabel2.setText("₱1,799.00");
        priceLabel2.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel2.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel2.setName("sandaluxe.priceLabel2"); // NOI18N
        productCard2.add(priceLabel2);
        priceLabel2.setBounds(10, 188, 138, 20);
        stockLabel2.setText("In stock");
        stockLabel2.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel2.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel2.setName("sandaluxe.stockLabel2"); // NOI18N
        productCard2.add(stockLabel2);
        stockLabel2.setBounds(151, 188, 78, 20);
        addButton2.setText("Add to Cart");
        addButton2.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton2.setBackground(new java.awt.Color(94, 47, 67));
        addButton2.setForeground(new java.awt.Color(255, 255, 255));
        addButton2.setFocusPainted(false);
        addButton2.setBorderPainted(false);
        addButton2.setName("sandaluxe.addButton2"); // NOI18N
        productCard2.add(addButton2);
        addButton2.setBounds(10, 217, 219, 26);
        productHost.add(productCard2);
        productCard2.setBounds(251, 0, 239, 247);
        
        productCard3.setBackground(new java.awt.Color(255, 255, 255));
        productCard3.setName("sandaluxe.productCard3");
        productCard3.setLayout(null);
        photo3.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo3.setForeground(new java.awt.Color(94, 47, 67));
        photo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product3.jpg"))); // NOI18N
        photo3.setName("sandaluxe.photo3"); // NOI18N
        productCard3.add(photo3);
        photo3.setBounds(8, 7, 223, 142);
        nameLabel3.setText("Bella Wedge Sandals");
        nameLabel3.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel3.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel3.setName("sandaluxe.nameLabel3"); // NOI18N
        productCard3.add(nameLabel3);
        nameLabel3.setBounds(10, 157, 219, 24);
        priceLabel3.setText("₱1,499.00");
        priceLabel3.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel3.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel3.setName("sandaluxe.priceLabel3"); // NOI18N
        productCard3.add(priceLabel3);
        priceLabel3.setBounds(10, 188, 138, 20);
        stockLabel3.setText("In stock");
        stockLabel3.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel3.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel3.setName("sandaluxe.stockLabel3"); // NOI18N
        productCard3.add(stockLabel3);
        stockLabel3.setBounds(151, 188, 78, 20);
        addButton3.setText("Add to Cart");
        addButton3.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton3.setBackground(new java.awt.Color(94, 47, 67));
        addButton3.setForeground(new java.awt.Color(255, 255, 255));
        addButton3.setFocusPainted(false);
        addButton3.setBorderPainted(false);
        addButton3.setName("sandaluxe.addButton3"); // NOI18N
        productCard3.add(addButton3);
        addButton3.setBounds(10, 217, 219, 26);
        productHost.add(productCard3);
        productCard3.setBounds(502, 0, 239, 247);
        
        productCard4.setBackground(new java.awt.Color(255, 255, 255));
        productCard4.setName("sandaluxe.productCard4");
        productCard4.setLayout(null);
        photo4.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo4.setForeground(new java.awt.Color(94, 47, 67));
        photo4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product4.jpg"))); // NOI18N
        photo4.setName("sandaluxe.photo4"); // NOI18N
        productCard4.add(photo4);
        photo4.setBounds(8, 7, 223, 142);
        nameLabel4.setText("Aurora Block Heels");
        nameLabel4.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel4.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel4.setName("sandaluxe.nameLabel4"); // NOI18N
        productCard4.add(nameLabel4);
        nameLabel4.setBounds(10, 157, 219, 24);
        priceLabel4.setText("₱2,499.00");
        priceLabel4.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel4.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel4.setName("sandaluxe.priceLabel4"); // NOI18N
        productCard4.add(priceLabel4);
        priceLabel4.setBounds(10, 188, 138, 20);
        stockLabel4.setText("In stock");
        stockLabel4.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel4.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel4.setName("sandaluxe.stockLabel4"); // NOI18N
        productCard4.add(stockLabel4);
        stockLabel4.setBounds(151, 188, 78, 20);
        addButton4.setText("Add to Cart");
        addButton4.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton4.setBackground(new java.awt.Color(94, 47, 67));
        addButton4.setForeground(new java.awt.Color(255, 255, 255));
        addButton4.setFocusPainted(false);
        addButton4.setBorderPainted(false);
        addButton4.setName("sandaluxe.addButton4"); // NOI18N
        productCard4.add(addButton4);
        addButton4.setBounds(10, 217, 219, 26);
        productHost.add(productCard4);
        productCard4.setBounds(753, 0, 239, 247);
        
        productCard5.setBackground(new java.awt.Color(255, 255, 255));
        productCard5.setName("sandaluxe.productCard5");
        productCard5.setLayout(null);
        photo5.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo5.setForeground(new java.awt.Color(94, 47, 67));
        photo5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product5.jpg"))); // NOI18N
        photo5.setName("sandaluxe.photo5"); // NOI18N
        productCard5.add(photo5);
        photo5.setBounds(8, 7, 223, 142);
        nameLabel5.setText("Daisy Flat Slides");
        nameLabel5.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel5.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel5.setName("sandaluxe.nameLabel5"); // NOI18N
        productCard5.add(nameLabel5);
        nameLabel5.setBounds(10, 157, 219, 24);
        priceLabel5.setText("₱699.00");
        priceLabel5.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel5.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel5.setName("sandaluxe.priceLabel5"); // NOI18N
        productCard5.add(priceLabel5);
        priceLabel5.setBounds(10, 188, 138, 20);
        stockLabel5.setText("In stock");
        stockLabel5.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel5.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel5.setName("sandaluxe.stockLabel5"); // NOI18N
        productCard5.add(stockLabel5);
        stockLabel5.setBounds(151, 188, 78, 20);
        addButton5.setText("Add to Cart");
        addButton5.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton5.setBackground(new java.awt.Color(94, 47, 67));
        addButton5.setForeground(new java.awt.Color(255, 255, 255));
        addButton5.setFocusPainted(false);
        addButton5.setBorderPainted(false);
        addButton5.setName("sandaluxe.addButton5"); // NOI18N
        productCard5.add(addButton5);
        addButton5.setBounds(10, 217, 219, 26);
        productHost.add(productCard5);
        productCard5.setBounds(0, 258, 239, 247);
        
        productCard6.setBackground(new java.awt.Color(255, 255, 255));
        productCard6.setName("sandaluxe.productCard6");
        productCard6.setLayout(null);
        photo6.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo6.setForeground(new java.awt.Color(94, 47, 67));
        photo6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product6.jpg"))); // NOI18N
        photo6.setName("sandaluxe.photo6"); // NOI18N
        productCard6.add(photo6);
        photo6.setBounds(8, 7, 223, 142);
        nameLabel6.setText("Rosie Ankle Straps");
        nameLabel6.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel6.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel6.setName("sandaluxe.nameLabel6"); // NOI18N
        productCard6.add(nameLabel6);
        nameLabel6.setBounds(10, 157, 219, 24);
        priceLabel6.setText("₱1,899.00");
        priceLabel6.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel6.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel6.setName("sandaluxe.priceLabel6"); // NOI18N
        productCard6.add(priceLabel6);
        priceLabel6.setBounds(10, 188, 138, 20);
        stockLabel6.setText("In stock");
        stockLabel6.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel6.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel6.setName("sandaluxe.stockLabel6"); // NOI18N
        productCard6.add(stockLabel6);
        stockLabel6.setBounds(151, 188, 78, 20);
        addButton6.setText("Add to Cart");
        addButton6.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton6.setBackground(new java.awt.Color(94, 47, 67));
        addButton6.setForeground(new java.awt.Color(255, 255, 255));
        addButton6.setFocusPainted(false);
        addButton6.setBorderPainted(false);
        addButton6.setName("sandaluxe.addButton6"); // NOI18N
        productCard6.add(addButton6);
        addButton6.setBounds(10, 217, 219, 26);
        productHost.add(productCard6);
        productCard6.setBounds(251, 258, 239, 247);
        
        productCard7.setBackground(new java.awt.Color(255, 255, 255));
        productCard7.setName("sandaluxe.productCard7");
        productCard7.setLayout(null);
        photo7.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo7.setForeground(new java.awt.Color(94, 47, 67));
        photo7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product7.jpg"))); // NOI18N
        photo7.setName("sandaluxe.photo7"); // NOI18N
        productCard7.add(photo7);
        photo7.setBounds(8, 7, 223, 142);
        nameLabel7.setText("Isla Platform Sandals");
        nameLabel7.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel7.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel7.setName("sandaluxe.nameLabel7"); // NOI18N
        productCard7.add(nameLabel7);
        nameLabel7.setBounds(10, 157, 219, 24);
        priceLabel7.setText("₱1,399.00");
        priceLabel7.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel7.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel7.setName("sandaluxe.priceLabel7"); // NOI18N
        productCard7.add(priceLabel7);
        priceLabel7.setBounds(10, 188, 138, 20);
        stockLabel7.setText("In stock");
        stockLabel7.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel7.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel7.setName("sandaluxe.stockLabel7"); // NOI18N
        productCard7.add(stockLabel7);
        stockLabel7.setBounds(151, 188, 78, 20);
        addButton7.setText("Add to Cart");
        addButton7.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton7.setBackground(new java.awt.Color(94, 47, 67));
        addButton7.setForeground(new java.awt.Color(255, 255, 255));
        addButton7.setFocusPainted(false);
        addButton7.setBorderPainted(false);
        addButton7.setName("sandaluxe.addButton7"); // NOI18N
        productCard7.add(addButton7);
        addButton7.setBounds(10, 217, 219, 26);
        productHost.add(productCard7);
        productCard7.setBounds(502, 258, 239, 247);
        
        productCard8.setBackground(new java.awt.Color(255, 255, 255));
        productCard8.setName("sandaluxe.productCard8");
        productCard8.setLayout(null);
        photo8.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo8.setForeground(new java.awt.Color(94, 47, 67));
        photo8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/product8.jpg"))); // NOI18N
        photo8.setName("sandaluxe.photo8"); // NOI18N
        productCard8.add(photo8);
        photo8.setBounds(8, 7, 223, 142);
        nameLabel8.setText("Celeste Dress Heels");
        nameLabel8.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel8.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel8.setName("sandaluxe.nameLabel8"); // NOI18N
        productCard8.add(nameLabel8);
        nameLabel8.setBounds(10, 157, 219, 24);
        priceLabel8.setText("₱2,299.00");
        priceLabel8.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel8.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel8.setName("sandaluxe.priceLabel8"); // NOI18N
        productCard8.add(priceLabel8);
        priceLabel8.setBounds(10, 188, 138, 20);
        stockLabel8.setText("In stock");
        stockLabel8.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel8.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel8.setName("sandaluxe.stockLabel8"); // NOI18N
        productCard8.add(stockLabel8);
        stockLabel8.setBounds(151, 188, 78, 20);
        addButton8.setText("Add to Cart");
        addButton8.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton8.setBackground(new java.awt.Color(94, 47, 67));
        addButton8.setForeground(new java.awt.Color(255, 255, 255));
        addButton8.setFocusPainted(false);
        addButton8.setBorderPainted(false);
        addButton8.setName("sandaluxe.addButton8"); // NOI18N
        productCard8.add(addButton8);
        addButton8.setBounds(10, 217, 219, 26);
        productHost.add(productCard8);
        productCard8.setBounds(753, 258, 239, 247);
        workspacePanel.add(productHost);
        productHost.setBounds(244, 205, 992, 505);

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 194, 54));

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Customer");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("CUSTOMER");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 200, 22));

        sideNav0.setBackground(new java.awt.Color(94, 47, 67));
        sideNav0.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(255, 255, 255));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-light.png"))); // NOI18N
        sideNav0.setText("Home");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 196, 43));

        sideNav1.setBackground(new java.awt.Color(244, 199, 213));
        sideNav1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(94, 47, 67));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-dark.png"))); // NOI18N
        sideNav1.setText("Shop");
        sideNav1.setBorderPainted(false);
        sideNav1.setFocusPainted(false);
        sideNav1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav1.setIconTextGap(10);
        sideNav1.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav1.setName("sandaluxe.sideNav1"); // NOI18N
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 196, 43));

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
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 196, 43));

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
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 196, 43));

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
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 196, 43));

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
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 196, 43));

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
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 450, 196, 43));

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
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 500, 196, 43));

        sideSidebarArt.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        sideSidebar.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 560, 220, -1));

        workspacePanel.add(sideSidebar);
        sideSidebar.setBounds(0, 0, 220, 730);

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox categoryBox;
    private javax.swing.JLabel countLabel;
    private javax.swing.JButton nextButton;
    private javax.swing.JButton prevButton;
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
    private javax.swing.JPanel productCard5;
    private javax.swing.JLabel photo5;
    private javax.swing.JLabel nameLabel5;
    private javax.swing.JLabel priceLabel5;
    private javax.swing.JLabel stockLabel5;
    private javax.swing.JButton addButton5;
    private javax.swing.JPanel productCard6;
    private javax.swing.JLabel photo6;
    private javax.swing.JLabel nameLabel6;
    private javax.swing.JLabel priceLabel6;
    private javax.swing.JLabel stockLabel6;
    private javax.swing.JButton addButton6;
    private javax.swing.JPanel productCard7;
    private javax.swing.JLabel photo7;
    private javax.swing.JLabel nameLabel7;
    private javax.swing.JLabel priceLabel7;
    private javax.swing.JLabel stockLabel7;
    private javax.swing.JButton addButton7;
    private javax.swing.JPanel productCard8;
    private javax.swing.JLabel photo8;
    private javax.swing.JLabel nameLabel8;
    private javax.swing.JLabel priceLabel8;
    private javax.swing.JLabel stockLabel8;
    private javax.swing.JButton addButton8;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField;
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
    private javax.swing.JComboBox sizeBox;
    private javax.swing.JComboBox sortBox;
    private javax.swing.JLabel subLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
