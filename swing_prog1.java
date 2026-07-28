//two number addition code  in swing 
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class swing_prog1 extends JFrame implements ActionListener
{
    JLabel lbtitle,lbno1,lbno2,lbadd;
    JTextField tfno1,tfno2,tfadd;
    JButton butresult,butclose,butclear;

    swing_prog1()
    {
        setSize(1000,1200);
        
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.pink   );
        Font f1=new Font("Arial black",Font.PLAIN,30);
        Font f2=new Font("Arial black",Font.BOLD,20);

        lbtitle= new JLabel("Addition of two number");
        lbno1= new JLabel("First number");
        lbno2= new JLabel("Second number");
        lbadd=new JLabel("Additon is");

        tfno1=new JTextField(10);
        tfno2=new JTextField(10);
        tfadd=new JTextField(10);

        butresult=new JButton("Show result");
        butclear= new JButton("Clear data");
        butclose = new JButton("Close");
        
        butresult.addActionListener(this);
        butclose.addActionListener(this);
        butclear.addActionListener(this);
        

        JPanel p1=new JPanel(new FlowLayout());
        JPanel p2=new JPanel(new GridLayout(2,2,5,5));
        JPanel p3=new JPanel(new FlowLayout());
        JPanel p4=new JPanel(new FlowLayout());
        JPanel p5=new JPanel(new GridLayout(4,1,10,10));

        lbtitle.setFont(f1);

        lbno1.setFont(f2);
        lbno2.setFont(f2);
        lbadd.setFont(f2);
        tfno1.setFont(f2);
        tfno2.setFont(f2);
        tfadd.setFont(f2);
        butresult.setFont(f2);
        butclear.setFont(f2);
        butclose.setFont(f2);

        tfadd.setEditable(false);
        
        



        p5.add(p1);
        p5.add(p2);
        p5.add(p3);
        p5.add(p4);
        add(p5);

        p1.add(lbtitle);
        p2.add(lbno1);
        p2.add(tfno1);
        p2.add(lbno2);
        p2.add(tfno2);
        p3.add(butresult);
        p3.add(butclear);
        p3.add(butclose);
        p4.add(lbadd);
        p4.add(tfadd);
setVisible(true);

    }
    
        public void actionPerformed(ActionEvent ae)
        {
            if(ae.getSource()==butresult)
           {
            if(tfno1.getText().length()==0)
            {

                JOptionPane.showMessageDialog(this,"You did not enter the first number");
                tfno1.requestFocus();
                 


            }
            else if(tfno2.getText().length()==0)
            {
                JOptionPane.showMessageDialog(this,"Please Enter the Second number");
                tfno2.requestFocus();

            }
            else
            {
             double add, n1,n2;
               n1=Double.parseDouble(tfno1.getText());
               n2=Double.parseDouble(tfno1.getText());       
               add=n1+n2;
               tfadd.setText(String.valueOf(add));
            }
        }
            else if(ae.getSource()==butclear)
            {
                tfno1.setText(null);
                tfno2.setText(null);
                tfadd.setText(null);

            }
            else if(ae.getSource()==butclose)
            {
                dispose();
            }
        }
    public static void main(String args[])
    {
        new swing_prog1();
    }}