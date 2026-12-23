package pulltheball;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class movePanel extends JPanel{
    
    static int x_Cord = 350;
    static int y_Cord = 350;
    static int dx = 4;
    static int dy = 4;
    static int x = 350;
    static int y = 350;
    Timer x_timer  = new Timer(16, null);
    Timer y_timer = new Timer(16, null);
    static int ticks = 0;
    static int[] xler={x_Cord,x}; 
    static int[] yler={y_Cord,y}; 

    public movePanel() {
        
        setFocusable(true);
        
        addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e) {
                x_Cord = e.getX();
                y_Cord = e.getY();
                repaint();
                x_timer.restart();
                y_timer.restart();
            }
          
        });
         
        y_timer.addActionListener(e->{
        
            
          if(y_Cord-y <0){
              y = y - dy;
              repaint();
          }  
            else  if(y_Cord-y > 0){
                 y = y + dy;
                  repaint();
              }
          if(Math.abs(y_Cord - y) < 4){
              y=y_Cord;
              y_timer.stop();
             
          }
       
            
        });
  
        x_timer.addActionListener(e->{       
          ticks++;
         
          if(x_Cord - x < 0){
              x = x - dx;
              repaint();
             } 
             else if(x_Cord - x > 0){
                  x = x + dx;
                  repaint();
      
              } 
          if(Math.abs(x_Cord - x) < 4){
              x=x_Cord;
              x_timer.stop();
              
          }
    
       });
        
        
    }
   
    
 @Override
 public void paintComponent(Graphics g){
     super.paintComponent(g);
     g.setColor(Color.red);
     g.fillOval(x_Cord-5, y_Cord-5, 10, 10);
     g.setColor(Color.blue);
     g.fillOval(x-20, y-20, 40, 40);
     g.setColor(Color.black);
     g.drawLine(x_Cord, y_Cord, x, y);
     
     
 }  
    
    
}



public class PullTheBall {

 
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Pull The Ball");
        movePanel panel = new movePanel();
         
        frame.add(panel);
        frame.setSize(700,700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
}