import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class swing_checkbox extends JFrame implements  ActionListener
{
JLabel lbtitle,lbstudname,lbsubjects,lbpoints;
JTextField tfstudname,tfpoints;
JButton butresult,butreset,butclose;
JCheckBox jcb1,jcb2,jcb3;

swing_checkbox(){
setSize(1000,600);
setLayout(null);
getContentPane().setBackground(Color.PINK);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
Font f1 = new Font("Arial Black",Font.PLAIN,30);
Font f2 = new Font("Arial",Font.BOLD,18);

lbtitle = new JLabel("Demo of Swing Checkbox control");
lbstudname = new JLabel ("Student name ");
lbsubjects= new JLabel ("Favourite coding Subjects");
lbpoints= new JLabel ("Applicable Rating Points");

tfstudname = new   JTextField();
tfpoints = new   JTextField();

jcb1=new JCheckBox("Python",false);
jcb2=new JCheckBox("Java",false);
jcb3=new JCheckBox("Oracle",false);


butresult = new JButton("produce the result");
butreset = new JButton("reset the form");
butclose = new JButton("close the form");
butresult.addActionListener(this);
butreset.addActionListener(this);
butclose.addActionListener(this);

lbtitle.setFont(f1);
lbstudname.setFont(f2);
lbsubjects.setFont(f2);
lbpoints.setFont(f2);
tfstudname.setFont(f2);
tfpoints.setFont(f2);
butresult.setFont(f2);
butreset.setFont(f2);
butclose.setFont(f2);
jcb1.setFont(f2);
jcb2.setFont(f2);
jcb3.setFont(f2);

add(lbtitle);
add(lbstudname);
add(tfstudname);
add(lbsubjects);
add(jcb1);
add(jcb2);
add(jcb3);

add(butresult);
add(butreset);
add(butclose);
add(lbpoints);
add(tfpoints);

lbtitle.setBounds(200,75,600,35);
lbstudname.setBounds(100,160,200,25);
tfstudname.setBounds(350,160,500,25);
lbsubjects.setBounds(100,200,200,25);
jcb1.setBounds(350,200,150,25);
jcb2.setBounds(550,200,150,25);
jcb3.setBounds(800,200,150,25);
butresult.setBounds(150,320,200,30);
butreset.setBounds(400,320,200,30);
butclose.setBounds(650,320,200,30);
lbpoints.setBounds(100,460,200,25);
tfpoints.setBounds(350,460,200,25);

setVisible(true);
tfstudname.addKeyListener(
new KeyAdapter()
{
public void keyTyped(KeyEvent ke)
{
if(tfstudname.getText().length()>=24)
ke.consume();
}
}
);


}
public void actionPerformed(ActionEvent ae)
{
if(ae.getSource()==butresult)
{
if(tfstudname.getText().length()==0)
{
tfstudname.requestFocus();
JOptionPane.showMessageDialog(this,"student name is blank,please enter student name ");
}
else
{
int rp;
if(jcb1.isSelected() && !jcb2.isSelected() && !jcb3.isSelected())
rp=5;
else if(!jcb1.isSelected() && jcb2.isSelected() && !jcb3.isSelected())
rp=7;
else if(!jcb1.isSelected() && !jcb2.isSelected() && jcb3.isSelected())
rp=10;
else if(jcb1.isSelected() && jcb2.isSelected() && !jcb3.isSelected())
rp=15;
else if(jcb1.isSelected() && !jcb2.isSelected() && jcb3.isSelected())
rp=20;
else if(!jcb1.isSelected() && jcb2.isSelected() && jcb3.isSelected())
rp=25;
else if(jcb1.isSelected() && jcb2.isSelected() && jcb3.isSelected())
rp=33;
else
rp=0;
tfpoints.setText(String.valueOf(rp));


}
}

else if(ae.getSource()==butreset)
{
tfstudname.setText(null);
tfpoints.setText(null);
jcb1.setSelected(false);
jcb2.setSelected(false);
jcb3.setSelected(false);
tfstudname.requestFocus();
}
else if(ae.getSource()==butclose)
{
dispose();

}
}

public static void main(String args[])
{ 

new swing_checkbox();

}
}