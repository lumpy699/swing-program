import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class jtable extends JFrame implements ActionListener
{
    JLabel lbtitle,lbmessage;
    JButton butresult;
  
 jtable()
 {
    setSize(1000,800);
    setLayout(null);
    setTitle("Understanding swing tables");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(Color.pink);


    Font f1=new Font("Arial Black",Font.PLAIN,32);
    Font f2=new Font("Times New roman",Font.BOLD,20);

    lbtitle=new JLabel("Demo of JTable swing control");
    lbmessage=new JLabel("Click on SHOW TABLE button to show the table of students data");

butresult=new JButton("Show Table");

butresult.addActionListener(this);



lbtitle.setFont(f1);
lbmessage.setFont(f2);
butresult.setFont(f2);


add(lbtitle);
add(lbmessage);
add(butresult);



lbtitle.setBounds(200,75,600,35);
lbmessage.setBounds(250,150,700,25);

butresult.setBounds(500,200,200,30);






setVisible(true);
 }
 public void actionPerformed(ActionEvent ae)
 {
    //code for creating the table 
    String heading[]={"Roll no ","Students name","Gender","Age","Fees paid"};
   
    String data[][]={{"1","Pranav Mhaske","M","22","40,000"},
                     {"2","Shruti Musale","F","21","30,000"},
                    {"3","Pranit Mandlik","M","22","50,000"},
                    {"4","Sanket Nigal","M","22","70,000"},
 
                    {"5","Omkar Mandlik","M","23","88,000"},
                    {"6","Mayur Sonawane","M","23","46,000"} 
                };
                 JTable jt=new JTable(data,heading);
                 JScrollPane jsp=new JScrollPane(jt);
                 
                 add(jsp);
                 jsp.setBounds(180,300,800,100);
 } 
 public static void main(String args[])
 {
new jtable();
 }  
}