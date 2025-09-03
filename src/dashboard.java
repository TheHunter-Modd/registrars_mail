import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class dashboard extends JFrame implements ActionListener {

    JButton geniBtn, outwardBtn, logoutBtn;
    dashboard(){

        setTitle("Admin Dashboard");

        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel label = new JLabel("Welcome to the Dashboard");
        label.setFont(new Font("Serif", Font.BOLD, 30));
        label.setForeground(Color.BLACK);
        label.setBounds(350, 100, 500, 50);
        add(label);

        geniBtn = new JButton("INWARD MAIL");
        geniBtn.setBounds(400, 150, 250, 40);
        geniBtn.setBackground(Color.BLACK);
        geniBtn.setForeground(Color.WHITE);
        geniBtn.addActionListener(this);
        add(geniBtn);

        outwardBtn = new JButton("OUTWARD MAIL");
        outwardBtn.setBounds(400, 210, 250, 40);
        outwardBtn.setBackground(Color.BLACK);
        outwardBtn.setForeground(Color.WHITE);
        outwardBtn.addActionListener(this);
        add(outwardBtn);

        JButton logoutBtn = new JButton("LOG OUT");
        logoutBtn.setBounds(400, 370, 250, 40);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.addActionListener(this);
        add(logoutBtn);




        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == geniBtn) {
            setVisible(false);
            new inward_mails();
        } else if (e.getSource() == outwardBtn) {
            setVisible(false);
            new outward_mails();
        }
    }

    public static void main(String[] args) {
        new dashboard();
    }
}
