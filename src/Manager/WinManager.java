package Manager;
import Parent.Organizm;
import Rosliny.*;
import Zwierzeta.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;

public class WinManager{
    private JFrame frame;
    private JPanel plansza, buttonPanel, logPanel;
    private JTextArea logArea;
    private JScrollPane scrollArea;
    private int rows, cols;
    private Swiat swiat;
    private JComboBox animalComboBox;

    public WinManager(int rows, int cols, Swiat swiat) {
        this.rows = rows;
        this.cols = cols;
        this.swiat = swiat;
        TworzOkno();

        //Ustawienie inputu
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_UP ||e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_E) {
                    swiat.setKlikniety(e);
                    swiat.wykonajTure();
                }
            }
        });
    }

    private void TworzOkno() {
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
        buttonPanel = new JPanel(new GridLayout(3,2));
        JButton nextTurnButton = new JButton("Nastepna tura");
        JButton saveButton = new JButton("Zapisz świat");
        JButton loadButton = new JButton("Wczytaj świat");

        animalComboBox = new JComboBox<>();
        animalComboBox.addItem("Antylopa");
        animalComboBox.addItem("Wilk");
        animalComboBox.addItem("Owca");
        animalComboBox.addItem("Wilk");
        animalComboBox.addItem("Zolw");
        animalComboBox.addItem("Barszcz Sosnowskiego");
        animalComboBox.addItem("Guarana");
        animalComboBox.addItem("Mlecz");
        animalComboBox.addItem("Trawa");
        animalComboBox.addItem("Wilcze Jagody");

        nextTurnButton.addActionListener(e -> {
            swiat.wykonajTure();
            frame.requestFocus();
        });

        buttonPanel.add(nextTurnButton);
        buttonPanel.add(animalComboBox);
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

        // pozwalaja na reakcje na przyciski
        frame.setFocusable(true);
        frame.requestFocusInWindow();
        frame.requestFocus();

        frame.pack();
        frame.setVisible(true);

        odswierzPanel();
    }

    public void odswierzPanel() {
        plansza.removeAll();
        for (int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++)
            {
                JLabel komorka = new JLabel();
                Organizm o = swiat.organizmNaPolu(i,j);

                if(o != null)
                    komorka = o.rysuj();
                else {
                    komorka.setOpaque(true);
                    komorka.setBackground(Color.WHITE);
                }

                int finalI = i;
                int finalJ = j;
                komorka.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        Organizm o = null;
                        switch (Objects.requireNonNull(animalComboBox.getSelectedItem()).toString())
                        {
                            case "Antylopa":
                                o = new Antylopa(finalI, finalJ, swiat);
                                break;
                            case "Lis":
                                o = new Lis(finalI, finalJ, swiat);
                                break;
                            case "Owca":
                                o = new Owca(finalI, finalJ, swiat);
                                break;
                            case "Zolw":
                                o = new Zolw(finalI, finalJ, swiat);
                                break;
                            case "Wilk":
                                o = new Wilk(finalI, finalJ, swiat);
                                break;
                            case "Barszcz Sosnowskiego":
                                o = new BarszczSosnowskiego(finalI, finalJ, swiat);
                                break;
                            case "Guarana":
                                o = new Guarana(finalI, finalJ, swiat);
                                break;
                            case "Mlecz":
                                o = new Mlecz(finalI, finalJ, swiat);
                                break;
                            case "Trawa":
                                o = new Trawa(finalI, finalJ, swiat);
                                break;
                            case "Wilcze Jagody":
                                o = new WilczeJagody(finalI, finalJ, swiat);
                                break;
                        }
                        swiat.dodajOrganizm(o);
                        swiat.wykonajTure();
                        frame.requestFocus();
                    }
                });

                plansza.add(komorka);
            }
        }
        plansza.revalidate();
        plansza.repaint();
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public void dodajLog(String log) {
        logArea.append(log + '\n');

        // przewijanie w dol
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}
