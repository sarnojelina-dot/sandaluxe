package org.netbeans.lib.awtextra;
import java.awt.*;
import java.io.Serializable;
public class AbsoluteConstraints implements Serializable {
 public int x,y,width,height;
 public AbsoluteConstraints(int x,int y){this(x,y,-1,-1);}
 public AbsoluteConstraints(Point p){this(p.x,p.y);}
 public AbsoluteConstraints(Point p,Dimension d){this(p.x,p.y,d.width,d.height);}
 public AbsoluteConstraints(int x,int y,int width,int height){this.x=x;this.y=y;this.width=width;this.height=height;}
 public int getX(){return x;} public int getY(){return y;} public int getWidth(){return width;} public int getHeight(){return height;}
}
