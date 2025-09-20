
package guitask4;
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

public class Guitask4 extends JFrame{

    public static void main(String[] args) {
        new Guitask4();
    }
    Guitask4(){
        setTitle("Simple GUi ");
    setSize(700,400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    
    JPanel mainPanel =new JPanel(new BorderLayout(10,10));
    JLabel headerLabel =new JLabel("EMPLOYEE FORM",JLabel.CENTER);
    headerLabel.setFont(new Font("Arial", Font.BOLD,22));
    mainPanel.add(headerLabel,BorderLayout.NORTH);
    JPanel centerPanel=new JPanel(new GridBagLayout());
    
    
    GridBagConstraints gbc=new GridBagConstraints();
    gbc.insets=new Insets(5,5,5,5);
    gbc.fill=GridBagConstraints.HORIZONTAL;
    gbc.fill=GridBagConstraints.NONE;
    
    JLabel lbl1=new JLabel("ID: ");
    lbl1.setFont(new Font("Arial", Font.BOLD,16));
    centerPanel.add(lbl1,gbc);
    gbc.gridx=1;
    JTextField idField=new JTextField(20);
    centerPanel.add(idField,gbc);
    
    gbc.gridx=0;
    gbc.gridy=1;
    JLabel lbl2=new JLabel("Name: ");
    lbl2.setFont(new Font("Arial", Font.BOLD,16));
    centerPanel.add(lbl2,gbc);
    gbc.gridx=1;
    JTextField nameField=new JTextField(20);
    centerPanel.add(nameField,gbc);
    
    gbc.gridx=0;
    gbc.gridy=2;
    JLabel lbl3=new JLabel("Hobbies: ");
    lbl3.setFont(new Font("Arial", Font.BOLD,16));
    centerPanel.add(lbl3,gbc);
    gbc.gridx=1;
    JPanel hobbiesPanel=new JPanel(new FlowLayout(FlowLayout.LEFT,0,0));
    JCheckBox hobby1=new JCheckBox("Readings");
    JCheckBox hobby2=new JCheckBox("Traveling");
    JCheckBox hobby3=new JCheckBox("Music");
    hobby1.setFont(new Font("Arial", Font.BOLD,16));
    hobby2.setFont(new Font("Arial", Font.BOLD,16));
    hobby3.setFont(new Font("Arial", Font.BOLD,16));
    hobbiesPanel.add(hobby1);
    hobbiesPanel.add(hobby2);
    hobbiesPanel.add(hobby3);
    centerPanel.add(hobbiesPanel,gbc);
    
    gbc.gridx=0;
    gbc.gridy=3;
    JLabel lbl4=new JLabel("Contact No#: ");
    lbl4.setFont(new Font("Arial", Font.BOLD,16));
    centerPanel.add(lbl4,gbc);
    gbc.gridx=1;
    JTextField contactField=new JTextField(20);
    centerPanel.add(contactField,gbc);
    
    gbc.gridx=0;
    gbc.gridy=4;
    JLabel lbl5=new JLabel("Designation: ");
    lbl5.setFont(new Font("Arial", Font.BOLD,16));
    centerPanel.add(lbl5,gbc);
    gbc.gridx=1;
    JPanel EngPanel=new JPanel(new FlowLayout(FlowLayout.LEFT,0,0));
    JCheckBox e1=new JCheckBox("Developer");
    JCheckBox e2=new JCheckBox("HR");
    JCheckBox e3=new JCheckBox("CEO");
    e1.setFont(new Font("Arial", Font.BOLD,16));
    e2.setFont(new Font("Arial", Font.BOLD,16));
    e3.setFont(new Font("Arial", Font.BOLD,16));
    
    EngPanel.add(e1);
    EngPanel.add(e2);
    EngPanel.add(e3);
    centerPanel.add(EngPanel,gbc);
    
    mainPanel.add(centerPanel,BorderLayout.CENTER);
    
    JPanel footerPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
    JButton submitButton=new JButton("Submit");
    footerPanel.add(submitButton);
    mainPanel.add(footerPanel,BorderLayout.SOUTH);
    
    submitButton.addActionListener(new ActionListener() {
       
        @Override
        public void actionPerformed(ActionEvent ae) {
            String name=idField.getText();
           String email=nameField.getText();
           String hobbies=(hobby1.isSelected() ? "Reading" : "") 
                   +(hobby2.isSelected() ? "Traveling" : "") +
                   (hobby3.isSelected() ? "Music" : "") ;
           String contact=contactField.getText();
           String designation=(e1.isSelected() ? "Developer" : "") 
                   +(e2.isSelected() ? "HR" : "") +
                   (e3.isSelected() ? "CEO" : "") ;
           
           
           JOptionPane.showMessageDialog(Guitask4.this, 
                   "Name: "+ name + "\nEmail: "+ email +
                            "\nHobbies: "+ hobbies + "\nContact:" + contact + "\nDesignation:" +designation , "Submitted Information",
                           JOptionPane.INFORMATION_MESSAGE);
        }
        });
     add(mainPanel);
    setVisible(true);
    
    }
}
