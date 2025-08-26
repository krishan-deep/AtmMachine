package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;


public class login extends JFrame implements ActionListener {
    JLabel lable1;
    JLabel lable2,lable3;
    JTextField textarea;
    JPasswordField password;
    JButton button1,button2,button3;
    login()
    {
        super("Bank Mangment System");
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.jpg"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image= new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);

        ImageIcon ii1= new ImageIcon(ClassLoader.getSystemResource("icon/card.jpg"));
        Image ii2=ii1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon ii3= new ImageIcon(ii2);
        JLabel image2= new JLabel(ii3);
        image2.setBounds(630,350,100,100);
        add(image2);



        lable1 = new JLabel("WELCOME TO ATM");
        lable1.setBounds(230,125,450,40);
     lable1.setForeground(Color.WHITE);
        lable1.setFont(new Font("AvantGarde",Font.BOLD,38));
        add(lable1);

        lable2=new JLabel("card No.");
        lable2.setFont(new Font("Ralway",Font.BOLD,30));
        lable2.setForeground(Color.WHITE);
        lable2.setBounds(150,190,375,30);
        add(lable2);

        textarea = new JTextField(15);
        textarea.setFont(new Font("Arial",Font.BOLD,14));
        textarea.setBounds(325,190,230,30);
        add(textarea);

        lable3=new JLabel("PIN:");
        lable3.setFont(new Font("Ralway",Font.BOLD,30));
        lable3.setForeground(Color.WHITE);
        lable3.setBounds(150,250,375,30);
        add(lable3);

        password = new JPasswordField(15);
        password.setBounds(325,250,230,30);
        password.setFont(new Font("Arial",Font.BOLD,14));
        add(password);

        button1 = new JButton("SIGN IN");
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300,300,100,30);
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430,300,100,30);
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("SIGH UP");
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300,350,230,30);
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.addActionListener(this);
        add(button3);

        ImageIcon iii1= new ImageIcon(ClassLoader.getSystemResource("icon/bg.jpg"));
        Image iii2=iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3= new ImageIcon(iii2);
        JLabel iimage= new JLabel(iii3);
        iimage.setBounds(0,0,850,480);
        add(iimage);



        setLayout(null);
     setSize(850,480);
     setLocation(450,200);
     setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if(e.getSource() == button1){

                Com c4=new Com();

                String card=textarea.getText();
               String pin1=password.getText();
               // String pin2=  new String(pin1);


                String r="select*from login  where Card_no='"+card+"' and pin= '"+pin1+"'";
                ResultSet result= c4.statement.executeQuery(r);
                if (result.next()){
                    setVisible(false);
                    new main_class(pin1);
                }else {
                    JOptionPane.showMessageDialog(null,"Wrong pin and Card no.");
                }

            } else if (e.getSource() == button2){
                textarea.setText("");
                password.setText("");

            } else if (e.getSource() == button3) {
               new SignUp();
            }


        }
        catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new login();
    }
}
