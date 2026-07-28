//SANKET Codes
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class swing_prog02 extends JFrame implements ActionListener
{
    JLabel lbtitle1,lbtitle2,lbno1,lbno2,lbadd,lbsub,lbmul,lbdiv;
    JTextField tfno1,tfno2,tfadd,tfsub,tfmul,tfdiv;
    JButton butresult,butreset,butexit;
     JPanel p1,p2,p3,p4,p5,p6;
 swing_prog02()
 {
    setSize(800,800);
    setLayout(new FlowLayout());
    setBackground(Color.pink);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(Color.pink);
    Font f1=new Font("ARIAL bLack",Font.PLAIN,30);
Font f2=new Font("ARIAL bLack",Font.BOLD,20);

//label
lbtitle1=new JLabel("Arithmatic opretion on two decximal number");
lbtitle2= new JLabel("using swing frame work");
lbno1=new JLabel("Frist Number");
lbno2=new JLabel("Second Number");
lbadd=new JLabel("Addition");
lbsub=new JLabel("substraction");
lbmul=new JLabel("muityplication");
lbdiv=new JLabel("division");

//TextField
tfno1=new JTextField(10);
tfno2=new JTextField(10);
tfadd=new JTextField(10);
tfsub=new JTextField(10);
tfmul=new JTextField(10);
tfdiv=new JTextField(10);

butresult=new JButton("Result");
butreset=new JButton("Reset");
butexit=new JButton("Exit");

butresult.addActionListener(this);
butreset.addActionListener(this);
butexit.addActionListener(this);

p1= new JPanel(new FlowLayout());
p2= new JPanel(new GridLayout(2,1 ,10,10));
p3= new JPanel(new FlowLayout());
p4= new JPanel(new FlowLayout());
p5= new JPanel(new GridLayout(2,2,10,10));
p6= new JPanel(new GridLayout(5 ,2,10,10));

lbtitle1.setFont(f1);
lbtitle2.setFont(f1);

lbno1.setFont(f2);
lbno2.setFont(f2);
tfno1.setFont(f2);
tfno2.setFont(f2);
butresult.setFont(f2);
butreset.setFont(f2);
butexit.setFont(f2);
lbadd.setFont(f2);
lbsub.setFont(f2);
lbmul.setFont(f2);
lbdiv.setFont(f2);
tfadd.setFont(f2);
tfsub.setFont(f2);
tfmul.setFont(f2);
tfdiv.setFont(f2);

   p1.add(lbtitle1);
   p2.add(lbtitle2);
   p3.add(lbno1);
   p3.add(tfno1);
   p3.add(lbno2);
   p3.add(tfno2);
   p4.add(butresult);
   p4.add(butreset);
   p4.add(butexit);
   p5.add(lbadd);
   p5.add(tfadd);
   p5.add(lbsub);
   p5.add(tfsub);
   p5.add(lbmul);
   p5.add(tfmul);
   p5.add(lbdiv);
   p5.add(tfdiv);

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
if(ae.getSource() == butresult) {
            if(tfno1.getText().length()==0 && tfno2.getText().length()==0){
                JOptionPane.showMessageDialog(this,"you didnt wntered any number" );
                tfno1.requestFocus();
            }
        

            else if(tfno1.getText().length()==0){
                JOptionPane.showMessageDialog(this,"no first number entered");
                tfno1.requestFocus();
            }
            

        else if(tfno2.getText().length()==0) {
            JOptionPane.showMessageDialog(this,"no  second entered");
            tfno2.requestFocus();
        }
        else {

        
            double a,b,add,sub,mul,div;
            a = Double.parseDouble(tfno1.getText()); 
            b = Double.parseDouble(tfno2.getText()); 
            add = a+b;
            sub = a-b;
            mul = a*b;
            div = a/b;
            tfadd.setText(String.valueOf(add));
            tfsub.setText(String.valueOf(sub));
            tfmul.setText(String.valueOf(mul));
            tfdiv.setText(String.valueOf(div));
        }
    }
    
        else if (ae.getSource()==butreset){
            tfno1.setText("");
            tfno2.setText("");
            tfadd.setText("");
            tfsub.setText("");
            tfmul.setText("");
            tfdiv.setText("");

        }else if (ae.getSource()==butexit){
            dispose();
        }
    }

 
 public static void main(String args[])
 {
 new swing_prog02();
 }


} 