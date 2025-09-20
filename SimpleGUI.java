
package simplegui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder;

public class SimpleGUI extends JFrame {
    
    private JRadioButton rdoRed, rdoYellow, rdoGreen;
    private ButtonGroup radioGroup;
    private JLabel msg;
    
    public static void main(String[] args) {
        new SimpleGUI();
    }
    
    public SimpleGUI() {
        setTitle("Simple GUI");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.white);
        setLayout(new FlowLayout());     
        
        rdoRed = new JRadioButton("RED");
        rdoYellow = new JRadioButton("YELLOW");
        rdoGreen = new JRadioButton("GREEN");
        msg= new JLabel("");
        msg.setFont(new Font("Arial",Font.BOLD,24));
       
        radioGroup = new ButtonGroup();
        radioGroup.add(rdoRed);
        radioGroup.add(rdoYellow);
        radioGroup.add(rdoGreen);
           
        rdoRed.addActionListener(e -> {
            msg.setForeground(Color.RED);
            msg.setText("STOP!");
                });
        rdoYellow.addActionListener(e ->{
            msg.setForeground(Color.YELLOW);
            msg.setText("READY!");
                });
        rdoGreen.addActionListener(e ->{
            msg.setForeground(Color.GREEN);
            msg.setText("GO!");
                });
       
        add(rdoRed);
        add(rdoYellow);
        add(rdoGreen);
        add(msg);
       

        setVisible(true);
    }

}