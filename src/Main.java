import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Main {

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Wirtualny Świat");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel authorLabel = new JLabel("Hubert Witkowski 207985", SwingConstants.CENTER);
        frame.add(authorLabel, BorderLayout.NORTH);

//        JPanel panel = new JPanel(new GridLayout(400,400));
//        frame.add(panel, BorderLayout.CENTER);

        frame.pack();
        frame.setVisible(true);
    }
}