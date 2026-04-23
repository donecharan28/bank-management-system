package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {
        String formno;
        JComboBox comboBox,comboBox2,comboBox3,comboBox4,comboBox5;
        JTextField textPan,textAadhar;
        JRadioButton r1,r2,e1,e2;
        JButton next;
        Signup2(String formno){
            super("APPLICATION FORM");
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
            Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel image = new JLabel(i3);
            image.setBounds(150,5,100,100);
            add(image);
            this.formno = formno;

            JLabel l1 = new JLabel("Page 2");
            l1.setFont(new Font("Raleway",Font.BOLD,22));
            l1.setBounds(300,30,600,40);
            add(l1);

            JLabel l2 = new JLabel("Additional Details:");
            l2.setFont(new Font("Raleway",Font.BOLD,22));
            l2.setBounds(300,60,600,40);
            add(l2);

            JLabel l3 = new JLabel("Religion :");
            l3.setFont(new Font("Raleway",Font.BOLD,18));
            l3.setBounds(100,120,100,30);
            add(l3);

            String religion[] = {"HINDHU","MUSILM","CHRISTIAN","SIKH","OTHER"};
            comboBox = new JComboBox(religion);
            comboBox.setFont(new Font("Raleway",Font.BOLD,14));
            comboBox.setBackground(new Color(252,208,76));
            comboBox.setBounds(350,120,320,30);
            add(comboBox);

            JLabel l4 = new JLabel("Category :");
            l4.setFont(new Font("Raleway",Font.BOLD,18));
            l4.setBounds(100,170,100,30);
            add(l4);

            String Category[] = {"GENERAL","OBC","SC","ST","OTHER"};
            comboBox2 = new JComboBox(Category);
            comboBox2.setFont(new Font("Raleway",Font.BOLD,14));
            comboBox2.setBackground(new Color(252,208,76));
            comboBox2.setBounds(350,170,320,30);
            add(comboBox2);

            JLabel l5 = new JLabel("Income :");
            l5.setFont(new Font("Raleway",Font.BOLD,18));
            l5.setBounds(100,220,100,30);
            add(l5);

            String Income[] = {"NULL","<1,50,000","<2,50,000","5,00,000","UPTO 10,00,000","ABOVE 10,00,000"};
            comboBox3 = new JComboBox(Income);
            comboBox3.setFont(new Font("Raleway",Font.BOLD,14));
            comboBox3.setBackground(new Color(252,208,76));
            comboBox3.setBounds(350,220,320,30);
            add(comboBox3);

            JLabel l6 = new JLabel("Education :");
            l6.setFont(new Font("Raleway",Font.BOLD,18));
            l6.setBounds(100,270,130,30);
            add(l6);

            String Education[] = {"Non-Graduate","Graduate","Post-Graduate","Doctarate","Other"};
            comboBox4 = new JComboBox(Education);
            comboBox4.setFont(new Font("Raleway",Font.BOLD,14));
            comboBox4.setBackground(new Color(252,208,76));
            comboBox4.setBounds(350,270,320,30);
            add(comboBox4);

            JLabel l7 = new JLabel("Occupation :");
            l7.setFont(new Font("Raleway",Font.BOLD,18));
            l7.setBounds(100,320,150,30);
            add(l7);

            String Occupation[] = {"Salaried","Self-Employee","Business","Student","Retired","Other"};
            comboBox5 = new JComboBox(Occupation);
            comboBox5.setFont(new Font("Raleway",Font.BOLD,14));
            comboBox5.setBackground(new Color(252,208,76));
            comboBox5.setBounds(350,320,320,30);
            add(comboBox5);

            JLabel l8 = new JLabel("PAN Number :");
            l8.setFont(new Font("Raleway",Font.BOLD,18));
            l8.setBounds(100,370,150,30);
            add(l8);

            textPan = new JTextField();
            textPan.setFont(new Font("Raleway",Font.BOLD,14));
            textPan.setBounds(350,370,320,30);
            textPan.setBackground(new Color(252,208,76));
            add(textPan);

            JLabel l9 = new JLabel("Aadhar Number :");
            l9.setFont(new Font("Raleway",Font.BOLD,18));
            l9.setBounds(100,420,180,30);
            add(l9);

            textAadhar = new JTextField();
            textAadhar.setFont(new Font("Raleway",Font.BOLD,14));
            textAadhar.setBounds(350,420,320,30);
            textAadhar.setBackground(new Color(252,208,76));
            add(textAadhar);

            JLabel l10 = new JLabel("Senior Citizen :");
            l10.setFont(new Font("Raleway",Font.BOLD,18));
            l10.setBounds(100,470,180,30);
            add(l10);

            r1 = new JRadioButton("yes");
            r1.setFont(new Font("Raleway",Font.BOLD,14));
            r1.setBackground(new Color(252,208,76));
            r1.setBounds(350,470,100,30);
            add(r1);

            r2 = new JRadioButton("No");
            r2.setFont(new Font("Raleway",Font.BOLD,14));
            r2.setBackground(new Color(252,208,76));
            r2.setBounds(460,470,100,30);
            add(r2);

            ButtonGroup buttonGroup = new ButtonGroup();
            buttonGroup.add(r1);
            buttonGroup.add(r2);

            JLabel l11 = new JLabel("Existing Account :");
            l11.setFont(new Font("Raleway",Font.BOLD,18));
            l11.setBounds(100,520,180,30);
            add(l11);

            e1 = new JRadioButton("yes");
            e1.setFont(new Font("Raleway",Font.BOLD,14));
            e1.setBackground(new Color(252,208,76));
            e1.setBounds(350,520,100,30);
            add(e1);

            e2= new JRadioButton("No");
            e2.setFont(new Font("Raleway",Font.BOLD,14));
            e2.setBackground(new Color(252,208,76));
            e2.setBounds(460,520,100,30);
            add(e2);

            ButtonGroup buttonGroup1 = new ButtonGroup();
            buttonGroup1.add(e1);
            buttonGroup1.add(e2);

            JLabel l12 = new JLabel("Form No :");
            l12.setFont(new Font("Raleway",Font.BOLD,14));
            l12.setBounds(650,10,100,30);
            add(l12);

            JLabel l13 = new JLabel(formno);
            l13.setFont(new Font("Raleway",Font.BOLD,14));
            l13.setBounds(730,10,60,30);
            add(l13);

            next = new JButton("Next");
            next.setFont(new Font("Raleway",Font.BOLD,14));
            next.setBackground(Color.WHITE);
            next.setForeground(Color.BLACK);
            next.setBounds(570,640,100,30);
            next.addActionListener(this);
            add(next);


            setLayout(null);
            setSize(850,750);
            setLocation(450,80);
            getContentPane().setBackground(new Color(252,208,76));
            setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            String rel = (String) comboBox.getSelectedItem();
            String category = (String) comboBox2.getSelectedItem();
            String income = (String) comboBox3.getSelectedItem();
            String education = (String) comboBox4.getSelectedItem();
            String occupation = (String) comboBox5.getSelectedItem();
            String pan = textPan.getText();
            String Aadhar = textAadhar.getText();
            String seniorCitizen = null;
            if(r1.isSelected()){
                seniorCitizen = "yes";
            }else if(r2.isSelected()){
                seniorCitizen = "No";
            }
            String existingAccount = null;
            if(e1.isSelected()){
                existingAccount = "yes";
            }else if(e2.isSelected()){
                existingAccount = "No";
            }
            try {
                if(textPan.getText().equals("") || textAadhar.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Fill all the details");
                }else{
                    Connn c1 = new Connn();
                    String q = "insert into signuptwo values('"+formno+"','"+rel+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+pan+"','"+Aadhar+"','"+seniorCitizen+"','"+existingAccount+"')";
                    c1.statement.executeUpdate(q);

                    new Signup3(formno);
                    setVisible(false);
                }
            }catch (Exception E){
                E.printStackTrace();
            }
    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
