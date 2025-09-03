import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class login_page extends JFrame implements ActionListener {
    JTextField username;
    JPasswordField password;
    JButton back, loginBtn, exitBtn;

    login_page(){
        setTitle("Login Page");

        JLabel heading = new JLabel("LOGIN");
        heading.setBounds(450,50,500,50);
        heading.setFont(new Font("serif",Font.BOLD, 25));
        add(heading);

        JLabel UsernameLable = new JLabel("Username");
        UsernameLable.setBounds(400,150,100,30);
        add(UsernameLable);

        username = new JTextField();
        username.setBounds(500,150,200,30);
        add(username);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(400,200,100,30);
        add(passwordLabel);

        password = new JPasswordField();
        password.setBounds(500,200,200,30);
        add(password);



        loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(450,250,150,30);
        loginBtn.setBackground(Color.black);
        loginBtn.setForeground(Color.white);
        loginBtn.addActionListener(this);
        add(loginBtn);

        back = new JButton("BACK");
        back.setBounds(20,20,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
       back.addActionListener(this);
        add(back);

        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(400, 340, 250, 40);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.addActionListener(this);
        add(exitBtn);

        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back){
            setVisible(false);
            new home_page();
        } else if (e.getSource() == loginBtn) {
            String username = this.username.getText();
            String password = new String(this.password.getPassword());

            try {
                conn conn = new conn();
                String query = "SELECT * FROM admin_login WHERE username = '" + username + "' AND password = '" + password + "'";
                ResultSet rs = conn.statement.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new dashboard();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database error occurred.");
            }
        }else if (e.getSource() == exitBtn) {
            dispose();
            System.exit(90);
        }
    }

    public static void main(String[] args) {
        new login_page();
    }
}
