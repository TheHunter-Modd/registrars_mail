import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class home_page extends JFrame implements ActionListener {
    JButton adminlogBtn;


    home_page(){
        setTitle("Home");

        adminlogBtn = new JButton("ADMIN LOGIN");
        adminlogBtn.setBounds(450,250,150,30);
        adminlogBtn.setBackground(Color.black);
        adminlogBtn.setForeground(Color.white);
        adminlogBtn.addActionListener(this);
        add(adminlogBtn);

        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == adminlogBtn) {
            setVisible(false);
            new login_page();
        } /*else if (e.getSource() == student) {
            //setVisible(false);
            //new Student_login();
        }*/
    }
    public static void main(String[] args) {
        new home_page();
    }
}
