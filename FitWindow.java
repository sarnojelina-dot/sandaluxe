package sandaluxe;

import java.awt.*;
import java.awt.event.*;
import java.util.IdentityHashMap;
import javax.swing.*;

/** Resize the original designer coordinates proportionally, with no outer scroll pane. */
final class FitWindow extends ComponentAdapter {
    private final JPanel canvas;
    private final Dimension design;
    private final java.util.WeakHashMap<Component,Original> originals=new java.util.WeakHashMap<>();
    private double scale=1;
    private static class Original {
        final Rectangle bounds;
        final Font font;
        Icon icon, scaled;
        Original(Component c){bounds=c.getBounds();font=c.getFont();}
    }
    private FitWindow(JPanel panel) {
        canvas=panel;design=panel.getPreferredSize();
        remember(panel);
        panel.addComponentListener(this);
        panel.putClientProperty("fit",this);
    }
    private void remember(Container parent) {
        for(Component child:parent.getComponents()){
            originals.put(child,new Original(child));
            if(child instanceof JPanel)remember((JPanel)child);
        }
    }
    static void refresh(JPanel host) {
        for(Container c=host;c!=null;c=c.getParent()){
            if(c instanceof JPanel){
                Object fit=((JPanel)c).getClientProperty("fit");
                if(fit instanceof FitWindow){((FitWindow)fit).apply();break;}
            }
        }
    }
    static void open(JFrame frame) {
        JPanel panel=Bindings.find(frame.getContentPane(),"sandaluxe.workspacePanel",JPanel.class);
        FitWindow fit=panel==null?null:new FitWindow(panel);
        Rectangle area=GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        Dimension preferred=frame.getSize();
        frame.setMinimumSize(new Dimension(Math.min(820,area.width),Math.min(520,area.height)));
        frame.setSize(Math.min(area.width,preferred.width),Math.min(area.height,preferred.height));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        if(fit!=null)fit.apply();
    }
    public void componentResized(ComponentEvent e){apply();}
    void apply(){
        if(canvas.getWidth()<1||canvas.getHeight()<1)return;
        double x=canvas.getWidth()/(double)design.width,y=canvas.getHeight()/(double)design.height;
        scale=Math.min(x,y);
        resize(canvas,x,y);
        canvas.revalidate();canvas.repaint();
    }
    private void resize(Container parent,double x,double y) {
        for(Component child:parent.getComponents()){
            Original o=originals.computeIfAbsent(child,Original::new);
            Rectangle r=o.bounds;
            if(parent.getLayout()==null){
                child.setBounds((int)Math.round(r.x*x),(int)Math.round(r.y*y),
                    (int)Math.round(r.width*x),(int)Math.round(r.height*y));
            }
            if(o.font!=null && !(child instanceof JPanel))
                child.setFont(o.font.deriveFont((float)Math.max(9,o.font.getSize2D()*Math.min(1.35,scale))));
            if(child instanceof JLabel){
                JLabel label=(JLabel)child;
                Icon current=label.getIcon();
                if(current!=o.scaled)o.icon=current;
                if(o.icon instanceof ImageIcon && child.getWidth()>0 && child.getHeight()>0){
                    ImageIcon base=(ImageIcon)o.icon;
                    double factor=Math.min(child.getWidth()/(double)base.getIconWidth(),child.getHeight()/(double)base.getIconHeight());
                    int w=Math.max(1,(int)(base.getIconWidth()*factor)),h=Math.max(1,(int)(base.getIconHeight()*factor));
                    o.scaled=new ImageIcon(base.getImage().getScaledInstance(w,h,Image.SCALE_SMOOTH));
                    label.setIcon(o.scaled);
                }
            }
            if(child instanceof JPanel){
                JPanel panel=(JPanel)child;
                panel.doLayout();
                if(panel instanceof ProductCardForm){
                    resize(panel,panel.getWidth()/235.0,panel.getHeight()/250.0);
                }else resize(panel,x,y);
            }
        }
    }
}
