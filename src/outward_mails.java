import javax.swing.*;
import java.awt.*;

public class outward_mails extends JFrame {


    JButton genoBtn, mgmtBtn, vcBtn,  exitBtn,back,  logoutBtn;
    outward_mails(){
        setTitle("Outward Mail Dashboard");

        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel label = new JLabel("Welcome to the Outward Mail Dashboard");
        label.setFont(new Font("Serif", Font.BOLD, 30));
        label.setForeground(Color.BLACK);
        label.setBounds(350, 100, 500, 50);
        add(label);


        genoBtn = new JButton("GENERAL OUTWARD");
        genoBtn.setBounds(400, 210, 250, 40);
        genoBtn.setBackground(Color.BLACK);
        genoBtn.setForeground(Color.WHITE);
        //.addActionListener(this);
        add(genoBtn);

        mgmtBtn = new JButton("MANAGEMENT OUTWARD");
        mgmtBtn.setBounds(400, 270, 250, 40);
        mgmtBtn.setBackground(Color.BLACK);
        mgmtBtn.setForeground(Color.WHITE);
        //mgmtBtn.addActionListener(this);
        add(mgmtBtn);

        vcBtn = new JButton("VC'S OUTWARD");
        vcBtn.setBounds(400, 320, 250, 40);
        vcBtn.setBackground(Color.BLACK);
        vcBtn.setForeground(Color.WHITE);
        //vcBtn.addActionListener(this);
        add(vcBtn);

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
        new outward_mails();
    }
}

