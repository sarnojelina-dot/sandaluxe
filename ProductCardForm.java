package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class ProductCardForm extends javax.swing.JPanel {
    private javax.swing.JButton bound_addButton;
    private javax.swing.JLabel bound_nameLabel;
    private javax.swing.JLabel bound_photo;
    private javax.swing.JLabel bound_priceLabel;
    private javax.swing.JLabel bound_stockLabel;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_addButton = Bindings.get(this, "sandaluxe.addButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_nameLabel = Bindings.get(this, "sandaluxe.nameLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_photo = Bindings.get(this, "sandaluxe.photo", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_priceLabel = Bindings.get(this, "sandaluxe.priceLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_stockLabel = Bindings.get(this, "sandaluxe.stockLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }


    public ProductCardForm() {
        initComponents();
        bindControls();
        
        
    }
    void configure(Session s,List<Product> variants){
        UI.icon(bound_photo,variants.get(0).image);
        bindProduct(this,s,variants,bound_nameLabel,bound_priceLabel,bound_stockLabel,bound_addButton);
    }
    private static void bindProduct(JPanel owner,Session s,List<Product> variants,
            JLabel bound_nameLabel,JLabel bound_priceLabel,JLabel bound_stockLabel,JButton bound_addButton){
        Product p=variants.get(0);bound_nameLabel.setText(p.name);BigDecimal min=p.price,max=p.price;int count=0;
        for(Product v:variants){min=min.min(v.price);max=max.max(v.price);count+=v.stock;}
        bound_priceLabel.setText(min.compareTo(max)==0?peso(min):"From "+peso(min));bound_stockLabel.setText(count>0?"In stock":"Sold out");bound_addButton.setEnabled(count>0);
        Object previous=bound_addButton.getClientProperty("cartListener");
        if(previous instanceof java.awt.event.ActionListener)
            bound_addButton.removeActionListener((java.awt.event.ActionListener)previous);
        java.awt.event.ActionListener listener=e0->UI.safe(owner,()->{
            List<Product> choices=new ArrayList<Product>();for(Product v:variants)if(v.stock>0)choices.add(v);
            JComboBox<Product> variant=new JComboBox<Product>(choices.toArray(new Product[0]));
            JSpinner qty=new JSpinner(new SpinnerNumberModel(1,1,1000,1));
            JLabel amount=new JLabel(peso(((Product)variant.getSelectedItem()).price));
            variant.addActionListener(e->amount.setText(peso(((Product)variant.getSelectedItem()).price)));
            if(JOptionPane.showConfirmDialog(owner,UI.form("Size / color",variant,"Unit price",amount,"Quantity",qty),p.name,JOptionPane.OK_CANCEL_OPTION)!=JOptionPane.OK_OPTION)return;
            s.add((Product)variant.getSelectedItem(),(Integer)qty.getValue());UI.msg(owner,"Added to shopping cart.");
        });
        bound_addButton.putClientProperty("cartListener",listener);
        bound_addButton.addActionListener(listener);
    }
    static List<List<Product>> groups(List<Product> products,String query,String category,String size){
        Map<String,List<Product>> grouped=new LinkedHashMap<String,List<Product>>();
        for(Product p:products){if(!p.active||!(p.name+" "+p.category+" "+p.color).toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))continue;
            if(!category.equals("All categories")&&!p.category.equals(category))continue;if(!size.equals("All sizes")&&!p.size.equals(size))continue;
            grouped.computeIfAbsent(p.name,k->new ArrayList<Product>()).add(p);
        }return new ArrayList<List<Product>>(grouped.values());
    }
    // Capture the original Design icons once, before search or sorting changes the labels.
    private static final class CatalogArt {
        final Map<String,Icon> byName=new HashMap<>();
        CatalogArt(JPanel host,int count){
            for(int i=1;i<=count;i++){
                JLabel title=Bindings.find(host,"sandaluxe.nameLabel"+i,JLabel.class);
                JLabel photo=Bindings.find(host,"sandaluxe.photo"+i,JLabel.class);
                if(title==null || photo==null || photo.getIcon()==null)continue;
                Icon icon=photo.getIcon();
                String path=icon instanceof ImageIcon?((ImageIcon)icon).getDescription():null;
                // Standard slots use the store image so admin updates still work.
                if(path==null || !path.endsWith("/sandaluxe/images/product"+i+".jpg"))
                    byName.put(title.getText(),icon);
            }
        }
    }
    static void fill(JPanel host,Session s,List<List<Product>> groups,int start,int count){
        CatalogArt art=(CatalogArt)host.getClientProperty("catalogArt");
        if(art==null){
            art=new CatalogArt(host,count);
            host.putClientProperty("catalogArt",art);
        }
        for(int i=1;i<=count;i++){
            JPanel card=Bindings.find(host,"sandaluxe.productCard"+i,JPanel.class);
            if(card==null)continue;
            int index=start+i-1;
            card.setVisible(index<groups.size());
            if(!card.isVisible())continue;
            List<Product> variants=groups.get(index);
            Product p=variants.get(0);
            JLabel photo=Bindings.get(card,"sandaluxe.photo"+i,JLabel.class,JLabel::new);
            Icon custom=art.byName.get(p.name);
            if(custom!=null)photo.setIcon(custom);
            else UI.icon(photo,p.image);
            bindProduct(card,s,variants,
                Bindings.get(card,"sandaluxe.nameLabel"+i,JLabel.class,JLabel::new),
                Bindings.get(card,"sandaluxe.priceLabel"+i,JLabel.class,JLabel::new),
                Bindings.get(card,"sandaluxe.stockLabel"+i,JLabel.class,JLabel::new),
                Bindings.get(card,"sandaluxe.addButton"+i,JButton.class,JButton::new));
        }
        host.revalidate();host.repaint();FitWindow.refresh(host);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        photo = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        priceLabel = new javax.swing.JLabel();
        stockLabel = new javax.swing.JLabel();
        addButton = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(235, 250));
        setLayout(null);

        photo.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        photo.setForeground(new java.awt.Color(94, 47, 67));
        photo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_product1_223x150.jpg"))); // NOI18N
        photo.setName("sandaluxe.photo"); // NOI18N
        add(photo);
        photo.setBounds(6, 6, 223, 150);

        nameLabel.setText("Pearl Bow Slides");
        nameLabel.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        nameLabel.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel.setName("sandaluxe.nameLabel"); // NOI18N
        add(nameLabel);
        nameLabel.setBounds(10, 162, 215, 25);

        priceLabel.setText("₱799.00");
        priceLabel.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        priceLabel.setForeground(new java.awt.Color(94, 47, 67));
        priceLabel.setName("sandaluxe.priceLabel"); // NOI18N
        add(priceLabel);
        priceLabel.setBounds(10, 190, 140, 24);

        stockLabel.setText("In stock");
        stockLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        stockLabel.setForeground(new java.awt.Color(39, 113, 75));
        stockLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stockLabel.setName("sandaluxe.stockLabel"); // NOI18N
        add(stockLabel);
        stockLabel.setBounds(140, 190, 85, 24);

        addButton.setText("Add to Cart");
        addButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addButton.setBackground(new java.awt.Color(94, 47, 67));
        addButton.setForeground(new java.awt.Color(255, 255, 255));
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
        addButton.setName("sandaluxe.addButton"); // NOI18N
        add(addButton);
        addButton.setBounds(10, 217, 215, 28);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JLabel photo;
    private javax.swing.JLabel priceLabel;
    private javax.swing.JLabel stockLabel;
    // End of variables declaration//GEN-END:variables
}
