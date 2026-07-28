import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class swing_prog3 extends JFrame implements ActionListener
{
   
JLabel Jlbtitle,Jlbtitle1,Jlbno1,Jlbno2,Jlbno3,Jlbln,Jlbsn;
JTextField Jtfno1,Jtfno2,Jtfno3,Jtfln,Jtfsn;
JButton Jbutresult,Jbutclear,Jbutclose;
    swing_prog3()
    {
 setSize(800,500);
    setLayout(new FlowLayout());
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setLayout(null);
        getContentPane().setBackground(Color.pink);
        Font f1=new Font("Arial black",Font .BOLD,30);
        Font f2 =new Font ("arial Black",Font.PLAIN,19);
         
        Jlbtitle =new JLabel ("Demo of keylistener keyEvent");
        Jlbtitle1 = new JLabel("Find Largest And Smallest Number");
      Jlbno1 = new JLabel ("Frist NUmber");  
      Jlbno2 = new JLabel ("Second NUmber");
      Jlbno3 = new JLabel ("Third  NUmber");
      Jlbln= new JLabel ("Laregest Number");
        Jlbsn= new JLabel ("Smallest Number");


        Jtfno1=new JTextField (10);
             Jtfno2=new JTextField (10);

                  Jtfno3=new JTextField (10);

                       Jtfln=new JTextField (10);
                            Jtfsn=new JTextField (10);

         Jbutresult= new JButton ("Show Result");                   
         Jbutclear= new JButton ("Clear");
         Jbutclose= new JButton ("Close");

         
         Jbutresult.addActionListener(this);
                  Jbutclear.addActionListener(this);
                     Jbutclose.addActionListener(this);

                     Jlbtitle.setFont(f1);
                      Jlbtitle1.setFont(f1);
                      Jlbno1.setFont(f2);
                      Jlbno2.setFont(f2);
                      Jlbno3.setFont(f2);
                      Jtfno1.setFont(f2);
                      Jtfno2.setFont(f2);
                      Jtfno3.setFont(f2);
                      Jbutresult.setFont(f2);
                      Jbutclear.setFont(f2);
                      Jbutclose.setFont(f2);


                      JPanel p1 =new JPanel(new FlowLayout()); 
                      JPanel p2 =new JPanel(new FlowLayout()); 
                      JPanel p3=new JPanel(new GridLayout(3,3,10,10)); 
                      JPanel p4=new JPanel(new FlowLayout()); 
                      JPanel p5 =new JPanel(new GridLayout(2,2,10,10)); 
                      JPanel p6 =new JPanel(new GridLayout(5,1,10,10)); 

                      p1.add(Jlbtitle);
                      p2.add(Jlbtitle1);
                      p3.add(Jlbno1);
                      p3.add(Jtfno1);
                      p3.add(Jlbno2);
                      p3.add(Jtfno2);
                      p3.add(Jlbno3);
                      p3.add(Jtfno3);
                      p4.add(Jbutresult);
                       p4.add(Jbutclear);
                        p4.add(Jbutclose);
                        p5.add (Jlbln);
                        p5.add (Jlbsn);

                        p6.add(p1);
                         p6.add(p2);
                          p6.add(p3);
                           p6.add(p4);
                            p6.add(p5);
                            add(p6);

                            setVisible(true);
    }

                              public void actionPerformed(ActionEvent ae)
                               {

                                   }
                                   public static void main (String args[])
                                   {
                                     new swing_prog3();


                                   }

                                                                                                                

                                                                                                                        
    }



    
