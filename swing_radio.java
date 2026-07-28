//impliment redio button in swing class
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class swing_radio extends JFrame implements ActionListener
{
    JLabel lbtitle,lbstudentname,lbgender,lbfees_paid,lbac;
    JTextField tfstudentname,tffees_paid,tfac;
    JButton butresult,butreset,butclose;
    JRadioButton rbmale,rbfemale;
    ButtonGroup bg;
      swing_radio() {
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.yellow);
        setTitle("Radio Button in Swing");

        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 18);

        lbtitle = new JLabel("Understanding Swing Radio buttons");
        lbstudentname = new JLabel("Student name");
        lbgender = new JLabel("Gender");
        lbfees_paid = new JLabel("Fees Paid");
        lbac = new JLabel("Applicable concession");

        tfstudentname = new JTextField(10);
        tffees_paid = new JTextField(10);
        tfac = new JTextField(10);

        bg = new ButtonGroup();
        rbmale = new JRadioButton("Male");
        rbfemale = new JRadioButton("Female");
        bg.add(rbmale);
        bg.add(rbfemale);

        butresult = new JButton("Produce the result");
        butreset = new JButton("Reset");
        butclose = new JButton("Close");

        butresult.addActionListener(this);
        butreset.addActionListener(this);
        butclose.addActionListener(this);

        lbtitle.setFont(f1);
        lbstudentname.setFont(f2);
        lbgender.setFont(f2);
        lbac.setFont(f2);
        tfstudentname.setFont(f2);
        lbfees_paid.setFont(f2);
        tffees_paid.setFont(f2);
        tfac.setFont(f2);
        rbmale.setFont(f2);
        rbfemale.setFont(f2);
        butresult.setFont(f2);
        butreset.setFont(f2);
        butclose.setFont(f2);

        add(lbtitle);
        add(lbstudentname);
        add(tfstudentname);
        add(lbgender);
        add(rbmale);
        add(rbfemale);
        add(lbfees_paid);
        add(tffees_paid);
        add(butresult);
        add(butreset);
        add(butclose);
        add(lbac);
        add(tfac);

        lbtitle.setBounds(100, 10, 600, 35);
        lbstudentname.setBounds(20, 40, 200, 35);
        tfstudentname.setBounds(150, 40, 200, 35);
        lbgender.setBounds(20, 75, 110, 30);
        rbmale.setBounds(110, 75, 110, 30);
        rbfemale.setBounds(220, 75, 110, 30);
        lbfees_paid.setBounds(20, 105, 110, 30);
        tffees_paid.setBounds(130, 105, 110, 30);
        butresult.setBounds(40, 140, 200, 30);
        butreset.setBounds(240, 140, 100, 30);
        butclose.setBounds(340, 140, 100, 30);
        lbac.setBounds(20, 170, 250, 30);
        tfac.setBounds(270, 170, 250, 30);
        tfac.setEditable(false);

        // Input restriction for student name (max 25 characters)
        tfstudentname.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent ke) {
                if (tfstudentname.getText().length() >= 25)
                    ke.consume();
            }
        });

        // Input restriction for fees (only digits allowed)
        tffees_paid.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent ke) {
                char ch = ke.getKeyChar();
                if (!Character.isDigit(ch)) {
                    ke.consume();
                }
            }
        }); 
    }   
public void actionPerformed(ActionEvent ae)
{
if(ae.getSource()==butresult)
{
  if(tfstudentname.getText().length()==0)
  {
    tfstudentname.requestFocus();
      JOptionPane.showMessageDialog(this,"you did not enter the name");

  }
  else if(!rbmale.isSelected() && !rbfemale.isSelected())
  {
    JOptionPane.showMessageDialog(this,"you did not select the gender");
  }
  else if(tffees_paid.getText().length()==0)
  {
    tffees_paid.requestFocus();
    JOptionPane.showMessageDialog(this,"you did not enter the fees");
  }
  else 
  {
    int fp=Integer.parseInt(tffees_paid.getText());
double ac;
if(rbmale.isSelected())
{
    ac=(double)fp*5/100;
    
}
else if(rbfemale.isSelected())
{
    ac=(double)fp*7/100;
}

else
ac=0;
tfac.setText(String.valueOf(ac));
    
  }
}
 else if ( ae.getSource()==butreset)
 {
     rbmale.setSelected(false);
     tfstudentname.setText("");
     tffees_paid.setText("");
     tfac.setText("");
     //bgmale.clearSelection();
    tfstudentname.requestFocus();



 }
 else if (ae.getSource()==butclose)
 {
dispose();
 }

}
public static void main(String[] args) {
    

       new     swing_radio();


}
    }
