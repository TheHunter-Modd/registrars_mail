import javax.swing.*;
import java.awt.*;

public class inward_mails extends JFrame {

    JButton geniBtn, exitBtn,back, logoutBtn;

    inward_mails(){
        setTitle("General Mail Dashboard");

        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel label = new JLabel("Welcome to the Dashboard");
        label.setFont(new Font("Serif", Font.BOLD, 30));
        label.setForeground(Color.BLACK);
        label.setBounds(350, 100, 500, 50);
        add(label);

        geniBtn = new JButton("GENERAL INWARD");
        geniBtn.setBounds(400, 150, 250, 40);
        geniBtn.setBackground(Color.BLACK);
        geniBtn.setForeground(Color.WHITE);
        //geniBtn.addActionListener(this);
        add(geniBtn);


        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(985, 20, 100, 30);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        //exitBtn.addActionListener(this);
        add(exitBtn);

        back = new JButton("BACK");
        back.setBounds(20,20,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        //back.addActionListener(this);
        add(back);

        logoutBtn = new JButton("LOG OUT");
        logoutBtn.setBounds(400, 370, 250, 40);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        //logoutBtn.addActionListener(this);
        add(logoutBtn);




        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new inward_mails();
    }
}

