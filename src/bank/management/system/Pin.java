package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pin extends JFrame implements ActionListener {
    JButton b1,b2;
    JPasswordField p1,p2;
    String pin;
    Pin(String pin){
        this.pin = pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1480,830);
        add(image);

        JLabel l1 = new JLabel("CHANGE YOUR PIN");
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(420,180,400,35);
        l1.setForeground(Color.white);
        image.add(l1);

        JLabel l2 = new JLabel("NEW PIN: ");
        l2.setFont(new Font("System",Font.BOLD,16));
        l2.setBounds(420,220,150,35);
        l2.setForeground(Color.white);
        image.add(l2);

        p1 = new JPasswordField();
        p1.setFont(new Font("Raleway",Font.BOLD,16));
        p1.setBounds(600,220,150,25);
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.white);
        add(p1);

        JLabel l3 = new JLabel("RE-ENTER NEW PIN: ");
        l3.setFont(new Font("System",Font.BOLD,16));
        l3.setBounds(420,250,400,35);
        l3.setForeground(Color.white);
        image.add(l3);

        p2 = new JPasswordField();
        p2.setFont(new Font("Raleway",Font.BOLD,16));
        p2.setBounds(600,255,150,25);
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.white);
        add(p2);


        b1 = new JButton("CHANGE");
        b1.setBounds(665,362,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        image.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(665,406,150,35);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.white);
        b2.addActionListener(this);
        image.add(b2);

        setSize(1550,1080);
        setLayout(null);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String Pin1 = p1.getText();
            String Pin2 = p2.getText();
            if(!Pin1.equals(Pin2)){
                JOptionPane.showMessageDialog(null,"Entered PIN does not match");
                return;
            }
            if(e.getSource()==b1){
                if(p1.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Enter NEW PIN");
                    return;
                }
                if(p2.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Enter RE-ENTER PIN");
                    return;
                }
                Connn c = new Connn();
                String q1 = "update bank set Pin_no = '"+Pin1+"' where Pin_no = '"+pin+"'";
                String q2 = "update login set Pin_no = '"+Pin1+"' where Pin_no = '"+pin+"'";
                String q3 = "update signupthree set Pin_no = '"+Pin1+"' where Pin_no = '"+pin+"'";

                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                c.statement.executeUpdate(q3);

                JOptionPane.showMessageDialog(null,"PIN changed successfully");
                setVisible(false);
                new main_Class(pin);
            } else if (e.getSource()==b2) {
                new main_Class(pin);
                setVisible(false);
            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Pin("");
    }
}
