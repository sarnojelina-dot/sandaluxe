package org.netbeans.lib.awtextra;
import java.awt.*;
import java.io.Serializable;
import java.util.*;
public class AbsoluteLayout implements LayoutManager2, Serializable {
 private final Map<Component,AbsoluteConstraints> constraints=new HashMap<Component,AbsoluteConstraints>();
 public void addLayoutComponent(Component c,Object o){if(!(o instanceof AbsoluteConstraints))throw new IllegalArgumentException("AbsoluteConstraints required");constraints.put(c,(AbsoluteConstraints)o);}
 public void addLayoutComponent(String s,Component c){throw new IllegalArgumentException("AbsoluteConstraints required");}
 public void removeLayoutComponent(Component c){constraints.remove(c);}
 private Dimension size(Container p,boolean min){int w=0,h=0;for(Component c:p.getComponents()){AbsoluteConstraints a=constraints.get(c);if(a==null)continue;Dimension d=min?c.getMinimumSize():c.getPreferredSize();w=Math.max(w,a.x+(a.width==-1?d.width:a.width));h=Math.max(h,a.y+(a.height==-1?d.height:a.height));}return new Dimension(w,h);}
 public Dimension preferredLayoutSize(Container p){return size(p,false);} public Dimension minimumLayoutSize(Container p){return size(p,true);}
 public Dimension maximumLayoutSize(Container p){return new Dimension(Integer.MAX_VALUE,Integer.MAX_VALUE);}
 public float getLayoutAlignmentX(Container p){return 0;} public float getLayoutAlignmentY(Container p){return 0;} public void invalidateLayout(Container p){}
 public void layoutContainer(Container p){for(Component c:p.getComponents()){AbsoluteConstraints a=constraints.get(c);if(a==null)continue;Dimension d=c.getPreferredSize();c.setBounds(a.x,a.y,a.width==-1?d.width:a.width,a.height==-1?d.height:a.height);}}
}
