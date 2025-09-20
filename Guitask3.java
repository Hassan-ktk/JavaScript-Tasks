
package guitask3;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Guitask3 extends JFrame{
    public static void main(String[] args) {
            new Guitask3();
       
    }
    Guitask3(){
    setTitle("Simple GUi ");
    setSize(400,500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new GridLayout(10,10));
    
    JLabel label1=new JLabel("Qualification : ");
    label1.setFont(new Font("Arial", Font.BOLD,18));
    JRadioButton btn1=new JRadioButton("BS");
    JRadioButton btn2=new JRadioButton("MS");
    JRadioButton btn3=new JRadioButton("PHD");
    btn1.setFont(new Font("Arial", Font.BOLD,14));
    btn2.setFont(new Font("Arial", Font.BOLD,14));
    btn3.setFont(new Font("Arial", Font.BOLD,14));
    
    ButtonGroup btnGroup=new ButtonGroup();
    btnGroup.add(btn1);
    btnGroup.add(btn2);
    btnGroup.add(btn3);
    
    JButton submit=new JButton("Submit.");
    JLabel lbl=new JLabel();
    
    
    add(label1);
    add(btn1);
    add(btn2);
    add(btn3);
    add(submit);
    add(lbl);
    
    setVisible(true);
    
    submit.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent ae) {
            if(btn1.isSelected())
            {
               JOptionPane.showMessageDialog(null,"BS");
            }
            else if(btn2.isSelected()){
                JOptionPane.showMessageDialog(null,"MS");
            }
            else if(btn3.isSelected()){
                JOptionPane.showMessageDialog(null,"PHD");    
            }
        }
        
    });
    
     
    }
}
