package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class SalesForm extends javax.swing.JFrame {
    private javax.swing.JPanel bound_chartHost;
    private javax.swing.JLabel bound_count;
    private javax.swing.JButton bound_detailsButton;
    private javax.swing.JComboBox<String> bound_filterBox;
    private javax.swing.JLabel bound_pending;
    private javax.swing.JLabel bound_sales;
    private javax.swing.JTable bound_salesTable;
    private javax.swing.JLabel bound_sold;
    private javax.swing.JButton bound_statusButton;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_chartHost = Bindings.get(getContentPane(), "sandaluxe.chartHost", javax.swing.JPanel.class, () -> new javax.swing.JPanel());
        bound_count = Bindings.get(getContentPane(), "sandaluxe.count", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_detailsButton = Bindings.get(getContentPane(), "sandaluxe.detailsButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_filterBox = Bindings.get(getContentPane(), "sandaluxe.filterBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_pending = Bindings.get(getContentPane(), "sandaluxe.pending", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_sales = Bindings.get(getContentPane(), "sandaluxe.sales", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_salesTable = Bindings.get(getContentPane(), "sandaluxe.salesTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_sold = Bindings.get(getContentPane(), "sandaluxe.sold", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_statusButton = Bindings.get(getContentPane(), "sandaluxe.statusButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
    }

    private Session s;
    public SalesForm() {
        initComponents();
        bindControls();
        UI.combo(bound_filterBox,new String[]{"All statuses","Pending","Processing","Shipped","Completed","Cancelled"}); UI.styleTable(bound_salesTable);
        
    }
    SalesForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Sales"); }
    private List<Order> rows=new ArrayList<Order>();
    private void setup() throws Exception {
        refresh();bound_filterBox.addActionListener(e->UI.safe(this,()->refresh()));
        UI.action(bound_detailsButton,this,()->UI.receipt(this,rows.get(UI.row(bound_salesTable))));
        UI.action(bound_statusButton,this,()->{
            Order o=rows.get(UI.row(bound_salesTable));List<String> allowed=new ArrayList<String>();for(String state:STATUSES)if(canMove(o.status,state))allowed.add(state);
            String next=(String)JOptionPane.showInputDialog(this,"Update "+o.number(),"Order status",JOptionPane.PLAIN_MESSAGE,null,allowed.toArray(),o.status);
            if(next!=null&&UI.confirm(this,"Set order to "+next+"?")){s.store.updateStatus(o.id,next);refresh();}
        });
    }
    private void refresh() throws Exception{
        List<Order> all=s.store.orders(0);rows.clear();List<Object[]> data=new ArrayList<Object[]>();int wait=0,qty=0;
        String filter=bound_filterBox.getSelectedItem().toString();
        for(Order o:all){if(o.status.equals("Pending"))wait++;if(o.status.equals("Completed"))for(Line l:o.lines)qty+=l.qty;
            if(!filter.equals("All statuses")&&!filter.equals(o.status))continue;rows.add(o);
            data.add(new Object[]{o.number(),o.customer,o.created,peso(o.total),o.method,o.payment,o.status});}
        bound_sales.setText(peso(UI.revenue(all)));bound_count.setText(""+all.size());bound_pending.setText(""+wait);bound_sold.setText(""+qty);
        bound_chartHost.removeAll();bound_chartHost.add(new UI.Chart(all),BorderLayout.CENTER);bound_chartHost.revalidate();bound_chartHost.repaint();
        UI.table(bound_salesTable,new String[]{"Order #","Customer","Date","Total","Payment type","Payment","Status"},data);
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Sales", true); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        salesLabel = new javax.swing.JLabel();
        sales = new javax.swing.JLabel();
        salesCard = new javax.swing.JPanel();
        countLabel = new javax.swing.JLabel();
        count = new javax.swing.JLabel();
        countCard = new javax.swing.JPanel();
        pendingLabel = new javax.swing.JLabel();
        pending = new javax.swing.JLabel();
        pendingCard = new javax.swing.JPanel();
        soldLabel = new javax.swing.JLabel();
        sold = new javax.swing.JLabel();
        soldCard = new javax.swing.JPanel();
        chartHeading = new javax.swing.JLabel();
        chartHost = new javax.swing.JPanel();
        historyHeading = new javax.swing.JLabel();
        filterBox = new javax.swing.JComboBox();
        detailsButton = new javax.swing.JButton();
        statusButton = new javax.swing.JButton();
        salesTableScroll = new javax.swing.JScrollPane();
        salesTable = new javax.swing.JTable();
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
        setTitle("SANDALUXE | Sales");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("Sales");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 22, 980, 42));

        subLabel.setText("Manage orders, payments and transaction history.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(246, 66, 980, 24));

        salesLabel.setText("COMPLETED SALES");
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

        countLabel.setText("TOTAL ORDERS");
        countLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        countLabel.setForeground(new java.awt.Color(99, 98, 96));
        countLabel.setName("sandaluxe.countLabel"); // NOI18N
        workspacePanel.add(countLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 117, 214, 24));

        count.setText("—");
        count.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        count.setForeground(new java.awt.Color(94, 47, 67));
        count.setName("sandaluxe.count"); // NOI18N
        workspacePanel.add(count, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 142, 214, 46));

        countCard.setBackground(new java.awt.Color(255, 255, 255));
        countCard.setName("sandaluxe.countCard"); // NOI18N
        countCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(countCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(494, 108, 242, 91));

        pendingLabel.setText("PENDING ORDERS");
        pendingLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        pendingLabel.setForeground(new java.awt.Color(99, 98, 96));
        pendingLabel.setName("sandaluxe.pendingLabel"); // NOI18N
        workspacePanel.add(pendingLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 117, 214, 24));

        pending.setText("—");
        pending.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        pending.setForeground(new java.awt.Color(94, 47, 67));
        pending.setName("sandaluxe.pending"); // NOI18N
        workspacePanel.add(pending, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 142, 214, 46));

        pendingCard.setBackground(new java.awt.Color(255, 255, 255));
        pendingCard.setName("sandaluxe.pendingCard"); // NOI18N
        pendingCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(pendingCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(744, 108, 242, 91));

        soldLabel.setText("ITEMS SOLD");
        soldLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        soldLabel.setForeground(new java.awt.Color(99, 98, 96));
        soldLabel.setName("sandaluxe.soldLabel"); // NOI18N
        workspacePanel.add(soldLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 117, 214, 24));

        sold.setText("—");
        sold.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        sold.setForeground(new java.awt.Color(94, 47, 67));
        sold.setName("sandaluxe.sold"); // NOI18N
        workspacePanel.add(sold, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 142, 214, 46));

        soldCard.setBackground(new java.awt.Color(255, 255, 255));
        soldCard.setName("sandaluxe.soldCard"); // NOI18N
        soldCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(soldCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(994, 108, 242, 91));

        chartHeading.setText("Sales performance");
        chartHeading.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        chartHeading.setForeground(new java.awt.Color(94, 47, 67));
        chartHeading.setName("sandaluxe.chartHeading"); // NOI18N
        workspacePanel.add(chartHeading, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 215, 600, 31));

        chartHost.setBackground(new java.awt.Color(255, 255, 255));
        chartHost.setName("sandaluxe.chartHost"); // NOI18N
        chartHost.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(chartHost, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 254, 992, 180));

        historyHeading.setText("Transaction history");
        historyHeading.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        historyHeading.setForeground(new java.awt.Color(94, 47, 67));
        historyHeading.setName("sandaluxe.historyHeading"); // NOI18N
        workspacePanel.add(historyHeading, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 445, 350, 27));

        filterBox.setName("sandaluxe.filterBox"); // NOI18N
        workspacePanel.add(filterBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 442, 165, 34));

        detailsButton.setText("Order details");
        detailsButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        detailsButton.setBackground(new java.awt.Color(94, 47, 67));
        detailsButton.setForeground(new java.awt.Color(255, 255, 255));
        detailsButton.setFocusPainted(false);
        detailsButton.setBorderPainted(false);
        detailsButton.setName("sandaluxe.detailsButton"); // NOI18N
        workspacePanel.add(detailsButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(835, 442, 180, 34));

        statusButton.setText("Update status");
        statusButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        statusButton.setBackground(new java.awt.Color(94, 47, 67));
        statusButton.setForeground(new java.awt.Color(255, 255, 255));
        statusButton.setFocusPainted(false);
        statusButton.setBorderPainted(false);
        statusButton.setName("sandaluxe.statusButton"); // NOI18N
        workspacePanel.add(statusButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1025, 442, 211, 34));

        salesTableScroll.setName("sandaluxe.salesTableScroll"); // NOI18N

        salesTable.setAutoCreateRowSorter(true);
        salesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order #", "Customer", "Date", "Total", "Payment type", "Payment", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        salesTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        salesTable.setFillsViewportHeight(true);
        salesTable.setGridColor(new java.awt.Color(232, 227, 222));
        salesTable.setName("sandaluxe.salesTable"); // NOI18N
        salesTable.setRowHeight(36);
        salesTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        salesTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        salesTable.setShowVerticalLines(false);
        salesTableScroll.setViewportView(salesTable);

        workspacePanel.add(salesTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 486, 992, 213));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 194, 54));

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Administrator");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 200, 22));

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
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 196, 43));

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
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 196, 43));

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
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 196, 43));

        sideNav3.setBackground(new java.awt.Color(244, 199, 213));
        sideNav3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav3.setForeground(new java.awt.Color(94, 47, 67));
        sideNav3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-3-dark.png"))); // NOI18N
        sideNav3.setText("Sales");
        sideNav3.setBorderPainted(false);
        sideNav3.setFocusPainted(false);
        sideNav3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav3.setIconTextGap(10);
        sideNav3.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav3.setName("sandaluxe.sideNav3"); // NOI18N
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 196, 43));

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
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 196, 43));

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
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 196, 43));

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
    private javax.swing.JLabel chartHeading;
    private javax.swing.JPanel chartHost;
    private javax.swing.JLabel count;
    private javax.swing.JPanel countCard;
    private javax.swing.JLabel countLabel;
    private javax.swing.JButton detailsButton;
    private javax.swing.JComboBox filterBox;
    private javax.swing.JLabel historyHeading;
    private javax.swing.JLabel pending;
    private javax.swing.JPanel pendingCard;
    private javax.swing.JLabel pendingLabel;
    private javax.swing.JLabel sales;
    private javax.swing.JPanel salesCard;
    private javax.swing.JLabel salesLabel;
    private javax.swing.JTable salesTable;
    private javax.swing.JScrollPane salesTableScroll;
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
    private javax.swing.JLabel sold;
    private javax.swing.JPanel soldCard;
    private javax.swing.JLabel soldLabel;
    private javax.swing.JButton statusButton;
    private javax.swing.JLabel subLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
