package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class withdraw extends JFrame implements ActionListener {

    String pin;
    JTextField text;
    JButton p1,p2;
    public withdraw(String pin){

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

        JLabel lable1=new JLabel("Maximum withdraw is RS 10,000");
        lable1.setBounds(460,230,7000,35);
        lable1.setFont(new Font("System",Font.BOLD,16));
        lable1.setForeground(Color.white);
        l3.add(lable1);

        JLabel lable2=new JLabel("Please enter your amount");
        lable2.setBounds(460,270,400,35);
        lable2.setFont(new Font("System",Font.BOLD,16));
        lable2.setForeground(Color.white);
        l3.add(lable2);

        text = new JTextField();
        text.setBackground(new Color(65,125,128));
        text.setForeground(Color.WHITE);
        text.setBounds(460,300,320,25);
        text.setFont(new Font("Raleway",Font.BOLD,22));
        l3.add(text);


        p1 = new JButton("Withdraw");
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
if (e.getSource()==p1) {
    try {
        String amount = text.getText();
        Date date = new Date();
        if (text.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Please enter the amount");
        } else {
            Com c = new Com();
            ResultSet resultset = c.statement.executeQuery("select*from bank where pin='" + pin + "'");
            int balance = 0;
            while (resultset.next()) {
                if (resultset.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultset.getString("ammount"));
                } else {
                    balance -= Integer.parseInt(resultset.getString("ammount"));
                }
            }
            if(balance < Integer.parseInt(amount)) {
                JOptionPane.showMessageDialog(null, "Insufficiant balance");
                return;
            }
            c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "','Withdraw','" + amount + "')");
            JOptionPane.showMessageDialog(null, "Debited Succesfull ");
            setVisible(false);
            new main_class(pin);
        }


    } catch (Exception E) {
        E.printStackTrace();
    }
}else {
    new main_class(pin);
    setVisible(false);
}
    }

    public static void main(String[] args) {
        new withdraw("");
    }
}
