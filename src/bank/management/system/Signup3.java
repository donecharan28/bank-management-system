package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6;
    JButton s,c;
    String formno;
    Signup3(String formno) {
        super("APPLICATION FORM");
        this.formno = formno;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image);

        JLabel l1 = new JLabel("Page 3");
        l1.setBounds(280,40,400,40);
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        add(l1);

        JLabel l2 = new JLabel("Account Details :");
        l2.setBounds(280,70,400,40);
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        add(l2);

        JLabel l3 = new JLabel("Account Type :");
        l3.setBounds(100,140,200,30);
        l3.setFont(new Font("Raleway",Font.BOLD,18));
        add(l3);

        r1 = new JRadioButton("Saving Account");
        r1.setBounds(100,180,190,30);
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(215,252,252));
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setBounds(350,180,230,30);
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(215,252,252));
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setBounds(100,220,230,30);
        r3.setFont(new Font("Raleway",Font.BOLD,14));
        r3.setBackground(new Color(215,252,252));
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setBounds(350,220,300,30);
        r4.setFont(new Font("Raleway",Font.BOLD,14));
        r4.setBackground(new Color(215,252,252));
        add(r4);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);
        buttonGroup.add(r3);
        buttonGroup.add(r4);

        JLabel l4 = new JLabel("Card No :");
        l4.setBounds(100,300,200,30);
        l4.setFont(new Font("Raleway",Font.BOLD,18));
        add(l4);

        JLabel l5 = new JLabel("(your 16-digit card number)");
        l5.setBounds(100,330,200,20);
        l5.setFont(new Font("Raleway",Font.BOLD,12));
        add(l5);

        JLabel l6 = new JLabel("XXXX-XXXX-XXXX-4841");
        l6.setBounds(350,300,250,30);
        l6.setFont(new Font("Raleway",Font.BOLD,18));
        add(l6);

        JLabel l7 = new JLabel("(It would appear on atm card/cheque Book and Statements)");
        l7.setBounds(350,330,350,20);
        l7.setFont(new Font("Raleway",Font.BOLD,12));
        add(l7);

        JLabel l8 = new JLabel("PIN :");
        l8.setBounds(100,370,200,30);
        l8.setFont(new Font("Raleway",Font.BOLD,18));
        add(l8);

        JLabel l9 = new JLabel("XXXX");
        l9.setBounds(350,370,200,30);
        l9.setFont(new Font("Raleway",Font.BOLD,18));
        add(l9);

        JLabel l10 = new JLabel("(4-digit Password)");
        l10.setBounds(100,400,200,20);
        l10.setFont(new Font("Raleway",Font.BOLD,12));
        add(l10);

        JLabel l11 = new JLabel("Services Required :");
        l11.setBounds(100,450,200,30);
        l11.setFont(new Font("Raleway",Font.BOLD,18));
        add(l11);

        c1 = new JCheckBox("ATM CARD");
        c1.setBounds(100,490,200,30);
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setBackground(new Color(215,252,252));
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setBounds(350,490,200,30);
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setBackground(new Color(215,252,252));
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setBounds(100,530,200,30);
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setBackground(new Color(215,252,252));
        add(c3);

        c4 = new JCheckBox("Email Alerts");
        c4.setBounds(350,530,200,30);
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setBackground(new Color(215,252,252));
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setBounds(100,570,200,30);
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setBackground(new Color(215,252,252));
        add(c5);

        c6 = new JCheckBox("Cheque Book");
        c6.setBounds(350,570,200,30);
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setBackground(new Color(215,252,252));
        add(c6);

        JCheckBox c7 = new JCheckBox("I here by decleares that the above entered details correct to the best of my knowledge.",true);
        c7.setBounds(100,650,600,20);
        c7.setFont(new Font("Raleway",Font.BOLD,17));
        c7.setBackground(new Color(215,252,252));
        add(c7);

        JLabel l12 = new JLabel("Form No :");
        l12.setBounds(650,10,100,30);
        l12.setFont(new Font("Raleway",Font.BOLD,14));
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setBounds(730,10,60,30);
        l13.setFont(new Font("Raleway",Font.BOLD,14));
        add(l13);

        s = new JButton("Submit");
        s.setFont(new Font("Raleway",Font.BOLD,18));
        s.setBackground(Color.BLACK);
        s.setForeground(Color.white);
        s.addActionListener(this);
        s.setBounds(250,700,100,30);
        add(s);

        c = new JButton("Cancel");
        c.setFont(new Font("Raleway",Font.BOLD,18));
        c.setBackground(Color.BLACK);
        c.setForeground(Color.white);
        c.addActionListener(this);
        c.setBounds(420,700,100,30);
        add(c);



        setLayout(null);
        setSize(850,800);
        setVisible(true);
        setLocation(400,20);
        getContentPane().setBackground(new Color(215,252,252));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String accounttype = null;
        if(r1.isSelected()){
            accounttype = "Saving Account";
        }else if(r2.isSelected()){
            accounttype = "Fixed Deposit Account";
        }else if(r3.isSelected()){
            accounttype = "Current Account";
        }else if(r4.isSelected()){
            accounttype = "Recurring Deposit Account";
        }
        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 1409963000000000L;
        String card =""+Math.abs(first7);

        long first3 = (ran.nextLong() % 9000L) + 1000L;
        String pin =""+Math.abs(first3);

        String services = "";
        if(c1.isSelected()){
            services =services+"ATM CARD";
        }else if(c2.isSelected()){
            services =services+"Internet Banking";
        }else if(c3.isSelected()){
            services = services+"Mobile Banking";
        }else if(c4.isSelected()){
            services = services+"Email Alerts";
        } else if (c5.isSelected()) {
            services = services+"Cheque Book";
        } else if (c6.isSelected()) {
            services = services+"Cheque Book";
        }
        try {
            if(e.getSource() == s){
                if(accounttype.equals("")){
                    JOptionPane.showMessageDialog(null,"Fill all the fields");
                }else{
                    Connn c1 = new Connn();
                    String q1 = "insert into signupthree values('"+formno+"','"+accounttype+"','"+card+"','"+pin+"','"+services+"')";
                    String q2 = "insert into login values('"+formno+"','"+card+"','"+pin+"')";
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null,"Card_Number : "+card+"\n Pin :"+pin);
                    new Deposit(pin);
                    setVisible(false);
                }
            } else if (e.getSource()==c) {
                System.exit(0);
            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup3("");
    }


}
