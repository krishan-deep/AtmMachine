package bank.managment.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp extends JFrame implements ActionListener {
    Random rn = new Random();
    long first4 = (rn.nextLong() % 9000L)+1000L;
    String first = " " +Math.abs(first4);
    Button next;
    JLabel lable4,label5,label6,label3,label,label1,label2;
    JRadioButton radio,radio2,r,r2,r3;
    JTextField textname,textname2,pinc,add,cty,stat,email1;
    JDateChooser date;

    SignUp(){

        super("Registration From");


        getContentPane().setBackground(new Color(222,255,228));
       setLayout(null);
        setSize(850,800);
        setLocation(360,40);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.jpg"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image= new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

      Label lable= new Label("APPLICATION Fromo No."+ first);
       lable.setBounds(160,20,600,40);
      lable.setFont(new Font("Ariaal",Font.BOLD,38));
       add(lable);


       JLabel label2 = new JLabel("page 1");
       label2.setBounds(330,70,600,30);
       label2.setFont(new Font("Ralway",Font.BOLD,28));
       add(label2);


       JLabel label3= new JLabel("Personal Details");
       label3.setFont(new Font("Raleway",Font.BOLD,28));
       label3.setBounds(290,90,600,30);
       add(label3);

       lable4 = new JLabel("Name: ");
       lable4.setBounds(100,190,100,30);
       lable4.setFont(new Font("Raleway",Font.BOLD,30));
       add(lable4);

        textname= new JTextField();
       textname.setBounds(300,190,400,30);
       textname.setFont(new Font("Raleway",Font.BOLD,14));
       add(textname);

        JLabel lable5 = new JLabel(" Father Name: ");
        lable5.setBounds(100,250,250,30);
        lable5.setFont(new Font("Raleway",Font.BOLD,30));
        add(lable5);

         textname2= new JTextField();
        textname2.setBounds(300,250,400,30);
        textname2.setFont(new Font("Raleway",Font.BOLD,14));
        add(textname2);

        JLabel dob = new JLabel(" Date of Birth: ");
        dob.setBounds(100,340,300,30);
        dob.setFont(new Font("Raleway",Font.BOLD,30));
        add(dob);
         date = new JDateChooser();
       date.setForeground(new Color(150,150,150));
        date.setBounds(300,340,400,30);
       // date.setBackground(Color.cyan);
        add(date);

        JLabel lable6 =new JLabel("GENDER: ");
        lable6.setFont(new Font("Raleway",Font.BOLD,30));
        lable6.setBounds(100,290,200,30);
        add(lable6);

        radio = new JRadioButton("MALE");
        radio.setBounds(300,290,100,30);
        radio.setFont(new Font("Raleway",Font.BOLD,14));
        radio.setBackground(new Color(222,255,228));
        add(radio);

        radio2 = new JRadioButton("FEMALE");
        radio2.setBounds(450,290,90,30);
        radio2.setFont(new Font("Raleway",Font.BOLD,14));
        radio2.setBackground(new Color(222,255,228));
        add(radio2);

        ButtonGroup b= new ButtonGroup();
        b.add(radio);
        b.add(radio2);

        JLabel email3 = new JLabel("Email: ");
        email3.setBounds(100,390,200,30);
        email3.setFont(new Font("Raleway",Font.BOLD,30));
        add(email3);

         email1= new JTextField();
        email1.setBounds(300,390,400,30);
        email1.setFont(new Font("Rayeway",Font.BOLD,14));
        add(email1);

        JLabel lablems = new JLabel("Martial Status: ");
        lablems.setBounds(100,440,200,30);
        lablems.setFont(new Font("Raleway",Font.BOLD,30));
        add(lablems);

        r=new JRadioButton("Married");
        r.setBounds(300,440,100,30);
        r.setFont(new Font("Raleway",Font.BOLD,14));
        r.setBackground(new Color(222,255,228));
        add(r);

        r2=new JRadioButton("Single");
        r2.setBounds(400,440,100,30);
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(222,255,228));
        add(r2);

        r3=new JRadioButton("Other");
        r3.setBounds(500,440,100,30);
        r3.setFont(new Font("Raleway",Font.BOLD,14));
        r3.setBackground(new Color(222,255,228));
        add(r3);

        ButtonGroup b2=new ButtonGroup();
        b2.add(r);
        b2.add(r2);
        b2.add(r3);


        JLabel lableadd = new JLabel("Address: ");
        lableadd.setBounds(100,490,200,30);
        lableadd.setFont(new Font("Raleway",Font.BOLD,30));
        add(lableadd);

          add= new JTextField();
        add.setBounds(300,490,400,30);
        add.setFont(new Font("Rayeway",Font.BOLD,14));
        add(add);

        JLabel city = new JLabel("City: ");
        city.setBounds(100,540,200,30);
        city.setFont(new Font("Raleway",Font.BOLD,30));
        add(city);

          cty= new JTextField();
        cty.setBounds(300,540,400,30);
        cty.setFont(new Font("Rayeway",Font.BOLD,14));
        add(cty);

        JLabel pin = new JLabel("Pin Code: ");
        pin.setBounds(100,590,200,30);
        pin.setFont(new Font("Raleway",Font.BOLD,30));
        add(pin);

         pinc= new JTextField();
        pinc.setBounds(300,590,400,30);
        pinc.setFont(new Font("Rayeway",Font.BOLD,14));
        add(pinc);


        JLabel state = new JLabel("State: ");
        state.setBounds(100,640,200,30);
        state.setFont(new Font("Raleway",Font.BOLD,30));
        add(state);

         stat= new JTextField();
        stat.setBounds(300,640,400,30);
        stat.setFont(new Font("Rayeway",Font.BOLD,14));
        add(stat);

      next = new Button("Next");
      next.setBackground(Color.BLACK);
      next.setForeground(Color.WHITE);
      next.setFont(new Font("Raleway",Font.BOLD,14));
      next.setBounds(620,710,80,25);
      next.addActionListener(this);
      add(next);


        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
     String form=first;
     String name= textname.getText();
     String fname=textname2.getText();
     String address=add.getText();
     String city=cty.getText();
     String pincode=pinc.getText();
     String state= stat.getText();
     String emaill=email1.getText();
     String dob=((JTextField) date.getDateEditor().getUiComponent()).getText();
     String gender=null;
     if(radio.isSelected()){
      gender="MALE";
     }
     else if (radio2.isSelected()){
      gender="FEMALE";
     }

     String status=null;
     if (r.isSelected()){
      status="Married";
     } else if (r2.isSelected()){
      status="unmarried";
     } else if (r3.isSelected()){
      status="other";
     }
        try{
         if (name.equals("")){
          JOptionPane.showMessageDialog(null,"Fill the Details");
         } else  {
          Com com1=new Com();
          String q="insert into signup values('"+form+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+emaill+"','"+status+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
          com1.statement.executeUpdate(q);

         }
       new signup2(first);
        }

        catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUp();
    }
}
