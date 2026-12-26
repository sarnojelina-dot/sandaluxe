package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class OrdersForm extends javax.swing.JFrame {
    private javax.swing.JButton bound_cancelButton;
    private javax.swing.JLabel bound_countLabel;
    private javax.swing.JComboBox<String> bound_filterBox;
    private javax.swing.JTable bound_orderTable;
    private javax.swing.JButton bound_receiptButton;
    private javax.swing.JButton bound_searchButton;
    private javax.swing.JTextField bound_searchField;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_cancelButton = Bindings.get(getContentPane(), "sandaluxe.cancelButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_countLabel = Bindings.get(getContentPane(), "sandaluxe.countLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_filterBox = Bindings.get(getContentPane(), "sandaluxe.filterBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_orderTable = Bindings.get(getContentPane(), "sandaluxe.orderTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_receiptButton = Bindings.get(getContentPane(), "sandaluxe.receiptButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_searchButton = Bindings.get(getContentPane(), "sandaluxe.searchButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_searchField = Bindings.get(getContentPane(), "sandaluxe.searchField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
    }

    private Session s;
    public OrdersForm() {
        initComponents();
        bindControls();
         UI.styleTable(bound_orderTable);
        
    }
    OrdersForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "My Orders"); }
    private List<Order> rows=new ArrayList<Order>();
    private void setup() throws Exception {
        
        refresh();UI.action(bound_searchButton,this,()->refresh());bound_filterBox.addActionListener(e->UI.safe(this,()->refresh()));bound_searchField.addActionListener(e->UI.safe(this,()->refresh()));
        UI.action(bound_receiptButton,this,()->UI.receipt(this,rows.get(UI.row(bound_orderTable))));
        UI.action(bound_cancelButton,this,()->{Order o=rows.get(UI.row(bound_orderTable));if(!o.status.equals("Pending"))throw new IllegalArgumentException("Only pending orders may be cancelled by customers.");if(UI.confirm(this,"Cancel "+o.number()+"?")){s.store.updateStatus(o.id,"Cancelled");refresh();}});
    }
    private void refresh()throws Exception{
        rows.clear();List<Object[]> data=new ArrayList<Object[]>();String filter=bound_filterBox.getSelectedItem().toString(),query=bound_searchField.getText().toLowerCase(Locale.ROOT);
        for(Order o:s.store.orders(s.user.id)){if(!filter.equals("All statuses")&&!o.status.equals(filter))continue;if(!(o.number()+" "+UI.items(o)).toLowerCase(Locale.ROOT).contains(query))continue;
            rows.add(o);data.add(new Object[]{o.number(),o.created,UI.items(o),peso(o.total),o.payment,o.status});}
        UI.table(bound_orderTable,new String[]{"Order #","Date","Products","Total","Payment","Status"},data);bound_countLabel.setText(rows.size()+" order(s)");
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("My Orders", false); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        filterLabel = new javax.swing.JLabel();
        filterBox = new javax.swing.JComboBox();
        searchField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        receiptButton = new javax.swing.JButton();
        orderTableScroll = new javax.swing.JScrollPane();
        orderTable = new javax.swing.JTable();
        countLabel = new javax.swing.JLabel();
        cancelButton = new javax.swing.JButton();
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
        setTitle("SANDALUXE | My Orders");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("My Orders");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 22, 980, 42));

        subLabel.setText("Track and manage your sandals orders.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(246, 66, 980, 24));

        filterLabel.setText("Order status");
        filterLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        filterLabel.setForeground(new java.awt.Color(94, 47, 67));
        filterLabel.setName("sandaluxe.filterLabel"); // NOI18N
        workspacePanel.add(filterLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 110, 110, 31));

        filterBox.setModel(new javax.swing.DefaultComboBoxModel(new String[]{"All statuses","Pending","Processing","Shipped","Completed","Cancelled"}));
        filterBox.setName("sandaluxe.filterBox"); // NOI18N
        workspacePanel.add(filterBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(356, 110, 185, 35));

        searchField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchField.setName("sandaluxe.searchField"); // NOI18N
        workspacePanel.add(searchField, new org.netbeans.lib.awtextra.AbsoluteConstraints(558, 110, 285, 35));

        searchButton.setText("Search");
        searchButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        searchButton.setBackground(new java.awt.Color(94, 47, 67));
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(false);
        searchButton.setName("sandaluxe.searchButton"); // NOI18N
        workspacePanel.add(searchButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(853, 110, 101, 35));

        receiptButton.setText("View details / Receipt");
        receiptButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        receiptButton.setBackground(new java.awt.Color(94, 47, 67));
        receiptButton.setForeground(new java.awt.Color(255, 255, 255));
        receiptButton.setFocusPainted(false);
        receiptButton.setBorderPainted(false);
        receiptButton.setName("sandaluxe.receiptButton"); // NOI18N
        workspacePanel.add(receiptButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(973, 110, 263, 35));

        orderTableScroll.setName("sandaluxe.orderTableScroll"); // NOI18N

        orderTable.setAutoCreateRowSorter(true);
        orderTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order #", "Date", "Products", "Total", "Payment", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        orderTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        orderTable.setFillsViewportHeight(true);
        orderTable.setGridColor(new java.awt.Color(232, 227, 222));
        orderTable.setName("sandaluxe.orderTable"); // NOI18N
        orderTable.setRowHeight(36);
        orderTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        orderTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        orderTable.setShowVerticalLines(false);
        orderTableScroll.setViewportView(orderTable);

        workspacePanel.add(orderTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 161, 992, 500));

        countLabel.setText("0 orders");
        countLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        countLabel.setForeground(new java.awt.Color(99, 98, 96));
        countLabel.setName("sandaluxe.countLabel"); // NOI18N
        workspacePanel.add(countLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 674, 380, 30));

        cancelButton.setText("Cancel pending order");
        cancelButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        cancelButton.setBackground(new java.awt.Color(235, 231, 226));
        cancelButton.setForeground(new java.awt.Color(94, 47, 67));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.setName("sandaluxe.cancelButton"); // NOI18N
        workspacePanel.add(cancelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(992, 670, 244, 36));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 194, 54));

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Customer");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 200, 22));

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
        sideNav2.setText("Shopping Cart");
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

        sideNav4.setBackground(new java.awt.Color(244, 199, 213));
        sideNav4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav4.setForeground(new java.awt.Color(94, 47, 67));
        sideNav4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-4-dark.png"))); // NOI18N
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
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 530, 196, 43));

        sideSidebarArt.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        sideSidebar.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 580, 220, -1));

        workspacePanel.add(sideSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 220, 730));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel countLabel;
    private javax.swing.JComboBox filterBox;
    private javax.swing.JLabel filterLabel;
    private javax.swing.JTable orderTable;
    private javax.swing.JScrollPane orderTableScroll;
    private javax.swing.JButton receiptButton;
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
    private javax.swing.JLabel subLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
