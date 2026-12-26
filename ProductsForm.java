package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class ProductsForm extends javax.swing.JFrame {
    private javax.swing.JButton bound_addButton;
    private javax.swing.JButton bound_archiveButton;
    private javax.swing.JLabel bound_category;
    private javax.swing.JComboBox<String> bound_categoryBox;
    private javax.swing.JButton bound_editButton;
    private javax.swing.JButton bound_filterButton;
    private javax.swing.JLabel bound_preview;
    private javax.swing.JTable bound_productTable;
    private javax.swing.JTextField bound_searchField;
    private javax.swing.JLabel bound_selectedDetail;
    private javax.swing.JLabel bound_selectedName;
    private javax.swing.JLabel bound_total;
    private javax.swing.JLabel bound_units;
    private javax.swing.JLabel bound_value;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_addButton = Bindings.get(getContentPane(), "sandaluxe.addButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_archiveButton = Bindings.get(getContentPane(), "sandaluxe.archiveButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_category = Bindings.get(getContentPane(), "sandaluxe.category", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_categoryBox = Bindings.get(getContentPane(), "sandaluxe.categoryBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_editButton = Bindings.get(getContentPane(), "sandaluxe.editButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_filterButton = Bindings.get(getContentPane(), "sandaluxe.filterButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_preview = Bindings.get(getContentPane(), "sandaluxe.preview", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_productTable = Bindings.get(getContentPane(), "sandaluxe.productTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_searchField = Bindings.get(getContentPane(), "sandaluxe.searchField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_selectedDetail = Bindings.get(getContentPane(), "sandaluxe.selectedDetail", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_selectedName = Bindings.get(getContentPane(), "sandaluxe.selectedName", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_total = Bindings.get(getContentPane(), "sandaluxe.total", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_units = Bindings.get(getContentPane(), "sandaluxe.units", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_value = Bindings.get(getContentPane(), "sandaluxe.value", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public ProductsForm() {
        initComponents();
        bindControls();
        UI.combo(bound_categoryBox,new String[]{"All categories","Slides","Strappy Sandals","Wedges and Platforms","Heeled Sandals","Other Sandals"}); UI.styleTable(bound_productTable); 
        
    }
    ProductsForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Products"); }
    private List<Product> rows=new ArrayList<Product>();
    private void setup() throws Exception {
        refresh();UI.action(bound_filterButton,this,()->refresh());bound_searchField.addActionListener(e->UI.safe(this,()->refresh()));bound_categoryBox.addActionListener(e->UI.safe(this,()->refresh()));
        UI.action(bound_addButton,this,()->edit(null));UI.action(bound_editButton,this,()->edit(selected()));
        UI.action(bound_archiveButton,this,()->{Product p=selected();if(UI.confirm(this,(p.active?"Archive ":"Restore ")+p.name+" / "+p.size+"?")){s.store.saveProduct(new Product(p.id,p.name,p.category,p.size,p.color,p.price,p.stock,p.image,!p.active));refresh();}});
        bound_productTable.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&bound_productTable.getSelectedRow()>=0){Product p=selected();UI.icon(bound_preview,p.image);bound_selectedName.setText(p.name);bound_selectedDetail.setText(p.size+"  |  "+p.color+"  |  "+peso(p.price));}});
    }
    private Product selected(){return rows.get(UI.row(bound_productTable));}
    private void refresh() throws Exception{
        List<Product> all=s.store.products();rows.clear();List<Object[]> data=new ArrayList<Object[]>();
        int a=0,sum=0;Set<String> cats=new HashSet<String>();BigDecimal worth=BigDecimal.ZERO;
        String query=bound_searchField.getText().toLowerCase(Locale.ROOT);String categoryText=bound_categoryBox.getSelectedItem().toString();
        for(Product p:all){if(p.active){a++;sum+=p.stock;cats.add(p.category);worth=worth.add(p.price.multiply(BigDecimal.valueOf(p.stock)));}
            if(!(p.name+" "+p.color+" "+p.size+" "+p.id).toLowerCase(Locale.ROOT).contains(query)||(!categoryText.equals("All categories")&&!categoryText.equals(p.category)))continue;
            rows.add(p);data.add(new Object[]{p.id,p.name,p.category,p.size,p.color,peso(p.price),p.stock,p.active?"Active":"Archived"});
        }
        bound_total.setText(""+a);bound_category.setText(""+cats.size());bound_units.setText(""+sum);bound_value.setText(peso(worth));UI.table(bound_productTable,new String[]{"ID","Product","Category","Size","Color","Price","Stock","Status"},data);
    }
    private void edit(Product old) throws Exception{
        JTextField name=new JTextField(old==null?"":old.name),color=new JTextField(old==null?"":old.color),price=new JTextField(old==null?"":old.price.toString()),stock=new JTextField(old==null?"0":""+old.stock);
        JComboBox<String> cat=new JComboBox<String>(CATEGORIES),size=new JComboBox<String>(SIZES);
        if(old!=null){cat.setSelectedItem(old.category);size.setSelectedItem(old.size);}
        JComboBox<String> photo=new JComboBox<String>(new String[]{"","product1.jpg","product2.jpg","product3.jpg","product4.jpg","product5.jpg","product6.jpg","product7.jpg","product8.jpg"});
        if(old!=null&&old.image!=null){photo.setSelectedItem(old.image);}photo.setEditable(true);
        if(JOptionPane.showConfirmDialog(this,UI.form("Name",name,"Category",cat,"Size",size,"Color",color,"Price (PHP)",price,"Stock",stock,"Image filename",photo),old==null?"Add variant":"Edit variant",JOptionPane.OK_CANCEL_OPTION)!=JOptionPane.OK_OPTION)return;
        int qty=Integer.parseInt(stock.getText().trim());if(qty<0)throw new IllegalArgumentException("Stock must be non-negative.");
        String image=photo.getSelectedItem().toString();if(!image.isEmpty()&&!image.matches("[A-Za-z0-9_. -]+"))throw new IllegalArgumentException("Use an image filename only.");
        s.store.saveProduct(new Product(old==null?0:old.id,required(name.getText(),"Product name"),cat.getSelectedItem().toString(),size.getSelectedItem().toString(),required(color.getText(),"Color"),money(price.getText()),qty,image,old==null||old.active));refresh();
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Products", true); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        total = new javax.swing.JLabel();
        totalCard = new javax.swing.JPanel();
        categoryLabel = new javax.swing.JLabel();
        category = new javax.swing.JLabel();
        categoryCard = new javax.swing.JPanel();
        unitsLabel = new javax.swing.JLabel();
        units = new javax.swing.JLabel();
        unitsCard = new javax.swing.JPanel();
        valueLabel = new javax.swing.JLabel();
        value = new javax.swing.JLabel();
        valueCard = new javax.swing.JPanel();
        searchLabel = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        categoryBox = new javax.swing.JComboBox();
        filterButton = new javax.swing.JButton();
        addButton = new javax.swing.JButton();
        productTableScroll = new javax.swing.JScrollPane();
        productTable = new javax.swing.JTable();
        preview = new javax.swing.JLabel();
        selectedName = new javax.swing.JLabel();
        selectedDetail = new javax.swing.JLabel();
        editButton = new javax.swing.JButton();
        archiveButton = new javax.swing.JButton();
        foot = new javax.swing.JLabel();
        sideSidebarArt = new javax.swing.JLabel();
        sideSidebar = new javax.swing.JPanel();
        sideUserLabel = new javax.swing.JLabel();
        sideModeLabel = new javax.swing.JLabel();
        sideBrand = new javax.swing.JLabel();
        sideNav0 = new javax.swing.JButton();
        sideNav1 = new javax.swing.JButton();
        sideNav2 = new javax.swing.JButton();
        sideNav3 = new javax.swing.JButton();
        sideNav4 = new javax.swing.JButton();
        sideNav5 = new javax.swing.JButton();
        sideNav6 = new javax.swing.JButton();
        sideLogoutButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Products");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("Products");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 22, 980, 42));

        subLabel.setText("Manage sandals items, prices, categories and available variants.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(246, 66, 980, 24));

        totalLabel.setText("ACTIVE VARIANTS");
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

        categoryLabel.setText("CATEGORIES");
        categoryLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        categoryLabel.setForeground(new java.awt.Color(99, 98, 96));
        categoryLabel.setName("sandaluxe.categoryLabel"); // NOI18N
        workspacePanel.add(categoryLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 117, 214, 24));

        category.setText("—");
        category.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        category.setForeground(new java.awt.Color(94, 47, 67));
        category.setName("sandaluxe.category"); // NOI18N
        workspacePanel.add(category, new org.netbeans.lib.awtextra.AbsoluteConstraints(508, 142, 214, 46));

        categoryCard.setBackground(new java.awt.Color(255, 255, 255));
        categoryCard.setName("sandaluxe.categoryCard"); // NOI18N
        categoryCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(categoryCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(494, 108, 242, 91));

        unitsLabel.setText("STOCK UNITS");
        unitsLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        unitsLabel.setForeground(new java.awt.Color(99, 98, 96));
        unitsLabel.setName("sandaluxe.unitsLabel"); // NOI18N
        workspacePanel.add(unitsLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 117, 214, 24));

        units.setText("—");
        units.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        units.setForeground(new java.awt.Color(94, 47, 67));
        units.setName("sandaluxe.units"); // NOI18N
        workspacePanel.add(units, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 142, 214, 46));

        unitsCard.setBackground(new java.awt.Color(255, 255, 255));
        unitsCard.setName("sandaluxe.unitsCard"); // NOI18N
        unitsCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(unitsCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(744, 108, 242, 91));

        valueLabel.setText("INVENTORY VALUE");
        valueLabel.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        valueLabel.setForeground(new java.awt.Color(99, 98, 96));
        valueLabel.setName("sandaluxe.valueLabel"); // NOI18N
        workspacePanel.add(valueLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 117, 214, 24));

        value.setText("—");
        value.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        value.setForeground(new java.awt.Color(94, 47, 67));
        value.setName("sandaluxe.value"); // NOI18N
        workspacePanel.add(value, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 142, 214, 46));

        valueCard.setBackground(new java.awt.Color(255, 255, 255));
        valueCard.setName("sandaluxe.valueCard"); // NOI18N
        valueCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(valueCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(994, 108, 242, 91));

        searchLabel.setText("Search");
        searchLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        searchLabel.setForeground(new java.awt.Color(94, 47, 67));
        searchLabel.setName("sandaluxe.searchLabel"); // NOI18N
        workspacePanel.add(searchLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 217, 70, 27));

        searchField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchField.setName("sandaluxe.searchField"); // NOI18N
        workspacePanel.add(searchField, new org.netbeans.lib.awtextra.AbsoluteConstraints(314, 215, 265, 34));

        categoryBox.setName("sandaluxe.categoryBox"); // NOI18N
        workspacePanel.add(categoryBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(589, 215, 170, 34));

        filterButton.setText("Search");
        filterButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        filterButton.setBackground(new java.awt.Color(94, 47, 67));
        filterButton.setForeground(new java.awt.Color(255, 255, 255));
        filterButton.setFocusPainted(false);
        filterButton.setBorderPainted(false);
        filterButton.setName("sandaluxe.filterButton"); // NOI18N
        workspacePanel.add(filterButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(769, 215, 90, 34));

        addButton.setText("+ Add product");
        addButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton.setBackground(new java.awt.Color(94, 47, 67));
        addButton.setForeground(new java.awt.Color(255, 255, 255));
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
        addButton.setName("sandaluxe.addButton"); // NOI18N
        workspacePanel.add(addButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1071, 215, 165, 34));

        productTableScroll.setName("sandaluxe.productTableScroll"); // NOI18N

        productTable.setAutoCreateRowSorter(true);
        productTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Product", "Category", "Size", "Color", "Price", "Stock", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        productTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        productTable.setFillsViewportHeight(true);
        productTable.setGridColor(new java.awt.Color(232, 227, 222));
        productTable.setName("sandaluxe.productTable"); // NOI18N
        productTable.setRowHeight(36);
        productTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        productTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        productTable.setShowVerticalLines(false);
        productTableScroll.setViewportView(productTable);

        workspacePanel.add(productTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 269, 729, 373));

        preview.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        preview.setForeground(new java.awt.Color(94, 47, 67));
        preview.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        preview.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        preview.setName("sandaluxe.preview"); // NOI18N
        workspacePanel.add(preview, new org.netbeans.lib.awtextra.AbsoluteConstraints(992, 274, 244, 207));

        selectedName.setText("Select a product");
        selectedName.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        selectedName.setForeground(new java.awt.Color(94, 47, 67));
        selectedName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        selectedName.setName("sandaluxe.selectedName"); // NOI18N
        workspacePanel.add(selectedName, new org.netbeans.lib.awtextra.AbsoluteConstraints(993, 493, 242, 34));

        selectedDetail.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        selectedDetail.setForeground(new java.awt.Color(99, 98, 96));
        selectedDetail.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        selectedDetail.setName("sandaluxe.selectedDetail"); // NOI18N
        workspacePanel.add(selectedDetail, new org.netbeans.lib.awtextra.AbsoluteConstraints(993, 526, 242, 31));

        editButton.setText("Edit selected");
        editButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        editButton.setBackground(new java.awt.Color(94, 47, 67));
        editButton.setForeground(new java.awt.Color(255, 255, 255));
        editButton.setFocusPainted(false);
        editButton.setBorderPainted(false);
        editButton.setName("sandaluxe.editButton"); // NOI18N
        workspacePanel.add(editButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(992, 565, 244, 38));

        archiveButton.setText("Archive / Restore");
        archiveButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        archiveButton.setBackground(new java.awt.Color(235, 231, 226));
        archiveButton.setForeground(new java.awt.Color(94, 47, 67));
        archiveButton.setFocusPainted(false);
        archiveButton.setBorderPainted(false);
        archiveButton.setName("sandaluxe.archiveButton"); // NOI18N
        workspacePanel.add(archiveButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(992, 610, 244, 38));

        foot.setText("Products are managed by size and color variant. Archiving preserves order history.");
        foot.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        foot.setForeground(new java.awt.Color(99, 98, 96));
        foot.setName("sandaluxe.foot"); // NOI18N
        workspacePanel.add(foot, new org.netbeans.lib.awtextra.AbsoluteConstraints(245, 668, 990, 29));

        sideSidebarArt.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        workspacePanel.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 586, 220, 144));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Administrator");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 200, 22));

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 194, 54));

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

        sideNav1.setBackground(new java.awt.Color(244, 199, 213));
        sideNav1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(94, 47, 67));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-dark.png"))); // NOI18N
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
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 520, 196, 43));

        workspacePanel.add(sideSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 220, 730));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JButton archiveButton;
    private javax.swing.JLabel category;
    private javax.swing.JComboBox categoryBox;
    private javax.swing.JPanel categoryCard;
    private javax.swing.JLabel categoryLabel;
    private javax.swing.JButton editButton;
    private javax.swing.JButton filterButton;
    private javax.swing.JLabel foot;
    private javax.swing.JLabel preview;
    private javax.swing.JTable productTable;
    private javax.swing.JScrollPane productTableScroll;
    private javax.swing.JTextField searchField;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JLabel selectedDetail;
    private javax.swing.JLabel selectedName;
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
    private javax.swing.JLabel units;
    private javax.swing.JPanel unitsCard;
    private javax.swing.JLabel unitsLabel;
    private javax.swing.JLabel value;
    private javax.swing.JPanel valueCard;
    private javax.swing.JLabel valueLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
