package guitask2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;





public class Guitask2 extends JFrame{

    public static void main(String[] args) {
        new Guitask2();
    }
    
    Guitask2(){
    setTitle("Simple GUi ");
    setSize(400,500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new GridLayout(10,10));
    
    
    JLabel headerLabel =new JLabel("Sublime Sandwich",JLabel.CENTER);
    headerLabel.setFont(new Font("Arial", Font.BOLD,22));
    
    JLabel ingLabel=new JLabel("Main Ingredients: ");
    ingLabel.setFont(new Font("Arial", Font.BOLD,18));
    JComboBox<String> ingCombo=new JComboBox<>(new String[]{
        "Beef","Chicken","Tuna"
    });
    ingCombo.setFont(new Font("Arial", Font.BOLD,14));
    
    JLabel BreadLabel=new JLabel("Breads: ");
    BreadLabel.setFont(new Font("Arial", Font.BOLD,18));
    JComboBox<String> breadCombo=new JComboBox<>(new String[]{
       "White","Whole White","Rye"
    });
    breadCombo.setFont(new Font("Arial", Font.BOLD,14));
    
    JTextField text1=new JTextField();
    text1.setFont(new Font("Arial", Font.BOLD,14));
    text1.setEditable(false);
    
    add(headerLabel);
    add(ingLabel);
    add(ingCombo);
    add(BreadLabel);
    add(breadCombo);
    add(text1);
    
    ingCombo.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent ae) {
            String selectIng = (String)ingCombo.getSelectedItem();
            double price=0.0;
            
            if(selectIng.contains("Chicken"))
            {
                price=6.99;
            }
            else if(selectIng.contains("Beef"))
            {
                price=7.99;
                
            }
            else if(selectIng.contains("Tuna"))
            {
                price=8.99;
            }
            text1.setText("Total Price: $ " + price);
        }
        
    });
            
    setVisible(true);
    }
    
}
