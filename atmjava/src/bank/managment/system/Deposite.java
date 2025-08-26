package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposite extends JFrame implements ActionListener
{String pin;
    JTextField text;
    JButton p1,p2;
    public  Deposite(String pin) {


        this.pin=pin;
        setLocation(0,0);
        setSize(2000,1080);
        setLayout(null);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(2000,830,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,2000,1000);
        add(l3);

        JLabel lable1=new JLabel("ENTER THE AMOUNT WANT TO DEPOSITE");
        lable1.setBounds(460,230,350,35);
        lable1.setFont(new Font("System",Font.BOLD,16));
        lable1.setForeground(Color.white);
        l3.add(lable1);

        text = new JTextField();
        text.setBackground(new Color(65,125,128));
        text.setForeground(Color.WHITE);
        text.setBounds(460,300,320,25);
        text.setFont(new Font("Raleway",Font.BOLD,22));
        l3.add(text);


        p1 = new JButton("DEPOSIT");
        p1.setBounds(950,362,150,35);
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.WHITE);
        p1.addActionListener(this);
        l3.add(p1);

        p2 = new JButton("BACK");
        p2.setBounds(950,406,150,35);
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.WHITE);
        p2.addActionListener(this);
        l3.add(p2);


        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = text.getText();
            Date date = new Date();


            if (e.getSource() == p1) {
                if (text.getText().equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Enter the amount");
                }
                else {
                    Com c= new Com();
                    c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')");
                    JOptionPane.showMessageDialog(null,"Rs."+amount+"Depoist succesfully");
                    setVisible(false);
                    new main_class(pin);

                }

            }else if (e.getSource()==p2){
                setVisible(false);
            }
        }
        catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
       new Deposite("");
    }
}
