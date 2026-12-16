package stopwatch;
import javax.swing.*;
import java.awt.*;


class timerPanel extends JPanel{

   static int seconds  = 0;
   static int tenSeconds = 0;
   static int recorded = 0;  
   static int minutes = 0;
   static int tens = 0;
   static int counter = 0;
   static boolean isWorking = false;
   String et = "Elapsed Time";
   String c = "Controls";
   String rt = "Recorded Times";
   String value = "00 : 00";
   String text = "";
   Timer timer = new Timer(1000, null);
   
    public timerPanel() {
        
     
     
     timer.addActionListener(e->{  
        seconds++;
        if(seconds>9){
            seconds = 0;
            tenSeconds = tenSeconds + 1;
            
            value = "" + tens + minutes + " : " + tenSeconds + seconds;
            repaint();
        }
            if(tenSeconds>5){
                tenSeconds=0;
                minutes = minutes + 1;
                
              value =  "" + tens + minutes + " : " + tenSeconds + seconds;
              repaint();
            }
            
            if(minutes > 9){
                    minutes = 0;
                    tens = tens + 1;
                   
                    value = "" + tens + minutes + " : " + tenSeconds + seconds;
                     repaint();
            }
            repaint();
            value = "" + tens + minutes + " : " + tenSeconds + seconds;
         
     });
      
        
        
     
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.black.darker());
        g.drawString(value, 65, 70);
        g.drawString(et, 65, 40);
        g.drawString(c, 65, 100);
        g.drawString(rt,400, 270);
    }       

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
  
    public void start(){ 
        if (isWorking == false){
        timer.start();
        isWorking=true;
       }
    }
    public void stop(){
        if(isWorking == true){
            timer.stop();
            isWorking = false;
        }
    }
    public void restart(){
        text="";
        counter = 0;
        seconds  = 0;
        tenSeconds = 0;
        recorded = 0;  
        minutes = 0;
        tens = 0;
        timer.start();
        repaint();
        isWorking = true;
        
    }
    public String recordInsert(){
       counter++;
       
       text =  text + "\n"+counter + ".    " +getValue();
       return text;
    }    
}
    public class Stopwatch {

    
    public static void main(String[] args) {
        
      JFrame frame = new JFrame("LAB");  
      
      timerPanel panel = new timerPanel();
      
      
        
      JButton start = new JButton("Start");
      start.addActionListener(e->{
          panel.start();
      });

      JButton stop = new JButton("Stop");
      stop.addActionListener(e->{
          panel.stop();
      });
        
      JTextArea area = new JTextArea(15,15);
      JButton record = new JButton("Record"); 
      record.addActionListener(e->{
          area.setText(panel.recordInsert());
      });
       JButton restart = new JButton("Restart"); 
      restart.addActionListener(e->{
          panel.restart();
          area.setText("");
      });
      
      area.setEditable(false);
      panel.add(start);
      panel.add(stop);
      panel.add(restart);
      panel.add(record);
      panel.add(area);
      frame.add(panel);
      
      frame.setSize(600,600);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setVisible(true);
      
    }
    
}