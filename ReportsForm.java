package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class ReportsForm extends javax.swing.JFrame {
    private javax.swing.JTable bound_bestTable;
    private javax.swing.JPanel bound_chartHost;
    private javax.swing.JButton bound_exportSales;
    private javax.swing.JButton bound_exportStock;
    private javax.swing.JLabel bound_items;
    private javax.swing.JLabel bound_orders;
    private javax.swing.JLabel bound_revenue;
    private javax.swing.JLabel bound_stock;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_bestTable = Bindings.get(getContentPane(), "sandaluxe.bestTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_chartHost = Bindings.get(getContentPane(), "sandaluxe.chartHost", javax.swing.JPanel.class, () -> new javax.swing.JPanel());
        bound_exportSales = Bindings.get(getContentPane(), "sandaluxe.exportSales", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_exportStock = Bindings.get(getContentPane(), "sandaluxe.exportStock", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_items = Bindings.get(getContentPane(), "sandaluxe.items", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_orders = Bindings.get(getContentPane(), "sandaluxe.orders", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_revenue = Bindings.get(getContentPane(), "sandaluxe.revenue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_stock = Bindings.get(getContentPane(), "sandaluxe.stock", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public ReportsForm() {
        initComponents();
        bindControls();
        UI.styleTable(bound_bestTable);
        
    }
    ReportsForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Reports"); }
    private void setup() throws Exception{
        List<Order> os=s.store.orders(0);List<Product> ps=UI.active(s.store.products());int completed=0,qty=0,units=0;Map<String,Integer> best=new HashMap<String,Integer>();
        for(Order o:os)if(o.status.equals("Completed")){completed++;for(Line l:o.lines){qty+=l.qty;best.put(l.name,best.getOrDefault(l.name,0)+l.qty);}}
        for(Product p:ps)units+=p.stock;
        bound_revenue.setText(peso(UI.revenue(os)));bound_orders.setText(""+completed);bound_items.setText(""+qty);bound_stock.setText(""+units);bound_chartHost.add(new UI.Chart(os),BorderLayout.CENTER);
        List<Map.Entry<String,Integer>> entries=new ArrayList<Map.Entry<String,Integer>>(best.entrySet());entries.sort((a,b)->Integer.compare(b.getValue(),a.getValue()));
        List<Object[]> rows=new ArrayList<Object[]>();for(Map.Entry<String,Integer> e:entries)rows.add(new Object[]{e.getKey(),e.getValue()});UI.table(bound_bestTable,new String[]{"Product","Units sold"},rows);
        UI.action(bound_exportSales,this,()->{StringBuilder b=new StringBuilder("Order,Customer,Date,Status,Payment,Merchandise,Shipping,Total\n");for(Order o:s.store.orders(0))b.append(UI.csv(o.number())+","+UI.csv(o.customer)+","+UI.csv(o.created)+","+o.status+","+UI.csv(o.payment)+","+sum(o.lines)+","+o.shipping+","+o.total+"\n");UI.saveText(this,"sandaluxe-sales.csv",b.toString());});
        UI.action(bound_exportStock,this,()->{StringBuilder b=new StringBuilder("ID,Product,Category,Size,Color,Price,Stock,Active\n");for(Product p:s.store.products())b.append(p.id+","+UI.csv(p.name)+","+UI.csv(p.category)+","+UI.csv(p.size)+","+UI.csv(p.color)+","+p.price+","+p.stock+","+p.active+"\n");UI.saveText(this,"sandaluxe-inventory.csv",b.toString());});
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Reports", true); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        revenueLabel = new javax.swing.JLabel();
        revenue = new javax.swing.JLabel();
        revenueCard = new javax.swing.JPanel();
        ordersLabel = new javax.swing.JLabel();
        orders = new javax.swing.JLabel();
        ordersCard = new javax.swing.JPanel();
        itemsLabel = new javax.swing.JLabel();
        items = new javax.swing.JLabel();
        itemsCard = new javax.swing.JPanel();
        stockLabel = new javax.swing.JLabel();
        stock = new javax.swing.JLabel();
        stockCard = new javax.swing.JPanel();
        chartLabel = new javax.swing.JLabel();
        chartHost = new javax.swing.JPanel();
        bestLabel = new javax.swing.JLabel();
        exportSales = new javax.swing.JButton();
        exportStock = new javax.swing.JButton();
        bestTableScroll = new javax.swing.JScrollPane();
        bestTable = new javax.swing.JTable();
        sideSidebar = new javax.swing.JPanel();
        sideUserLabel = new javax.swing.JLabel();
        sideBrand = new javax.swing.JLabel();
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
        setTitle("SANDALUXE | Reports");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("Reports");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 22, 980, 42));

        subLabel.setText("Review completed sales and inventory performance.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(246, 66, 980, 24));

        revenueLabel.setText("COMPLETED SALES");
        revenueLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        revenueLabel.setForeground(new java.awt.Color(99, 98, 96));
        revenueLabel.setName("sandaluxe.revenueLabel"); // NOI18N
        workspacePanel.add(revenueLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 117, 214, 24));

        revenue.setText("—");
        revenue.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        revenue.setForeground(new java.awt.Color(94, 47, 67));
        revenue.setName("sandaluxe.revenue"); // NOI18N
        workspacePanel.add(revenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 142, 214, 46));

        revenueCard.setBackground(new java.awt.Color(255, 255, 255));
        revenueCard.setName("sandaluxe.revenueCard"); // NOI18N
        revenueCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(revenueCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 108, 242, 91));

        ordersLabel.setText("COMPLETED ORDERS");
        ordersLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        ordersLabel.setForeground(new java.awt.Color(99, 98, 96));
        ordersLabel.setName("sandaluxe.ordersLabel"); // NOI18N
        workspacePanel.add(ordersLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 117, 214, 24));

        orders.setText("—");
        orders.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        orders.setForeground(new java.awt.Color(94, 47, 67));
        orders.setName("sandaluxe.orders"); // NOI18N
        workspacePanel.add(orders, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 142, 214, 46));

        ordersCard.setBackground(new java.awt.Color(255, 255, 255));
        ordersCard.setName("sandaluxe.ordersCard"); // NOI18N
        ordersCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(ordersCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(494, 108, 242, 91));

        itemsLabel.setText("ITEMS SOLD");
        itemsLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        itemsLabel.setForeground(new java.awt.Color(99, 98, 96));
        itemsLabel.setName("sandaluxe.itemsLabel"); // NOI18N
        workspacePanel.add(itemsLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 117, 214, 24));

        items.setText("—");
        items.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        items.setForeground(new java.awt.Color(94, 47, 67));
        items.setName("sandaluxe.items"); // NOI18N
        workspacePanel.add(items, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 142, 214, 46));

        itemsCard.setBackground(new java.awt.Color(255, 255, 255));
        itemsCard.setName("sandaluxe.itemsCard"); // NOI18N
        itemsCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(itemsCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(744, 108, 242, 91));

        stockLabel.setText("ACTIVE STOCK");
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

        chartLabel.setText("Last 7 days of completed sales");
        chartLabel.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        chartLabel.setForeground(new java.awt.Color(94, 47, 67));
        chartLabel.setName("sandaluxe.chartLabel"); // NOI18N
        workspacePanel.add(chartLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 216, 650, 31));

        chartHost.setBackground(new java.awt.Color(255, 255, 255));
        chartHost.setName("sandaluxe.chartHost"); // NOI18N
        chartHost.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(chartHost, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 255, 992, 213));

        bestLabel.setText("Top selling products");
        bestLabel.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        bestLabel.setForeground(new java.awt.Color(94, 47, 67));
        bestLabel.setName("sandaluxe.bestLabel"); // NOI18N
        workspacePanel.add(bestLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 483, 640, 31));

        exportSales.setText("Export sales CSV");
        exportSales.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        exportSales.setBackground(new java.awt.Color(94, 47, 67));
        exportSales.setForeground(new java.awt.Color(255, 255, 255));
        exportSales.setFocusPainted(false);
        exportSales.setBorderPainted(false);
        exportSales.setName("sandaluxe.exportSales"); // NOI18N
        workspacePanel.add(exportSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 481, 207, 35));

        exportStock.setText("Export stock CSV");
        exportStock.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        exportStock.setBackground(new java.awt.Color(94, 47, 67));
        exportStock.setForeground(new java.awt.Color(255, 255, 255));
        exportStock.setFocusPainted(false);
        exportStock.setBorderPainted(false);
        exportStock.setName("sandaluxe.exportStock"); // NOI18N
        workspacePanel.add(exportStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(1028, 481, 208, 35));

        bestTableScroll.setName("sandaluxe.bestTableScroll"); // NOI18N

        bestTable.setAutoCreateRowSorter(true);
        bestTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product", "Units sold"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        bestTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        bestTable.setFillsViewportHeight(true);
        bestTable.setGridColor(new java.awt.Color(232, 227, 222));
        bestTable.setName("sandaluxe.bestTable"); // NOI18N
        bestTable.setRowHeight(36);
        bestTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        bestTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        bestTable.setShowVerticalLines(false);
        bestTableScroll.setViewportView(bestTable);

        workspacePanel.add(bestTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 525, 992, 175));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Administrator");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 200, 28));

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 194, 54));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 200, 22));

        sideNav0.setBackground(new java.awt.Color(94, 47, 67));
        sideNav0.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(255, 255, 255));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-light.png"))); // NOI18N
        sideNav0.setText("Dashboard");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 196, 43));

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
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 196, 43));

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
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 196, 43));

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
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 196, 43));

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
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 196, 43));

        sideNav5.setBackground(new java.awt.Color(244, 199, 213));
        sideNav5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav5.setForeground(new java.awt.Color(94, 47, 67));
        sideNav5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-5-dark.png"))); // NOI18N
        sideNav5.setText("Reports");
        sideNav5.setBorderPainted(false);
        sideNav5.setFocusPainted(false);
        sideNav5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav5.setIconTextGap(10);
        sideNav5.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav5.setName("sandaluxe.sideNav5"); // NOI18N
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 410, 196, 43));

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
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 460, 196, 43));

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
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 510, 196, 43));

        sideSidebarArt.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        sideSidebar.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 220, -1));

        workspacePanel.add(sideSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 220, 730));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bestLabel;
    private javax.swing.JTable bestTable;
    private javax.swing.JScrollPane bestTableScroll;
    private javax.swing.JPanel chartHost;
    private javax.swing.JLabel chartLabel;
    private javax.swing.JButton exportSales;
    private javax.swing.JButton exportStock;
    private javax.swing.JLabel items;
    private javax.swing.JPanel itemsCard;
    private javax.swing.JLabel itemsLabel;
    private javax.swing.JLabel orders;
    private javax.swing.JPanel ordersCard;
    private javax.swing.JLabel ordersLabel;
    private javax.swing.JLabel revenue;
    private javax.swing.JPanel revenueCard;
    private javax.swing.JLabel revenueLabel;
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
