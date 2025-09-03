import javax.swing.*;
import java.awt.*;

public class splash extends JFrame {

    splash(){



        getContentPane().setBackground(new Color(243,225,255));
        setTitle("Registrars Mail");

        JLabel heading = new JLabel("Registrars Mail");
        heading.setBounds(425,230,500,50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);



        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);


        try{
            Thread.sleep(5000);
            setVisible(false);
            new home_page();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new splash();
    }
}
