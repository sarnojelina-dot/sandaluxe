package sandaluxe;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.net.URL;
import java.util.*;
import java.math.BigDecimal;
import java.io.*;
import java.nio.file.*;
import static sandaluxe.Models.*;
final class UI{
    static final Color BG=new Color(255, 244, 247), DARK=new Color(94, 47, 67), TAN=new Color(244, 199, 213), MUTED=new Color(100,99,97), WHITE=Color.WHITE, INK=new Color(94, 47, 67);
    interface Action{void run()throws Exception;}
    static void action(AbstractButton b,Component owner,Action a){b.addActionListener(e->safe(owner,a));}
    static void safe(Component owner,Action a){try{a.run();}catch(Exception e){JOptionPane.showMessageDialog(owner,e.getMessage()==null?e.toString():e.getMessage(),"SANDALUXE",JOptionPane.ERROR_MESSAGE);}}
    static void msg(Component owner,String m){JOptionPane.showMessageDialog(owner,m,"SANDALUXE",JOptionPane.INFORMATION_MESSAGE);}
    static boolean confirm(Component o,String m){return JOptionPane.showConfirmDialog(o,m,"SANDALUXE",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION;}
    static ImageIcon image(String filename,int width,int height){
        if(filename==null||filename.isEmpty())return null;
        URL url=UI.class.getResource("/sandaluxe/images/"+filename);
        ImageIcon original=url!=null?new ImageIcon(url):new ImageIcon(new File("product-images",filename).getPath());
        if(original.getIconWidth()<1)return null;
        Image im=original.getImage();double factor=Math.min((double)width/original.getIconWidth(),(double)height/original.getIconHeight());
        return new ImageIcon(im.getScaledInstance(Math.max(1,(int)(original.getIconWidth()*factor)),Math.max(1,(int)(original.getIconHeight()*factor)),Image.SCALE_SMOOTH));
    }
    static void icon(JLabel label,String img){label.setIcon(image(img,label.getWidth(),label.getHeight()));}
    static void styleTable(JTable table){
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,12));table.getTableHeader().setBackground(new Color(235,230,225));
        table.getTableHeader().setPreferredSize(new Dimension(0,34));
        if(table.getParent() instanceof JViewport && table.getParent().getParent() instanceof JScrollPane)((JScrollPane)table.getParent().getParent()).setColumnHeaderView(table.getTableHeader());
        DefaultTableCellRenderer renderer=new DefaultTableCellRenderer(){public Component getTableCellRendererComponent(JTable t,Object v,boolean selected,boolean focus,int row,int col){super.getTableCellRendererComponent(t,v,selected,focus,row,col);setBorder(new EmptyBorder(0,8,0,6));if(!selected)setBackground(row%2==0?Color.WHITE:new Color(250,248,246));setToolTipText(v==null?null:v.toString());return this;}};table.setDefaultRenderer(Object.class,renderer);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }
    static void table(JTable t,String[] columns,java.util.List<Object[]> rows){t.setModel(new DefaultTableModel(rows.toArray(new Object[0][]),columns){public boolean isCellEditable(int r,int c){return false;}});
        int total=0;int[] weights=new int[columns.length];
        for(int i=0;i<columns.length;i++){String name=columns[i].toLowerCase(Locale.ROOT);int weight=100;
            if(name.equals("product")||name.equals("products")||name.equals("item"))weight=220;
            if(name.equals("email")||name.equals("address"))weight=190;
            if(name.equals("date")||name.equals("customer")||name.equals("name"))weight=145;
            if(name.equals("id")||name.equals("sku")||name.equals("size")||name.equals("qty")||name.equals("stock"))weight=55;
            if(name.equals("category")||name.equals("color")||name.equals("status"))weight=85;
            weights[i]=weight;total+=weight;}
        int width=Math.max(800,total);
        for(int i=0;i<columns.length;i++){t.getColumnModel().getColumn(i).setPreferredWidth(Math.max(45,width*weights[i]/Math.max(1,total)));}
    }
    static int row(JTable t){if(t.getSelectedRow()<0)throw new IllegalArgumentException("Select a row first.");return t.convertRowIndexToModel(t.getSelectedRow());}
    static void combo(JComboBox<String> c,String[] items){c.setModel(new DefaultComboBoxModel<String>(items));}
    static JPanel form(Object... pairs){JPanel p=new JPanel(new GridLayout(0,2,10,9));p.setBorder(new EmptyBorder(12,12,12,12));for(int i=0;i<pairs.length;i+=2){p.add(new JLabel(pairs[i].toString()));p.add((Component)pairs[i+1]);}return p;}
    static String receipt(Order o){StringBuilder b=new StringBuilder("SANDALUXE SANDALS SHOP\nLuxury in Every Step!\n\n"+o.number()+"   "+o.created+"\nCustomer: "+o.customer+"\nStatus: "+o.status+" | "+o.payment+"\nPayment: "+o.method+"\nShip to: "+o.address+" | "+o.phone+"\n\n");
        for(Line l:o.lines)b.append(l.name+" ("+l.size+" / "+l.color+") x "+l.qty+"  "+peso(l.total())+"\n");
        return b.append("\nSubtotal: "+peso(sum(o.lines))+"\nShipping: "+peso(o.shipping)+"\nTOTAL: "+peso(o.total)+"\n\nStudent-project receipt; no real payment processed.").toString();
    }
    static void receipt(Component parent,Order o){
        JTextArea area=new JTextArea(receipt(o),20,43);area.setEditable(false);area.setFont(new Font("Monospaced",Font.PLAIN,13));
        Object[] options={"Close","Save receipt","Print"};
        int result=JOptionPane.showOptionDialog(parent,new JScrollPane(area),"Order "+o.number(),JOptionPane.DEFAULT_OPTION,JOptionPane.PLAIN_MESSAGE,null,options,options[0]);
        if(result==1)safe(parent,()->saveText(parent,o.number()+".txt",area.getText()));else if(result==2)safe(parent,()->area.print());
    }
    static void saveText(Component parent,String filename,String content)throws Exception{JFileChooser chooser=new JFileChooser();chooser.setSelectedFile(new File(filename));if(chooser.showSaveDialog(parent)==JFileChooser.APPROVE_OPTION){File f=chooser.getSelectedFile();if(f.exists()&&!confirm(parent,"Overwrite "+f.getName()+"?"))return;Files.write(f.toPath(),content.getBytes("UTF-8"));msg(parent,"Saved "+f.getName());}}
    static String csv(String s){return "\""+s.replace("\"","\"\"")+"\"";}
    static java.util.List<Product> active(java.util.List<Product> products){java.util.List<Product> a=new ArrayList<Product>();for(Product p:products)if(p.active)a.add(p);return a;}
    static BigDecimal revenue(java.util.List<Order> orders){BigDecimal total=BigDecimal.ZERO;for(Order o:orders)if(o.status.equals("Completed"))total=total.add(sum(o.lines));return total;}
    static String items(Order o){StringBuilder b=new StringBuilder();for(Line l:o.lines){if(b.length()>0)b.append(", ");b.append(l.name).append(" x").append(l.qty);}return b.toString();}
    static void install(){try{UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());}catch(Exception ignored){}
        UIManager.put("Button.font",new Font("SansSerif",Font.BOLD,13));UIManager.put("Label.font",new Font("SansSerif",Font.PLAIN,13));UIManager.put("TextField.font",new Font("SansSerif",Font.PLAIN,14));UIManager.put("Table.font",new Font("SansSerif",Font.PLAIN,13));UIManager.put("ComboBox.font",new Font("SansSerif",Font.PLAIN,13));UIManager.put("Button.select",TAN);
    }
    static class NavIcon implements Icon {
        private final int kind;private final Color color;
        NavIcon(int kind,Color color){this.kind=kind;this.color=color;}
        public int getIconWidth(){return 23;}public int getIconHeight(){return 23;}
        public void paintIcon(Component c,Graphics graphics,int x,int y){
            Graphics2D g=(Graphics2D)graphics.create();g.translate(x,y);g.setColor(color);g.setStroke(new BasicStroke(1.7f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            switch(kind){
            case 0:g.drawPolyline(new int[]{2,11,20},new int[]{10,2,10},3);g.drawRect(5,10,12,11);g.drawRect(10,15,3,6);break;
            case 1:g.drawPolygon(new int[]{3,7,10,13,16,20,17,15,15,8,8,6},new int[]{6,3,5,5,3,6,12,10,21,21,10,12},12);break;
            case 2:g.drawRect(3,5,17,15);g.drawLine(3,10,20,10);g.drawLine(9,5,9,10);g.drawLine(13,5,13,10);break;
            case 3:g.drawRoundRect(2,5,19,15,3,3);g.drawLine(2,10,21,10);g.drawLine(5,16,9,16);break;
            case 4:g.drawOval(7,2,9,9);g.drawArc(3,12,17,14,0,180);break;
            case 5:g.drawRect(4,3,15,18);g.drawLine(7,16,7,12);g.drawLine(11,16,11,8);g.drawLine(15,16,15,10);break;
            case 6:g.drawOval(4,4,15,15);g.drawOval(8,8,7,7);g.drawLine(11,1,11,4);g.drawLine(11,19,11,22);g.drawLine(1,11,4,11);g.drawLine(19,11,22,11);break;
            case 7:g.drawPolyline(new int[]{11,3,3,11},new int[]{3,3,20,20},4);g.drawLine(8,11,21,11);g.drawPolyline(new int[]{16,21,16},new int[]{6,11,16},3);break;
            }g.dispose();
        }
    }
    // Real chart data, drawn on a Swing panel. The host panel remains editable in Design.
    static class Chart extends JPanel{
        final java.util.List<Order> orders;
        Chart(java.util.List<Order> orders){this.orders=orders;setBackground(WHITE);}
        protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D p=(Graphics2D)g.create();p.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int left=62,top=22,w=getWidth()-left-20,h=getHeight()-top-35;if(w<10||h<10){p.dispose();return;}
            BigDecimal[] values=new BigDecimal[7];String[] labels=new String[7];java.time.LocalDate today=java.time.LocalDate.now();
            double max=0;for(int i=0;i<7;i++){String date=today.minusDays(6-i).toString();labels[i]=today.minusDays(6-i).getDayOfWeek().toString().substring(0,3);values[i]=BigDecimal.ZERO;
                for(Order o:orders)if(o.status.equals("Completed")&&o.created.startsWith(date))values[i]=values[i].add(sum(o.lines));max=Math.max(max,values[i].doubleValue());}
            max=Math.max(100,max);p.setFont(new Font("SansSerif",Font.PLAIN,11));for(int i=0;i<=4;i++){int y=top+h-i*h/4;p.setColor(new Color(232,228,224));p.drawLine(left,y,left+w,y);p.setColor(MUTED);p.drawString(String.format("₱%.0f",max*i/4),4,y+4);}
            int[] xs=new int[7],ys=new int[7];for(int i=0;i<7;i++){xs[i]=left+14+i*(w-28)/6;ys[i]=top+h-(int)(h*values[i].doubleValue()/max);p.setColor(MUTED);p.drawString(labels[i],xs[i]-10,top+h+20);}
            p.setColor(TAN);Polygon poly=new Polygon(xs,ys,7);poly.addPoint(xs[6],top+h);poly.addPoint(xs[0],top+h);p.fillPolygon(poly);
            p.setColor(DARK);p.setStroke(new BasicStroke(2.2f));p.drawPolyline(xs,ys,7);for(int i=0;i<7;i++)p.fillOval(xs[i]-3,ys[i]-3,6,6);p.dispose();
        }
    }
}
