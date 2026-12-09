package trafficlightcontroller;

import javax.swing.*;
import java.awt.*;

class traficPanel extends JPanel{
    private String status = "";
    public static int seconds = 20;
    public static int seconds2 = 10;
    public static int seconds3 = 3;
    public static int seconds4 = 7;
    private final Rectangle rect = new Rectangle(75, 20, 80, 130);
    public Timer timer = new Timer(1000,null);
    public traficPanel() {
        
       
             
             timer.addActionListener(e->{                
                 seconds--;
                 if(seconds >= 10 && seconds <= 20){
                 status = "RED " + seconds2 + " s";
                 repaint();
                 seconds2--;
                 }else if(seconds <10 && seconds >= 7){
                     status = "YELLOW " + seconds3 + " s";
                     seconds3--;
                     repaint();
                 }else if(seconds < 7 && seconds >= -1){
                     status = "GREEN " + seconds4 + " s";
                     seconds4--;
                     repaint();
                 }
                 if(seconds  ==-1){
                     status = "RED " + 10 + " s";
                     seconds = 20;
                     seconds2 = 10;
                     seconds3 = 3;
                     seconds4 = 7;
                     repaint();
                     timer.restart();
                     
                 }
             });
             timer.setInitialDelay(0);
             timer.start();
       }

    
   @Override
   public void paintComponent(Graphics g){
    super.paintComponent(g);
    g.setColor(Color.BLACK);
    g.fillRect(rect.x, rect.y, rect.width, rect.height);
    g.setColor(new Color(80,30,30));
    g.fillOval(100, 30, 30, 30);
    g.setColor(new Color(80,65,30));
    g.fillOval(100, 70, 30, 30);
    g.setColor(new Color(30,65,30));
    g.fillOval(100, 110, 30, 30);
    
    if(seconds >= 10 && seconds <= 20){
        g.setColor(Color.RED);
        g.fillOval(100, 30, 30, 30);
    }
    else if(seconds < 10 && seconds >= 7){
        g.setColor(Color.YELLOW);
        g.fillOval(100, 70, 30, 30);
    }
    else if(seconds < 7 && seconds >=-1){
        g.setColor(Color.GREEN);
        g.fillOval(100, 110, 30, 30);
    }
    
    g.setColor(Color.BLACK);           
    g.drawString(status, 90, 170);

 }
public void restart(){
    
    seconds  = 20;
    seconds2  = 10;
    seconds3 = 3;
    seconds4 = 7;
    timer.restart();
    
}
    

}
public class TrafficLightController {

    public static void main(String[] args) {
        
        
        JFrame frame = new JFrame("Traffic Light");
        
        
        traficPanel panel = new traficPanel();
        panel.setLayout(null);
        
        JButton restart = new JButton("Restart");
        restart.setBounds(75, 275, 80, 30);
        
        
        restart.addActionListener(e->{
            panel.restart();
            
            
        });
        panel.add(restart);
        frame.add(panel);
        frame.setSize(235,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
    }

}