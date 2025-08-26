package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class signup2 extends JFrame implements ActionListener {
  String formno;
  JComboBox combo,cate,sal,edu,ocu;
  JTextField  pan,addr;
  JRadioButton r1 , r2, e1,e2;
  JButton next;

    signup2(String first){

        super("Application Form");
        setLayout(null);
        setSize(800,750);
        setLocation(360,40);
        getContentPane().setBackground(new Color(230, 241, 171));

         this.formno=formno;

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.jpg"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image= new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image);

        JLabel l1=new JLabel("page2");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(300,30,600,40);
        add(l1);

        JLabel l2=new JLabel("Addtonl details: ");
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        l2.setBounds(300,60,600,40);
        add(l2);

        JLabel l3=new JLabel("Religion: ");
        l3.setFont(new Font("Raleway",Font.BOLD,22));
        l3.setBounds(100,120,100,30);
        add(l3);

        String ar[]={"hindu","muslim","christian","others"};
        combo = new JComboBox(ar);
        combo.setBackground(new Color(230, 241, 171));
        combo.setBounds(350,120,320,30);
        combo.setFont(new Font("Raleway",Font.BOLD,14));
        add(combo);

        JLabel l4=new JLabel("Category: ");
        l4.setFont(new Font("Raleway",Font.BOLD,22));
        l4.setBounds(100,170,110,30);
        add(l4);

        String ar2[]={"Gernal","OBC","SC","ST","others"};
        cate = new JComboBox(ar2);
        cate.setBackground(new Color(230, 241, 171));
        cate.setBounds(350,170,320,30);
        cate.setFont(new Font("Raleway",Font.BOLD,14));
        add(cate);

        JLabel l5=new JLabel("Icome: ");
        l5.setFont(new Font("Raleway",Font.BOLD,18));
        l5.setBounds(100,220,110,30);
        add(l5);

        String ar3[]={"NULL","150000","250000","500000","1000000"};
        sal = new JComboBox(ar3);
        sal.setBackground(new Color(230, 241, 171));
        sal.setBounds(350,220,320,30);
        sal.setFont(new Font("Raleway",Font.BOLD,14));
        add(sal);

        JLabel l6=new JLabel("Eduction: ");
        l6.setFont(new Font("Raleway",Font.BOLD,18));
        l6.setBounds(100,270,110,30);
        add(l6);

        String ar4[]={"Graduction","Post Graduction","MBBS","Others","non Graduate"};
        edu = new JComboBox(ar4);
        edu.setBackground(new Color(230, 241, 171));
        edu.setBounds(350,270,320,30);
        edu.setFont(new Font("Raleway",Font.BOLD,14));
        add(edu);


        JLabel l7=new JLabel("Occuption: ");
        l7.setFont(new Font("Raleway",Font.BOLD,18));
        l7.setBounds(100,340,110,30);
        add(l7);

        String ar5[]={"Salaried","Self-Employrd","Business","Student","Others"};
        ocu = new JComboBox(ar5);
        ocu.setBackground(new Color(230, 241, 171));
        ocu.setBounds(350,340,320,30);
        ocu.setFont(new Font("Raleway",Font.BOLD,14));
        add(ocu);


        JLabel l8=new JLabel("Pan Number: ");
        l8.setFont(new Font("Raleway",Font.BOLD,18));
        l8.setBounds(100,390,250,30);
        add(l8);

        pan = new JTextField();
        pan.setFont(new Font("Rayeway",Font.BOLD,18));
        pan.setBounds(350,390,250,30);
        add(pan);

        JLabel l9=new JLabel("Addar Number: ");
        l9.setFont(new Font("Raleway",Font.BOLD,18));
        l9.setBounds(100,440,250,30);
        add(l9);

        addr= new JTextField();
        addr.setFont(new Font("Rayeway",Font.BOLD,18));
        addr.setBounds(350,440,250,30);
        add(addr);

        JLabel l10=new JLabel("Senior Citizen: ");
        l10.setFont(new Font("Raleway",Font.BOLD,18));
        l10.setBounds(100,490,250,30);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Rayeway",Font.BOLD,14));
        r1.setBounds(350,490,100,30);
        r1.setBackground(new Color(230, 241, 171));
         add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Rayeway",Font.BOLD,14));
        r2.setBounds(460,490,100,30);
        r2.setBackground(new Color(230, 241, 171));
        add(r2);

        ButtonGroup g =new ButtonGroup();
        g.add(r1);
        g.add(r2);

        JLabel l11=new JLabel("Existing Account: ");
        l11.setFont(new Font("Raleway",Font.BOLD,18));
        l11.setBounds(100,540,250,30);
        add(l11);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Rayeway",Font.BOLD,14));
        e1.setBounds(350,540,100,30);
        e1.setBackground(new Color(230, 241, 171));
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Rayeway",Font.BOLD,14));
        e2.setBounds(460,540,100,30);
        e2.setBackground(new Color(230, 241, 171));
        add(e2);

        ButtonGroup g2 =new ButtonGroup();
        g2.add(e1);
        g2.add(e2);

        JLabel l12=new JLabel("Form No: ");
        l12.setFont(new Font("Raleway",Font.BOLD,18));
        l12.setBounds(650,10,100,30);
        add(l12);

        JLabel l13=new JLabel(formno);
        l13.setFont(new Font("Raleway",Font.BOLD,18));
        l13.setBounds(750,10,60,30);
        add(l13);


        next =new JButton("Next");
        next.setBounds(570,640,100,30);
        next.setFont(new Font("Rayeway",Font.BOLD,14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
           add(next);



        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String rel=(String) combo.getSelectedItem();
        String cat=(String) cate.getSelectedItem();
        String inc=(String) sal.getSelectedItem();
        String edu2=(String) edu.getSelectedItem();
        String occup=(String) ocu.getSelectedItem();
        String panc=pan.getText();
        String adddr=addr.getText();
        String setizen=null;
        if (r1.isSelected()){
            setizen="yes";
        } else if (r2.isSelected()) {
            setizen="no";
        }
        String eAccount=null;
        if (e1.isSelected()){
            eAccount="yes";
        } else if (e2.isSelected()) {
            eAccount="no";
        }

        try {
            if (pan.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Enter The Details");
            }
            else {
                Com c2=new Com();
                String q= "insert into signuptwo values('"+formno+"','"+rel+"','"+cat+"','"+inc+"','"+edu2+"','"+occup+"','"+panc+"','"+adddr+"','"+setizen+"','"+eAccount+"')";
                 c2.statement.executeUpdate(q);
                 new signup3(formno);
                 setVisible(false);
            }

        }
        catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new signup2("");
    }
}
