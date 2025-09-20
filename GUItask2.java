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

public class GUItask2 extends JFrame {
   
    GUItask2(){
    setTitle("Simple GUi ");
    setSize(400,500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    
    JPanel mainPanel =new JPanel(new BorderLayout(10,10));
    JLabel headerLabel =new JLabel("User Information Form",JLabel.CENTER);
    headerLabel.setFont(new Font("Arial", Font.BOLD,18));
    mainPanel.add(headerLabel,BorderLayout.NORTH);
    JPanel centerPanel=new JPanel(new GridBagLayout());
    
    GridBagConstraints gbc=new GridBagConstraints();
    gbc.insets=new Insets(5,5,5,5);
    gbc.fill=GridBagConstraints.HORIZONTAL;
    
    gbc.gridx=0;
    gbc.gridy=0;
    centerPanel.add(new JLabel("Name : "),gbc);
    gbc.gridx=1;
    JTextField nameField=new JTextField(20);
    centerPanel.add(nameField,gbc);
    
    gbc.gridx=0;
    gbc.gridy=1;
    centerPanel.add(new JLabel("Email : "),gbc);
    gbc.gridx=1;
    JTextField emailField=new JTextField(20);
    centerPanel.add(emailField,gbc);
    gbc.gridx=0;
    gbc.gridy=2;
    centerPanel.add(new JLabel("Country: "),gbc);
    gbc.gridx=1;
    JComboBox<String> countryCombo=new JComboBox<>(new String[] {"Select country", "USA", "PAKISTAN","INDIA","Australia"});
    centerPanel.add(countryCombo,gbc);
    
    gbc.gridx=0;
    gbc.gridy=3;
    centerPanel.add(new JLabel("Hobbies: "),gbc);
    gbc.gridx=1;
    JPanel hobbiesPanel=new JPanel(new FlowLayout(FlowLayout.LEFT,0,0));
    JCheckBox hobby1=new JCheckBox("Readings");
    JCheckBox hobby2=new JCheckBox("Traveling");
    JCheckBox hobby3=new JCheckBox("Music");
    
    hobbiesPanel.add(hobby1);
    hobbiesPanel.add(hobby2);
    hobbiesPanel.add(hobby3);
    
    centerPanel.add(hobbiesPanel,gbc);
    
    gbc.gridx=0;
    gbc.gridy=4;
    centerPanel.add(new JLabel("Gender: "),gbc);
    
    gbc.gridx=1;
    JPanel genderPanel=new JPanel(new FlowLayout(FlowLayout.LEFT,5,0));
    JRadioButton maleRadio=new JRadioButton("Male");
    JRadioButton FemaleRadio=new JRadioButton("Female");
    
    ButtonGroup GenderGroup=new ButtonGroup();
    GenderGroup.add(maleRadio);
    GenderGroup.add(FemaleRadio);
    
    genderPanel.add(maleRadio);
    genderPanel.add(FemaleRadio);
    
    centerPanel.add(genderPanel,gbc);
    
    gbc.gridx=0;
    gbc.gridy=5;
    centerPanel.add(new JLabel("Comments: "),gbc);
    gbc.gridx=1;
    
    JTextArea commentsArea=new JTextArea(5,20);
    commentsArea.setLineWrap(true);
    commentsArea.setWrapStyleWord(true);
    JScrollPane scrollPane=new JScrollPane(commentsArea);
    centerPanel.add(scrollPane,gbc);
    
    mainPanel.add(centerPanel,BorderLayout.CENTER);
    
    JPanel footerPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
    JButton submitButton=new JButton("Submit");
    footerPanel.add(submitButton);
    mainPanel.add(footerPanel,BorderLayout.SOUTH);
    
    submitButton.addActionListener(new ActionListener() {
       
        @Override
        public void actionPerformed(ActionEvent ae) {
            String name=nameField.getText();
           String email=emailField.getText();
           String country=(String) countryCombo.getSelectedItem();
           String gender=maleRadio.isSelected() ? "Male" :(FemaleRadio.isSelected()? "Female" : "Other");
           String hobbies=(hobby1.isSelected() ? "Reading" : "") 
                   +(hobby2.isSelected() ? "Traveling" : "") +
                   (hobby3.isSelected() ? "Music" : "") ;
           String comments=commentsArea.getText();
           
           JOptionPane.showMessageDialog(GUItask2.this, 
                   "Name: "+ name + "\nEmail: "+ email + "\nCountry: " + country + "\nGender: "
                           + gender + "\nHobbies: "+ hobbies + "\nComments: " + comments,"Submitted Information",
                           JOptionPane.INFORMATION_MESSAGE);
        }
    });
    add(mainPanel);
    setVisible(true);
    
    
    }
    
    
}
