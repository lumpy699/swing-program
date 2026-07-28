import java.sql.*;
import java.awt.*;
import java.io.*;
import java.awt.event.*;
import javax.swing.*;
public class student_search_form extends JFrame implements ActionListener 
{
   JLabel lbtitle,lbrollno,lbstudname,lbgender,lbcourse,lbadmdate,lbfeespaid;
   JTextField tfrollno,tfstudname,tfgender,tfcourse,tfadmdate,tffeespaid;
   JButton butsearch,butclose;
   Connection con=null;
   student_search_form()
   {
    setSize(1050,800);
    setLayout(null);
    setTitle("Add Record into Table");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(Color.pink);
    Font f1=new Font("arial black",Font.PLAIN,32); 
    Font f2=new Font("arial",Font.BOLD,22); 
    Font f3=new Font("times new roman",Font.BOLD,16); 

    lbtitle=new JLabel("Studenets Record Searching Form");
    lbrollno=new JLabel("Roll no");
    lbstudname=new JLabel("Student Name");
    lbgender=new JLabel("Gender");
    lbcourse=new JLabel("Course");
    lbadmdate=new JLabel("Admission Date");
    lbfeespaid=new JLabel("Fees Paid");

    tfrollno=new JTextField();
    tfstudname=new JTextField();
    tfgender=new JTextField();
    tfcourse=new JTextField();
    tfadmdate=new JTextField();
    tffeespaid=new JTextField();


    butsearch=new JButton("Search the student");
    butclose=new JButton("Close");

    butsearch.addActionListener(this);
    butclose.addActionListener(this);

    lbtitle.setFont(f1);
    lbrollno.setFont(f2);
    lbstudname.setFont(f2);
    lbgender.setFont(f2);
    lbcourse.setFont(f2);
    lbadmdate.setFont(f2);
    lbfeespaid.setFont(f2);

    tfrollno.setFont(f3);
    tfstudname.setFont(f3);
    tfgender.setFont(f3);
    tfcourse.setFont(f3);
    tfadmdate.setFont(f3);
    tffeespaid.setFont(f3);


    butsearch.setFont(f3);
    butclose.setFont(f3);

    add(lbtitle);
    add(lbrollno);
    add(tfrollno);
    add(lbstudname);
    add(tfstudname);
    add(lbgender);
    add(tfgender);
    add(lbcourse);
    add(tfcourse);
    add(lbadmdate);
    add(tfadmdate);
    add(lbfeespaid);
    add(tffeespaid);

    add(butsearch);
    add(butclose);


    lbtitle.setBounds(275,75,600,35);
    lbrollno.setBounds(100,200,300,25);
    tfrollno.setBounds(450,200,150,25);
    lbstudname.setBounds(100,250,300,25);
    tfstudname.setBounds(450,250,550,25);
    lbgender.setBounds(100,300,300,25);
    tfgender.setBounds(450,300,150,25);
    lbcourse.setBounds(100,350,300,25);
    tfcourse.setBounds(450,350,250,25);
    lbadmdate.setBounds(100,400,300,25);
    tfadmdate.setBounds(450,400,250,25);
    lbfeespaid.setBounds(100,450,300,25);
    tffeespaid.setBounds(450,450,200,25);

    butsearch.setBounds(300,600,200,25);
    butclose.setBounds(600,600,200,25);

    tfrollno.setEditable(false);
    tfstudname.setEditable(false);
    tfgender.setEditable(false);
    tfcourse.setEditable(false);
    tfadmdate.setEditable(false);
    tffeespaid.setEditable(false);

    

    
    try{
        Class.forName("oracle.jdbc.OracleDriver");
        con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        // JOptionPane.showMessageDialog(this,"Connection successfull");
        
    }catch(SQLException e1)
    {
        JOptionPane.showMessageDialog(this,"Problem occured while establishng oracle connection");

    }
    catch(ClassNotFoundException e2)
    {
        JOptionPane.showMessageDialog(this,"Oacle driver not found");

    }



    setVisible(true);
   }
    


    public void actionPerformed(ActionEvent ae)
    {
    if(ae.getSource()==butsearch)
    {
     String xrollno;
     xrollno=JOptionPane.showInputDialog(this,"Enter Roll number of the student, whose record you want to search"); 

     try
     {
      Statement st=con.createStatement();
      ResultSet rs=st.executeQuery("Select count(*) from pravara_students where rollno="+xrollno);
      rs.next();
      int n=rs.getInt(1);
      if(n==0)
        JOptionPane.showMessageDialog(this,"Invalid roll number,record of such student is not exits in table");
        
      else
        {
            Statement st2=con.createStatement();
            ResultSet rs2=st2.executeQuery("Select * from pravara_students where rollno="+xrollno);
            rs2.next();
            int srollno=rs2.getInt(1);
            String sname=rs2.getString(2);
            String sgender=rs2.getString(3);
            String scourse=rs2.getString(4);
            String sadmdate=rs2.getString(5);
            int sfeespaid=rs2.getInt(6);

            tfrollno.setText(String.valueOf(srollno));
            tfstudname.setText(String.valueOf(sname));
            tfgender.setText(String.valueOf(sgender));
            tfcourse.setText(String.valueOf(scourse));    
            tfadmdate.setText(String.valueOf(sadmdate));
            tffeespaid.setText(String.valueOf(sfeespaid));

            JOptionPane.showMessageDialog(this,"Record of student is found and viewed on screen");
            rs2.close();
            rs2=null;
            st2=null;


        } 

        
        rs.close();
        rs=null;
        st=null;
    }
    
     catch(SQLException e3)
    {
    JOptionPane.showMessageDialog(this,"Problem arises while seraching the record ");
    }


    }

    
    else if(ae.getSource()==butclose)
    {
        try{
            con.close();
        }catch(SQLException e2)
        {
        JOptionPane.showMessageDialog(this,"Problem arises while closing the connection");
        }
        dispose();
    }
    }
    public static void main(String args[])
    {
        student_search_form obj=new student_search_form();
    }
}