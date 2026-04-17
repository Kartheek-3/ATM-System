
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini extends JFrame implements ActionListener {
    String pin;
    JButton button;
    mini(String pin){
        this.pin = pin;
        getContentPane().setBackground(new Color(255,204,204));
        setSize(400,600);
        setLocation(20,20);
        setLayout(null);

        JLabel label1 = new JLabel();
        label1.setBounds(20,140,400,200);
        add(label1);

        JLabel label2 = new JLabel("E-STATEMENT");
        label2.setFont(new Font("System", Font.BOLD,15));
        label2.setBounds(150,20,200,20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20,80,300,20);
        add(label3);

        JLabel label4 = new JLabel();
        label4.setBounds(20,400,300,20);
        add(label4);

        try{
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from login1 where pin = '"+pin+"'");
            while (resultSet.next()){
                System.out.println("Test1");
                label3.setText("Card Number:  "+ resultSet.getString("card_no").substring(0,4) + "XXXXXXXX"+ resultSet.getString("card_no").substring(12));
            }
        }catch (Exception e ){
            e.printStackTrace();
        }

        try{
            double accountbalance =0;
            Conn c = new Conn();
            Conn c1 = new Conn();
            String qry = "select accountbalance from masteraccont where pin=" + pin;
            ResultSet resultSet1 = c1.statement.executeQuery("select accountbalance from masteraccont where pin = '"+pin+"'");
            ResultSet resultSet = c.statement.executeQuery("select * from transactions where pin = '"+pin+"'");
            while (resultSet.next()) {
                System.out.println("Test2");

                label1.setText(label1.getText() + "<html>" + resultSet.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + resultSet.getString("amount") +"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+ resultSet.getString("t_type")+ "<br><br><html>");



            }
            while (resultSet1.next()){
                accountbalance=Double.parseDouble(resultSet1.getString("accountbalance"));


            }
            System.out.println("Total balance :"+accountbalance);
            label4.setText("Your Total Balance is Rs "+accountbalance);
        }catch (Exception e){
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(20,500,100,25);
        button.addActionListener(this);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        add(button);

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