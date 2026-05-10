package Manager;
import javax.swing.*;
import java.awt.*;

public class WinManager{
    JFrame frame;
    JPanel plansza, buttonPanel, logPanel;
    JTextArea logArea;
    JScrollPane scrollArea;
    int rows, cols;
    public WinManager(int rows, int cols)
    {
        this.rows = rows;
        this.cols = cols;
        InitWindow();
    }

    private void InitWindow()
    {
        //Stworzenie okna
        frame = new JFrame("Wirtualny Świat");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // O autorze
        JLabel authorLabel = new JLabel("Hubert Witkowski 207985", SwingConstants.CENTER);
        frame.add(authorLabel, BorderLayout.NORTH);

        // dodanie planszy
        plansza = new JPanel(new GridLayout(rows,cols));
        for (int i = 0; i < rows * cols; i++) {
            JPanel tempZw = new JPanel();
            tempZw.setBackground(Color.WHITE);
            plansza.add(tempZw);
        }
        frame.add(plansza, BorderLayout.CENTER);

        //panel z przyciskami
        buttonPanel = new JPanel(new GridLayout(3,1));
        JButton nextTurnButton = new JButton("Nastepna tura");
        JButton saveButton = new JButton("Zapisz świat");
        JButton loadButton = new JButton("Wczytaj świat");

        buttonPanel.add(nextTurnButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        //panel ze zdarzeniami
        logPanel = new JPanel(new BorderLayout());
        logArea = new JTextArea(20,20);
        logArea.setEditable(false);
        scrollArea = new JScrollPane(logArea);
        logPanel.add(new JLabel("           Dziennik zdarzeń"), BorderLayout.NORTH);
        logPanel.add(scrollArea, BorderLayout.CENTER);
        frame.add(logPanel, BorderLayout.EAST);

        frame.pack();
        frame.setVisible(true);
    }
}
