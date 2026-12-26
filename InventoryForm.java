package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class InventoryForm extends javax.swing.JFrame {
    private javax.swing.JButton bound_adjustButton;
    private javax.swing.JComboBox<String> bound_filterBox;
    private javax.swing.JLabel bound_inStock;
    private javax.swing.JTable bound_inventoryTable;
    private javax.swing.JLabel bound_low;
    private javax.swing.JLabel bound_out;
    private javax.swing.JTextField bound_queryField;
    private javax.swing.JButton bound_searchButton;
    private javax.swing.JLabel bound_total;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_adjustButton = Bindings.get(getContentPane(), "sandaluxe.adjustButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_filterBox = Bindings.get(getContentPane(), "sandaluxe.filterBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_inStock = Bindings.get(getContentPane(), "sandaluxe.inStock", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_inventoryTable = Bindings.get(getContentPane(), "sandaluxe.inventoryTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_low = Bindings.get(getContentPane(), "sandaluxe.low", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_out = Bindings.get(getContentPane(), "sandaluxe.out", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_queryField = Bindings.get(getContentPane(), "sandaluxe.queryField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_searchButton = Bindings.get(getContentPane(), "sandaluxe.searchButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_total = Bindings.get(getContentPane(), "sandaluxe.total", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public InventoryForm() {
        initComponents();
        bindControls();
        UI.combo(bound_filterBox,new String[]{"All stock","In stock","Low stock","Out of stock"}); UI.styleTable(bound_inventoryTable);
        
    }
    InventoryForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Inventory"); }
    private List<Product> rows=new ArrayList<Product>();
    private void setup() throws Exception{refresh();UI.action(bound_searchButton,this,()->refresh());bound_filterBox.addActionListener(e->UI.safe(this,()->refresh()));bound_queryField.addActionListener(e->UI.safe(this,()->refresh()));
        UI.action(bound_adjustButton,this,()->{Product p=rows.get(UI.row(bound_inventoryTable));String next=JOptionPane.showInputDialog(this,"New available stock for "+p.name+" / "+p.size,p.stock);if(next!=null){int qty=Integer.parseInt(next.trim());s.store.adjustStock(p.id,qty);refresh();}});}
    private void refresh() throws Exception {
        rows.clear();List<Object[]> data=new ArrayList<Object[]>();int t=0,in=0,l=0,o=0;
        String filter=bound_filterBox.getSelectedItem().toString(),query=bound_queryField.getText().toLowerCase(Locale.ROOT);
        for(Product p:UI.active(s.store.products())){
            t+=p.stock;if(p.stock>0)in++;if(p.stock>0&&p.stock<=5)l++;if(p.stock==0)o++;
            if(!(p.name+" "+p.size+" "+p.color).toLowerCase(Locale.ROOT).contains(query))continue;
            if(filter.equals("In stock")&&p.stock==0||filter.equals("Low stock")&&(p.stock==0||p.stock>5)||filter.equals("Out of stock")&&p.stock!=0)continue;
            rows.add(p);data.add(new Object[]{p.id,p.name,p.category,p.size,p.color,p.stock,p.stock==0?"Out of stock":p.stock<=5?"Low stock":"In stock"});
        }
        bound_total.setText(""+t);bound_inStock.setText(""+in);bound_low.setText(""+l);bound_out.setText(""+o);UI.table(bound_inventoryTable,new String[]{"SKU","Product","Category","Size","Color","Quantity","Status"},data);
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Inventory", true); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        total = new javax.swing.JLabel();
        totalCard = new javax.swing.JPanel();
        inStockLabel = new javax.swing.JLabel();
        inStock = new javax.swing.JLabel();
        inStockCard = new javax.swing.JPanel();
        lowLabel = new javax.swing.JLabel();
        low = new javax.swing.JLabel();
        lowCard = new javax.swing.JPanel();
        outLabel = new javax.swing.JLabel();
        out = new javax.swing.JLabel();
        outCard = new javax.swing.JPanel();
        queryField = new javax.swing.JTextField();
        filterBox = new javax.swing.JComboBox();
        searchButton = new javax.swing.JButton();
        adjustButton = new javax.swing.JButton();
        inventoryTableScroll = new javax.swing.JScrollPane();
        inventoryTable = new javax.swing.JTable();
        note = new javax.swing.JLabel();
        sideSidebar = new javax.swing.JPanel();
        sideUserLabel = new javax.swing.JLabel();
        sideModeLabel = new javax.swing.JLabel();
        sideBrand = new javax.swing.JLabel();
        sideNav0 = new javax.swing.JButton();
        sideNav1 = new javax.swing.JButton();
        sideNav2 = new javax.swing.JButton();
        sideNav3 = new javax.swing.JButton();
        sideNav4 = new javax.swing.JButton();
        sideNav6 = new javax.swing.JButton();
        sideNav5 = new javax.swing.JButton();
        sideLogoutButton = new javax.swing.JButton();
        sideSidebarArt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Inventory");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("Inventory");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 22, 980, 42));

        subLabel.setText("Monitor available stocks, sizes and low-stock alerts.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(246, 66, 980, 24));

        totalLabel.setText("TOTAL STOCK");
        totalLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        totalLabel.setForeground(new java.awt.Color(99, 98, 96));
        totalLabel.setName("sandaluxe.totalLabel"); // NOI18N
        workspacePanel.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 117, 214, 24));

        total.setText("—");
        total.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        total.setForeground(new java.awt.Color(94, 47, 67));
        total.setName("sandaluxe.total"); // NOI18N
        workspacePanel.add(total, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 142, 214, 46));

        totalCard.setBackground(new java.awt.Color(255, 255, 255));
        totalCard.setName("sandaluxe.totalCard"); // NOI18N
        totalCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(totalCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 108, 242, 91));

        inStockLabel.setText("IN-STOCK VARIANTS");
        inStockLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        inStockLabel.setForeground(new java.awt.Color(99, 98, 96));
        inStockLabel.setName("sandaluxe.inStockLabel"); // NOI18N
        workspacePanel.add(inStockLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 117, 214, 24));

        inStock.setText("—");
        inStock.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        inStock.setForeground(new java.awt.Color(94, 47, 67));
        inStock.setName("sandaluxe.inStock"); // NOI18N
        workspacePanel.add(inStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 142, 214, 46));

        inStockCard.setBackground(new java.awt.Color(255, 255, 255));
        inStockCard.setName("sandaluxe.inStockCard"); // NOI18N
        inStockCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(inStockCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(494, 108, 242, 91));

        lowLabel.setText("LOW STOCK (1–5)");
        lowLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lowLabel.setForeground(new java.awt.Color(99, 98, 96));
        lowLabel.setName("sandaluxe.lowLabel"); // NOI18N
        workspacePanel.add(lowLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 117, 214, 24));

        low.setText("—");
        low.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        low.setForeground(new java.awt.Color(94, 47, 67));
        low.setName("sandaluxe.low"); // NOI18N
        workspacePanel.add(low, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 142, 214, 46));

        lowCard.setBackground(new java.awt.Color(255, 255, 255));
        lowCard.setName("sandaluxe.lowCard"); // NOI18N
        lowCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(lowCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(744, 108, 242, 91));

        outLabel.setText("OUT OF STOCK");
        outLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        outLabel.setForeground(new java.awt.Color(99, 98, 96));
        outLabel.setName("sandaluxe.outLabel"); // NOI18N
        workspacePanel.add(outLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 117, 214, 24));

        out.setText("—");
        out.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        out.setForeground(new java.awt.Color(94, 47, 67));
        out.setName("sandaluxe.out"); // NOI18N
        workspacePanel.add(out, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 142, 214, 46));

        outCard.setBackground(new java.awt.Color(255, 255, 255));
        outCard.setName("sandaluxe.outCard"); // NOI18N
        outCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(outCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(994, 108, 242, 91));

        queryField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        queryField.setName("sandaluxe.queryField"); // NOI18N
        workspacePanel.add(queryField, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 215, 270, 36));

        filterBox.setName("sandaluxe.filterBox"); // NOI18N
        workspacePanel.add(filterBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(526, 215, 175, 36));

        searchButton.setText("Search");
        searchButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        searchButton.setBackground(new java.awt.Color(94, 47, 67));
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(false);
        searchButton.setName("sandaluxe.searchButton"); // NOI18N
        workspacePanel.add(searchButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(713, 215, 100, 36));

        adjustButton.setText("Update stock");
        adjustButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        adjustButton.setBackground(new java.awt.Color(94, 47, 67));
        adjustButton.setForeground(new java.awt.Color(255, 255, 255));
        adjustButton.setFocusPainted(false);
        adjustButton.setBorderPainted(false);
        adjustButton.setName("sandaluxe.adjustButton"); // NOI18N
        workspacePanel.add(adjustButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1061, 215, 175, 36));

        inventoryTableScroll.setName("sandaluxe.inventoryTableScroll"); // NOI18N

        inventoryTable.setAutoCreateRowSorter(true);
        inventoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "SKU", "Product", "Category", "Size", "Color", "Quantity", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        inventoryTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        inventoryTable.setFillsViewportHeight(true);
        inventoryTable.setGridColor(new java.awt.Color(232, 227, 222));
        inventoryTable.setName("sandaluxe.inventoryTable"); // NOI18N
        inventoryTable.setRowHeight(36);
        inventoryTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        inventoryTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        inventoryTable.setShowVerticalLines(false);
        inventoryTableScroll.setViewportView(inventoryTable);

        workspacePanel.add(inventoryTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 270, 992, 389));

        note.setText("Low stock means 1–5 units. Checkout automatically updates the inventory.");
        note.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        note.setForeground(new java.awt.Color(99, 98, 96));
        note.setName("sandaluxe.note"); // NOI18N
        workspacePanel.add(note, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 674, 992, 25));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Administrator");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 200, 22));

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 194, 54));

        sideNav0.setBackground(new java.awt.Color(94, 47, 67));
        sideNav0.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(255, 255, 255));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-light.png"))); // NOI18N
        sideNav0.setText("Dashboard");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 196, 43));

        sideNav1.setBackground(new java.awt.Color(94, 47, 67));
        sideNav1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(255, 255, 255));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-light.png"))); // NOI18N
        sideNav1.setText("Products");
        sideNav1.setBorderPainted(false);
        sideNav1.setFocusPainted(false);
        sideNav1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav1.setIconTextGap(10);
        sideNav1.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav1.setName("sandaluxe.sideNav1"); // NOI18N
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 196, 43));

        sideNav2.setBackground(new java.awt.Color(244, 199, 213));
        sideNav2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav2.setForeground(new java.awt.Color(94, 47, 67));
        sideNav2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-2-dark.png"))); // NOI18N
        sideNav2.setText("Inventory");
        sideNav2.setBorderPainted(false);
        sideNav2.setFocusPainted(false);
        sideNav2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav2.setIconTextGap(10);
        sideNav2.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav2.setName("sandaluxe.sideNav2"); // NOI18N
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 196, 43));

        sideNav3.setBackground(new java.awt.Color(94, 47, 67));
        sideNav3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav3.setForeground(new java.awt.Color(255, 255, 255));
        sideNav3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-3-light.png"))); // NOI18N
        sideNav3.setText("Sales");
        sideNav3.setBorderPainted(false);
        sideNav3.setFocusPainted(false);
        sideNav3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav3.setIconTextGap(10);
        sideNav3.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav3.setName("sandaluxe.sideNav3"); // NOI18N
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 196, 43));

        sideNav4.setBackground(new java.awt.Color(94, 47, 67));
        sideNav4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav4.setForeground(new java.awt.Color(255, 255, 255));
        sideNav4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-4-light.png"))); // NOI18N
        sideNav4.setText("Customers");
        sideNav4.setBorderPainted(false);
        sideNav4.setFocusPainted(false);
        sideNav4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav4.setIconTextGap(10);
        sideNav4.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav4.setName("sandaluxe.sideNav4"); // NOI18N
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 196, 43));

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
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, 196, 43));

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
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 196, 43));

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
    private javax.swing.JButton adjustButton;
    private javax.swing.JComboBox filterBox;
    private javax.swing.JLabel inStock;
    private javax.swing.JPanel inStockCard;
    private javax.swing.JLabel inStockLabel;
    private javax.swing.JTable inventoryTable;
    private javax.swing.JScrollPane inventoryTableScroll;
    private javax.swing.JLabel low;
    private javax.swing.JPanel lowCard;
    private javax.swing.JLabel lowLabel;
    private javax.swing.JLabel note;
    private javax.swing.JLabel out;
    private javax.swing.JPanel outCard;
    private javax.swing.JLabel outLabel;
    private javax.swing.JTextField queryField;
    private javax.swing.JButton searchButton;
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
    private javax.swing.JLabel total;
    private javax.swing.JPanel totalCard;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
