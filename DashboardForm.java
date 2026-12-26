package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class DashboardForm extends javax.swing.JFrame {
    private javax.swing.JPanel bound_chartHost;
    private javax.swing.JLabel bound_customers;
    private javax.swing.JLabel bound_products;
    private javax.swing.JTable bound_recentTable;
    private javax.swing.JLabel bound_sales;
    private javax.swing.JButton bound_salesButton;
    private javax.swing.JLabel bound_stock;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_chartHost = Bindings.get(getContentPane(), "sandaluxe.chartHost", javax.swing.JPanel.class, () -> new javax.swing.JPanel());
        bound_customers = Bindings.get(getContentPane(), "sandaluxe.customers", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_products = Bindings.get(getContentPane(), "sandaluxe.products", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_recentTable = Bindings.get(getContentPane(), "sandaluxe.recentTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_sales = Bindings.get(getContentPane(), "sandaluxe.sales", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_salesButton = Bindings.get(getContentPane(), "sandaluxe.salesButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_stock = Bindings.get(getContentPane(), "sandaluxe.stock", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public DashboardForm() {
        initComponents();
        bindControls();
            UI.styleTable(bound_recentTable);
        
    }
    DashboardForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Dashboard"); }
    private void setup() throws Exception {
        List<Product> ps=UI.active(s.store.products());List<Order> os=s.store.orders(0);int low=0,customersCount=0;
        for(Product p:ps)if(p.stock<=5)low++;for(User u:s.store.users())if(u.role.equals("CUSTOMER"))customersCount++;
        bound_sales.setText(peso(UI.revenue(os)));bound_products.setText(""+ps.size());bound_customers.setText(""+customersCount);bound_stock.setText(""+low);
        bound_chartHost.add(new UI.Chart(os),BorderLayout.CENTER);
        List<Object[]> rows=new ArrayList<Object[]>();for(Order o:os){rows.add(new Object[]{o.number(),o.customer,o.created,peso(o.total),o.status});if(rows.size()==8)break;}
        UI.table(bound_recentTable,new String[]{"Order #","Customer","Date","Total","Status"},rows);UI.action(bound_salesButton,this,()->s.go("Sales"));
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Dashboard", true); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        salesLabel = new javax.swing.JLabel();
        sales = new javax.swing.JLabel();
        salesCard = new javax.swing.JPanel();
        productsLabel = new javax.swing.JLabel();
        products = new javax.swing.JLabel();
        productsCard = new javax.swing.JPanel();
        customersLabel = new javax.swing.JLabel();
        customers = new javax.swing.JLabel();
        customersCard = new javax.swing.JPanel();
        stockLabel = new javax.swing.JLabel();
        stock = new javax.swing.JLabel();
        stockCard = new javax.swing.JPanel();
        chartTitle = new javax.swing.JLabel();
        chartHost = new javax.swing.JPanel();
        categoriesLabel = new javax.swing.JLabel();
        catImage0 = new javax.swing.JLabel();
        catText0 = new javax.swing.JLabel();
        catImage1 = new javax.swing.JLabel();
        catText1 = new javax.swing.JLabel();
        catImage2 = new javax.swing.JLabel();
        catText2 = new javax.swing.JLabel();
        catImage3 = new javax.swing.JLabel();
        catText3 = new javax.swing.JLabel();
        recentLabel = new javax.swing.JLabel();
        salesButton = new javax.swing.JButton();
        recentTableScroll = new javax.swing.JScrollPane();
        recentTable = new javax.swing.JTable();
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
        setTitle("SANDALUXE | Dashboard");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("Dashboard");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 22, 980, 42));

        subLabel.setText("Welcome to SANDALUXE Sandals Shop Management System");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(246, 66, 980, 24));

        salesLabel.setText("TOTAL SALES");
        salesLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        salesLabel.setForeground(new java.awt.Color(99, 98, 96));
        salesLabel.setName("sandaluxe.salesLabel"); // NOI18N
        workspacePanel.add(salesLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 117, 214, 24));

        sales.setText("—");
        sales.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        sales.setForeground(new java.awt.Color(94, 47, 67));
        sales.setName("sandaluxe.sales"); // NOI18N
        workspacePanel.add(sales, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 142, 214, 46));

        salesCard.setBackground(new java.awt.Color(255, 255, 255));
        salesCard.setName("sandaluxe.salesCard"); // NOI18N
        salesCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(salesCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 108, 242, 91));

        productsLabel.setText("PRODUCT VARIANTS");
        productsLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        productsLabel.setForeground(new java.awt.Color(99, 98, 96));
        productsLabel.setName("sandaluxe.productsLabel"); // NOI18N
        workspacePanel.add(productsLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 117, 214, 24));

        products.setText("—");
        products.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        products.setForeground(new java.awt.Color(94, 47, 67));
        products.setName("sandaluxe.products"); // NOI18N
        workspacePanel.add(products, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 142, 214, 46));

        productsCard.setBackground(new java.awt.Color(255, 255, 255));
        productsCard.setName("sandaluxe.productsCard"); // NOI18N
        productsCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(productsCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(494, 108, 242, 91));

        customersLabel.setText("TOTAL CUSTOMERS");
        customersLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        customersLabel.setForeground(new java.awt.Color(99, 98, 96));
        customersLabel.setName("sandaluxe.customersLabel"); // NOI18N
        workspacePanel.add(customersLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 117, 214, 24));

        customers.setText("—");
        customers.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        customers.setForeground(new java.awt.Color(94, 47, 67));
        customers.setName("sandaluxe.customers"); // NOI18N
        workspacePanel.add(customers, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 142, 214, 46));

        customersCard.setBackground(new java.awt.Color(255, 255, 255));
        customersCard.setName("sandaluxe.customersCard"); // NOI18N
        customersCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(customersCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(744, 108, 242, 91));

        stockLabel.setText("LOW STOCK");
        stockLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        stockLabel.setForeground(new java.awt.Color(99, 98, 96));
        stockLabel.setName("sandaluxe.stockLabel"); // NOI18N
        workspacePanel.add(stockLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 117, 214, 24));

        stock.setText("—");
        stock.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        stock.setForeground(new java.awt.Color(94, 47, 67));
        stock.setName("sandaluxe.stock"); // NOI18N
        workspacePanel.add(stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 142, 214, 46));

        stockCard.setBackground(new java.awt.Color(255, 255, 255));
        stockCard.setName("sandaluxe.stockCard"); // NOI18N
        stockCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(stockCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(994, 108, 242, 91));

        chartTitle.setText("Sales overview");
        chartTitle.setFont(new java.awt.Font("SansSerif", 1, 19)); // NOI18N
        chartTitle.setForeground(new java.awt.Color(94, 47, 67));
        chartTitle.setName("sandaluxe.chartTitle"); // NOI18N
        workspacePanel.add(chartTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 221, 580, 32));

        chartHost.setBackground(new java.awt.Color(255, 255, 255));
        chartHost.setName("sandaluxe.chartHost"); // NOI18N
        chartHost.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(chartHost, new org.netbeans.lib.awtextra.AbsoluteConstraints(252, 258, 620, 222));

        categoriesLabel.setText("Product categories");
        categoriesLabel.setFont(new java.awt.Font("SansSerif", 1, 19)); // NOI18N
        categoriesLabel.setForeground(new java.awt.Color(94, 47, 67));
        categoriesLabel.setName("sandaluxe.categoriesLabel"); // NOI18N
        workspacePanel.add(categoriesLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(896, 221, 340, 32));

        catImage0.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        catImage0.setForeground(new java.awt.Color(94, 47, 67));
        catImage0.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catImage0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_product1_150x78.jpg"))); // NOI18N
        catImage0.setName("sandaluxe.catImage0"); // NOI18N
        workspacePanel.add(catImage0, new org.netbeans.lib.awtextra.AbsoluteConstraints(896, 260, 150, 78));

        catText0.setText("Slides");
        catText0.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        catText0.setForeground(new java.awt.Color(94, 47, 67));
        catText0.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catText0.setName("sandaluxe.catText0"); // NOI18N
        workspacePanel.add(catText0, new org.netbeans.lib.awtextra.AbsoluteConstraints(896, 338, 150, 24));

        catImage1.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        catImage1.setForeground(new java.awt.Color(94, 47, 67));
        catImage1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catImage1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_product2_150x78.jpg"))); // NOI18N
        catImage1.setName("sandaluxe.catImage1"); // NOI18N
        workspacePanel.add(catImage1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1066, 260, 150, 78));

        catText1.setText("Strappy Sandals");
        catText1.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        catText1.setForeground(new java.awt.Color(94, 47, 67));
        catText1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catText1.setName("sandaluxe.catText1"); // NOI18N
        workspacePanel.add(catText1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1066, 338, 150, 24));

        catImage2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        catImage2.setForeground(new java.awt.Color(94, 47, 67));
        catImage2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catImage2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_product3_150x78.jpg"))); // NOI18N
        catImage2.setName("sandaluxe.catImage2"); // NOI18N
        workspacePanel.add(catImage2, new org.netbeans.lib.awtextra.AbsoluteConstraints(896, 372, 150, 78));

        catText2.setText("Wedges and Platforms");
        catText2.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        catText2.setForeground(new java.awt.Color(94, 47, 67));
        catText2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catText2.setName("sandaluxe.catText2"); // NOI18N
        workspacePanel.add(catText2, new org.netbeans.lib.awtextra.AbsoluteConstraints(896, 450, 150, 24));

        catImage3.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        catImage3.setForeground(new java.awt.Color(94, 47, 67));
        catImage3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catImage3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_product4_150x78.jpg"))); // NOI18N
        catImage3.setName("sandaluxe.catImage3"); // NOI18N
        workspacePanel.add(catImage3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1066, 372, 150, 78));

        catText3.setText("Heeled Sandals");
        catText3.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        catText3.setForeground(new java.awt.Color(94, 47, 67));
        catText3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        catText3.setName("sandaluxe.catText3"); // NOI18N
        workspacePanel.add(catText3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1066, 450, 150, 24));

        recentLabel.setText("Recent orders");
        recentLabel.setFont(new java.awt.Font("SansSerif", 1, 19)); // NOI18N
        recentLabel.setForeground(new java.awt.Color(94, 47, 67));
        recentLabel.setName("sandaluxe.recentLabel"); // NOI18N
        workspacePanel.add(recentLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(245, 494, 560, 29));

        salesButton.setText("View sales");
        salesButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        salesButton.setBackground(new java.awt.Color(94, 47, 67));
        salesButton.setForeground(new java.awt.Color(255, 255, 255));
        salesButton.setFocusPainted(false);
        salesButton.setBorderPainted(false);
        salesButton.setName("sandaluxe.salesButton"); // NOI18N
        workspacePanel.add(salesButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1086, 493, 149, 32));

        recentTableScroll.setName("sandaluxe.recentTableScroll"); // NOI18N

        recentTable.setAutoCreateRowSorter(true);
        recentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order #", "Customer", "Date", "Total", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        recentTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        recentTable.setFillsViewportHeight(true);
        recentTable.setGridColor(new java.awt.Color(232, 227, 222));
        recentTable.setName("sandaluxe.recentTable"); // NOI18N
        recentTable.setRowHeight(36);
        recentTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        recentTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        recentTable.setShowVerticalLines(false);
        recentTableScroll.setViewportView(recentTable);

        workspacePanel.add(recentTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 531, 992, 172));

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
        sideUserLabel.setText("Welcome, Administrator");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 200, 22));

        sideNav0.setBackground(new java.awt.Color(244, 199, 213));
        sideNav0.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(94, 47, 67));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-dark.png"))); // NOI18N
        sideNav0.setText("Dashboard");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 196, 43));

        sideNav1.setBackground(new java.awt.Color(94, 47, 67));
        sideNav1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(255, 255, 255));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-light.png"))); // NOI18N
        sideNav1.setText("Products");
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
        sideNav2.setText("Inventory");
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
        sideNav3.setText("Sales");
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
        sideNav4.setText("Customers");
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
        sideNav5.setText("Reports");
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
        sideNav6.setText("Settings");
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

        workspacePanel.add(sideSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 220, 730));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel catImage0;
    private javax.swing.JLabel catImage1;
    private javax.swing.JLabel catImage2;
    private javax.swing.JLabel catImage3;
    private javax.swing.JLabel catText0;
    private javax.swing.JLabel catText1;
    private javax.swing.JLabel catText2;
    private javax.swing.JLabel catText3;
    private javax.swing.JLabel categoriesLabel;
    private javax.swing.JPanel chartHost;
    private javax.swing.JLabel chartTitle;
    private javax.swing.JLabel customers;
    private javax.swing.JPanel customersCard;
    private javax.swing.JLabel customersLabel;
    private javax.swing.JLabel products;
    private javax.swing.JPanel productsCard;
    private javax.swing.JLabel productsLabel;
    private javax.swing.JLabel recentLabel;
    private javax.swing.JTable recentTable;
    private javax.swing.JScrollPane recentTableScroll;
    private javax.swing.JLabel sales;
    private javax.swing.JButton salesButton;
    private javax.swing.JPanel salesCard;
    private javax.swing.JLabel salesLabel;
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
    private javax.swing.JLabel stock;
    private javax.swing.JPanel stockCard;
    private javax.swing.JLabel stockLabel;
    private javax.swing.JLabel subLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
