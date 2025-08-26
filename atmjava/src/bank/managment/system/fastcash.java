package bank.managment.system;

import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class fastcash extends JFrame implements ActionListener {

    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;
    fastcash(String pin){
        this.pin=pin;
        setSize(2000,1500);
        setLocation(0,0);
        setLayout(null);


        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(2000,830,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,2000,1000);
        add(l3);

        JLabel j=new JLabel("Select Withdraw Amount");
        j.setBounds(530,280,700,35);
        j.setFont(new Font("System",Font.BOLD,30));
        j.setForeground(Color.WHITE);
        l3.add(j);

        b1 = new JButton("Rs 100");
        b1.setForeground(Color.WHITE);
        b1.setBounds(400,354,150,36);
        b1.setBackground(new Color(65,125,128));
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("Rs 500");
        b2.setForeground(Color.WHITE);
        b2.setBounds(990,354,150,36);
        b2.setBackground(new Color(65,125,128));
        b2.addActionListener(this);
        l3.add(b2);

        b3 = new JButton("Rs 1000");
        b3.setForeground(Color.WHITE);
        b3.setBounds(400,404,150,36);
        b3.setBackground(new Color(65,125,128));
        b3.addActionListener(this);
        l3.add(b3);

        b4 = new JButton("Rs 2000");
        b4.setForeground(Color.WHITE);
        b4.setBounds(990,404,150,36);
        b4.setBackground(new Color(65,125,128));
        b4.addActionListener(this);
        l3.add(b4);

        b5 = new JButton("Rs 5000");
        b5.setForeground(Color.WHITE);
        b5.setBounds(400,454,150,36);
        b5.setBackground(new Color(65,125,128));
        b5.addActionListener(this);
        l3.add(b5);

        b6 = new JButton("Rs 10000");
        b6.setForeground(Color.WHITE);
        b6.setBounds(990,454,150,36);
        b6.setBackground(new Color(65,125,128));
        b6.addActionListener(this);
        l3.add(b6);

        b7 = new JButton("Back ");
        b7.setForeground(Color.WHITE);
        b7.setBounds(400,500,150,36);
        b7.setBackground(new Color(65,125,128));
        b7.addActionListener(this);
        l3.add(b7);

        //  ButtonGroup b=new ButtonGroup();
//        b.add(b1);
//        b.add(b2);
//        b.add(b3);
//        b.add(b4);
//        b.add(b5);
//        b.add(b6);
//        b.add(b7);



        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==b7){
            setVisible(false);
            new main_class(pin);
        }
        else {
            String amount=((JButton)e.getSource()).getText().substring(3);
            Com c = new Com();
            Date date = new Date();
            try {
                ResultSet result = c.statement.executeQuery("select*from bank where pin='" + pin + "'");

                int balance=0;
                while (result.next()){
                    if(result.getString("type").equals("deposit")){
                        balance += Integer.parseInt(result.getString("ammount"));
                    }else {
                        balance -= Integer.parseInt(result.getString("ammount"));
                    }
                    String num = "17";
                }
                if (e.getSource() != b7 && balance<Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"insufficient balance");
                    return;
                }
                c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Withdraw','"+amount+"')");
                JOptionPane.showMessageDialog(null,"rs"+amount+"debited sucessfully");
            }
            catch (Exception E){
                E.printStackTrace();
            }
            setVisible(false);
            new main_class(pin);
        }

    }

    public static void main(String[] args) {
        new fastcash("");
    }
}
