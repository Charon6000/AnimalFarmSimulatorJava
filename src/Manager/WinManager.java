package Manager;
import Parent.Organizm;
import Parent.Tryb;
import Parent.ZapisaneDane;
import Rosliny.*;
import SwingOverride.HexPanel;
import Zwierzeta.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

public class WinManager{
    private JFrame frame;
    private JPanel plansza, buttonPanel, logPanel;
    private JTextArea logArea;
    private JScrollPane scrollArea;
    private int rows, cols;
    private Swiat swiat;
    private JComboBox animalComboBox;
    private JMenuBar menuBar;
    Tryb tryb;

    public WinManager(int rows, int cols, Swiat swiat, Tryb tryb) {
        this.rows = rows;
        this.cols = cols;
        this.swiat = swiat;
        this.tryb = tryb;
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
//        frame.setSize(500, 500);                                     potem zrobic  extend bo bez tego najpierw robi potem mysli (uzyc w konstruktorze)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // O autorze
        JLabel authorLabel = new JLabel("Hubert Witkowski 207985", SwingConstants.CENTER);
        frame.add(authorLabel, BorderLayout.NORTH);

        //Menu
        menuBar = new JMenuBar();
        JMenu menuPlik = getJMenu();
        menuBar.add(menuPlik);
        frame.setJMenuBar(menuBar);

        // dodanie planszy
        plansza = makePanel(tryb, rows, cols, swiat);
        odswierzPanel();
        frame.add(plansza, BorderLayout.CENTER);

        //panel z przyciskami
        buttonPanel = new JPanel(new GridLayout(3,2));
        JButton nextTurnButton = new JButton("Nastepna tura");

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

        if(tryb == Tryb.Grid)
            odswierzPanel();
    }

    private JMenu getJMenu() {
        JMenu menuPlik = new JMenu("Plik");

        JMenuItem mWczytaj = new JMenuItem("Wczytaj");
        mWczytaj.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Wczytaj();
            }
        });

        JMenuItem mZapisz = new JMenuItem("Zapisz");
        mZapisz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Zapisz();
            }
        });

        menuPlik.add(mWczytaj);
        menuPlik.add(mZapisz);
        return menuPlik;
    }

    public void odswierzPanel() {
        plansza.removeAll();
        for (int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++)
            {
                JLabel komorka = new JLabel();
                Organizm o = swiat.organizmNaPolu(i,j);

                if(o != null && tryb == Tryb.Grid)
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
                        swiat.rysujSwiat();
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

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }

    public void dodajLog(String log) {
        logArea.append(log + '\n');

        // przewijanie w dol
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void Wczytaj() {
        dodajLog("Wczytujemy");
        JFileChooser fc = new JFileChooser();
        if(fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            Gson gson = new Gson();
            File plik = fc.getSelectedFile();
            dodajLog("Wczytano plik " + plik.getAbsolutePath());

            try{
                swiat.setDane(Files.readString(plik.toPath()));
            } catch (IOException e) {
                dodajLog("Nie udało się wczytać danych z pliku");
            }
        }
        else {
            dodajLog("Nie udało się wczytać pliku");
        }
    }

    private void Zapisz() {
        JFileChooser fc = new JFileChooser();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        ZapisaneDane dane = swiat.getDane();
        if(fc.showSaveDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            File plik = fc.getSelectedFile();
            try (FileWriter fw= new FileWriter(plik,false)){
                gson.toJson(dane, fw);
            } catch (IOException e) {
                dodajLog("Nie udało się zapisać pliku");
            }
            dodajLog("Zapisano plik " + plik);
        }
        else {
            dodajLog("Nie udało się zapisać pliku");
        }
    }

    private JPanel makePanel(Tryb tryb,int rows,int cols,Swiat swiat)
    {
        if(tryb == Tryb.Grid)
            return new JPanel(new GridLayout(rows,cols));
        return new HexPanel(rows, cols, swiat);
    }
}
