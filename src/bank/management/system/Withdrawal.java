package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawal extends JFrame implements ActionListener {
    JTextField textField;
    JButton b1,b2;
    String pin;
    Withdrawal(String pin){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1480,830);
        add(image);

        JLabel l1 = new JLabel("MAXIMUM WITHDRAWAL IS RS 10,000");
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(435,180,700,35);
        l1.setForeground(Color.white);
        image.add(l1);

        JLabel l2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        l2.setFont(new Font("System",Font.BOLD,16));
        l2.setBounds(470,220,700,35);
        l2.setForeground(Color.white);
        image.add(l2);

        textField = new JTextField();
        textField.setFont(new Font("Raleway",Font.BOLD,16));
        textField.setBounds(435,260,320,25);
        textField.setBackground(new Color(65,125,128));
        textField.setForeground(Color.white);
        add(textField);

        b1 = new JButton("WITHDRAWAL");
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

        this.pin = pin;

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1) {
            try {
                String amount = textField.getText();
                Date date = new Date();
                if (textField.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please Enter Amount You Want To Withdrawal");
                } else {
                    Connn c = new Connn();
                    ResultSet resultSet = c.statement.executeQuery("select * from bank where Pin_no = '" + pin + "'");
                    int balance = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(resultSet.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insufficient Amount");
                        return;
                    } else if (Integer.parseInt(amount) > 10000) {
                        JOptionPane.showMessageDialog(null, "Maximum Amount To Withdrawal is Rs 10,000");
                        return;
                    }
                    c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "','withdrawal','" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs " + amount + " debited Successfully");
                    setVisible(false);
                    new main_Class(pin);
                }
            } catch (Exception E) {

            }
        } else if (e.getSource()==b2) {
            setVisible(false);
            new main_Class(pin);
        }
    }

    public static void main(String[] args) {
        new Withdrawal("");
    }
}
