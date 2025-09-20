package awtdb;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import java.sql.*;
public class Awtdb extends JFrame implements ActionListener
{
JLabel label1, label2, label3;
JTextField text1, text2;
JComboBox box1;
JButton but1;
Connection dbcon1=null;
PreparedStatement stat1=null;

public Awtdb( )
{
InitDb();
createForm();
}
void createForm()
{
label1 = new JLabel("Enter Student Name: " );

label2 = new JLabel("Mobile ");
label3 = new JLabel("Course");

text1= new JTextField(21);
text2= new JTextField(10);

box1 = new JComboBox();
box1.addItem("VB.net");
box1.addItem("Servlets");
box1.addItem("Java");
box1.addItem("EJB");

but1=new JButton("Save");
but1.addActionListener(this);

JPanel panel1=(JPanel)getContentPane();
panel1.setLayout(new FlowLayout());
panel1.add(label1);
panel1.add(text1);
panel1.add(label2);
panel1.add(text2);
panel1.add(label3);
panel1.add(box1);
panel1.add(but1);

setSize(380,110);
setLocation(150,150);
setVisible(true);
}

void InitDb()
{
try
{
Class.forName("com.mysql.jdbc.Driver");

dbcon1=DriverManager.getConnection("jdbc:mysql://localhost:3306/dbstd","root","");
stat1=dbcon1.prepareStatement("insert into records(stname,mobile,course)values(?,?,?)");

}
catch(ClassNotFoundException cle)
{
System.out.println("odbc driver error occured");
}
catch(SQLException sqe)
{
System.out.println("SQL Exception caught");
}
}
@Override

public void actionPerformed(ActionEvent e) {
String stname=text1.getText();
String mobile=text2.getText();
String course=(String)box1.getSelectedItem();
try{
stat1.setString(1, stname);
stat1.setString(2, mobile);
stat1.setString(3, course);

int k=stat1.executeUpdate();

text1.setText("");
text2.setText("");
box1.setSelectedIndex(-1);
text1.requestFocus();
if(k==1)
{

JOptionPane.showMessageDialog(this,"Insertion Successfully");

}
else
JOptionPane.showMessageDialog(this,"Insertion Failed");

}catch(SQLException sqe)
{
JOptionPane.showMessageDialog(this,sqe.toString());

}

}
public static void main(String[] args)
{
Awtdb app1=new Awtdb( );
}
}