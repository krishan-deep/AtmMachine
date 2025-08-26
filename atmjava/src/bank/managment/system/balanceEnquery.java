package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.function.LongToIntFunction;

public class balanceEnquery extends JFrame implements ActionListener {
    JLabel lable2;;
    JButton p1;
    JTextField text;
    String pin;

    balanceEnquery(String pin)
    {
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

        JLabel lable1=new JLabel("Your current Balance is:");
        lable1.setBounds(430,230,7000,35);
        lable1.setFont(new Font("System",Font.BOLD,16));
        lable1.setForeground(Color.white);
        l3.add(lable1);

        lable2=new JLabel();
        lable2.setBounds(430,270,400,35);
        lable2.setFont(new Font("System",Font.BOLD,16));
        lable2.setForeground(Color.white);
        l3.add(lable2);

        text = new JTextField();
        text.setBackground(new Color(65,125,128));
        text.setForeground(Color.WHITE);
        text.setBounds(460,300,320,25);
        text.setFont(new Font("Raleway",Font.BOLD,22));
        l3.add(text);


        p1 = new JButton("Back");
        p1.setBounds(950,406,150,35);
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.WHITE);
        p1.addActionListener(this);
        l3.add(p1);

        int balance=0;
           try {
               Com c =new Com();
               ResultSet result= c.statement.executeQuery("select*from bank where pin='"+pin+"'");
               while (result.next()){
                   if (result.getString("type").equals("Deposit")){
                       balance += Integer.parseInt(result.getString("ammount"));
                   }else {
                       balance -= Integer.parseInt(result.getString("ammount"));
                   }
               }

           }catch (Exception E){
               E.printStackTrace();
           }
           lable2.setText(""+balance);



        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main_class(pin);

    }

    public static void main(String[] args) {
        new balanceEnquery("");
    }
}
