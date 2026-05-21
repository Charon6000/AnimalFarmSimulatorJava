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
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

public class WinManager{
    private JFrame frame;
    private JTextArea logArea;
    private JComboBox<String> animalComboBox;
    private HexPanel plansza;
    private int rows, cols;
    private final Swiat swiat;
    private final Tryb tryb;

    public WinManager(int cols,int rows,  Swiat swiat, Tryb tryb) {
        this.rows = rows;
        this.cols = cols;
        this.swiat = swiat;
        this.tryb = tryb;
        TworzOkno();

        //Nasluchiwanie inputu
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

        //Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu menuPlik = getJMenu();
        menuBar.add(menuPlik);
        frame.setJMenuBar(menuBar);

        // dodanie planszy
        frame.add(makePlansza(), BorderLayout.CENTER);

        //panel z przyciskami
        frame.add(makeButtonPanel(), BorderLayout.SOUTH);

        //panel ze zdarzeniami
        frame.add(makeLogPanel(), BorderLayout.EAST);

        // pozwalaja na reakcje na przyciski
        frame.setFocusable(true);
        frame.requestFocusInWindow();
        frame.requestFocus();

        frame.pack();
        frame.setVisible(true);
    }

    private HexPanel makePlansza() {
        this.plansza = new HexPanel(rows, cols, swiat, tryb);
        // Obsluga klikniecia myszka w plansze, sprawdza ktore pole jest najblizej klikniecia i dodaje tam wybrany organizm
        plansza.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                double najmDystans = Double.MAX_VALUE;
                int row=-1, col =-1;
                for (int i = 0; i < rows+1;i++)
                {
                    for(int j = 0; j < cols+1; j++)
                    {
                        double x = j * plansza.getHexRadius() * plansza.getXScale();
                        if(x % 2 == 1 && tryb == Tryb.Hexal)
                            x += plansza.getPanelMargin() * plansza.getXScale()/2;
                        double y = i * plansza.getHexRadius() * plansza.getYScale();

                        double dystans = Math.sqrt(Math.pow(e.getX() - x, 2) + Math.pow(e.getY() - y,2));
                        if(dystans < najmDystans)
                        {
                            najmDystans = dystans;
                            row = i;
                            col = j;
                        }
                    }
                }

                dodajOrganizmKomboBox(row-1, col-1, Objects.requireNonNull(animalComboBox.getSelectedItem()).toString());
            }
        });
        return plansza;
    }

    private JPanel makeButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2));
        JButton nextTurnButton = new JButton("Nastepna tura");

        nextTurnButton.addActionListener(e -> {
            swiat.wykonajTure();
            frame.requestFocus();
        });

        buttonPanel.add(nextTurnButton);
        buttonPanel.add(makeComboBox());
        return buttonPanel;
    }

    private JComboBox<String> makeComboBox() {
        this.animalComboBox = new JComboBox<>();
        animalComboBox.addItem("Antylopa");
        animalComboBox.addItem("Wilk");
        animalComboBox.addItem("Owca");
        animalComboBox.addItem("Wilk");
        animalComboBox.addItem("Zolw");
        animalComboBox.addItem("Lis");
        animalComboBox.addItem("Barszcz Sosnowskiego");
        animalComboBox.addItem("Guarana");
        animalComboBox.addItem("Mlecz");
        animalComboBox.addItem("Trawa");
        animalComboBox.addItem("Wilcze Jagody");
        return animalComboBox;
    }

    private JPanel makeLogPanel() {
        JPanel logPanel = new JPanel(new BorderLayout());
        logArea = new JTextArea(20,20);
        logArea.setEditable(false);
        JScrollPane scrollArea = new JScrollPane(logArea);
        logPanel.add(new JLabel("           Dziennik zdarzeń"), BorderLayout.NORTH);
        logPanel.add(scrollArea, BorderLayout.CENTER);
        return logPanel;
    }

    private JMenu getJMenu() {
        JMenu menuPlik = new JMenu("Plik");

        JMenuItem mWczytaj = new JMenuItem("Wczytaj");
        mWczytaj.addActionListener(e -> Wczytaj());

        JMenuItem mZapisz = new JMenuItem("Zapisz");
        mZapisz.addActionListener(e -> Zapisz());

        menuPlik.add(mWczytaj);
        menuPlik.add(mZapisz);
        return menuPlik;
    }

    public void odswierzPanel() {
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

    // Wczytuje ustawienia swiata z pliku
    private void Wczytaj() {
        dodajLog("Wczytujemy");
        JFileChooser fc = new JFileChooser();
        if(fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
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

    // Zapisuje ustawienia swiata do pliku json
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

    // dodaje wskazany organizm we wskazane miejsce
    public void dodajOrganizmKomboBox(int finalI, int finalJ, String name) {
        Organizm o = null;
        switch (name)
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
}
