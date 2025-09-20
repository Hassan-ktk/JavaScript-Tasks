
package guifactorial;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GuiFactorial extends JFrame{

    public static void main(String[] args) {
        new GuiFactorial();
    }
    GuiFactorial()
    {
    setTitle("Simple GUi ");
    setSize(400,500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new GridLayout(10,10));
    
    JTextField text1=new JTextField(20);
    text1.setFont(new Font("Arial", Font.BOLD,20));
    JButton btn=new JButton("Calculate");
    btn.setFont(new Font("Arial", Font.BOLD,20));
    JTextField text2=new JTextField(20);
    text2.setFont(new Font("Arial", Font.BOLD,20));
    text2.setEditable(false);
    
    add(text1);
    add(btn);
    add(text2);
    
    btn.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent ae) {
            int num1=Integer.parseInt(text1.getText());
            int fact=1;
            while(num1!=1)
            {
                fact=fact*num1;
                num1--;
            }
            text2.setText(""+fact);
        }
        
    });
            
    setVisible(true);
    }
}
