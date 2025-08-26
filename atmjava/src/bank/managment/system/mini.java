package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini extends JFrame implements ActionListener

{
    String pin;
    JButton b1;

    mini(String pin){
        this.pin=pin;

        setSize(400,600);
        setLayout(null);
        setLocation(20,20);
        getContentPane().setBackground(new Color(255,204,204));

        JLabel lable1=new JLabel();
        lable1.setBounds(20,140,400,200);
        add(lable1);

        JLabel lable2 =new JLabel("KRISHNA");
        lable2.setFont(new Font("System",Font.BOLD,15));
        lable2.setBounds(150,20,200,20);
        add(lable2);

        JLabel lable3 =new JLabel();
        lable3.setBounds(20,80,300,20);
        add(lable3);

        JLabel lable4 =new JLabel();
        lable4.setBounds(20,80,300,20);
        add(lable4);

        try{
            Com c= new Com();
            ResultSet result=c.statement.executeQuery("select*from login where pin='"+pin+"'");
            while (result.next()){
                lable3.setText("cardNumber"+result.getString("Card_no").substring(0,4)+"xxxxxxxx"+result.getString("Card_no").substring(12));

            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        try{
            Com c =new Com();
            int balance=0;
            ResultSet result= c.statement.executeQuery("select*from bank where pin='"+pin+"'");
            while (result.next()) {
                lable1.setText(lable1.getText()+"<html>"+result.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+result.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+result.getString("ammount"+"<br></html>"));

                if (result.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(result.getString("ammount"));
                } else {
                    balance -= Integer.parseInt(result.getString("ammount"));
                }
            }
            lable4.setText("your total balace in rs  "+balance);
        }





        catch (Exception E){
            E.printStackTrace();
        }
        b1=new JButton("Exist");
        b1.setBounds(20,500,100,25);
        b1.setBackground(Color.black);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);

    }

    public static void main(String[] args) {

        new mini("");
    }
}
