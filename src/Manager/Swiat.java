package Manager;

import Parent.*;
import Rosliny.*;
import Zwierzeta.*;
import com.google.gson.*;
import java.awt.event.KeyEvent;
import java.util.*;

public abstract class Swiat
{
    private List<Organizm> organizmy = new ArrayList<>();
    private List<Organizm> noweOrganizmy = new ArrayList<>();
    public transient WinManager winManager;
    private int klikniety, tura=1;
    private final Tryb tryb;

    public Swiat(int cols,int rows, Tryb tryb) {
        winManager = new WinManager(rows, cols, this, tryb);
        dodajOrganizm(new Czlowiek(cols/2,rows/2,this));
        this.tryb = tryb;
        AutogenerujOrganizmy(10);
        wykonajTure();
    }

    public void wykonajTure() {
        sortujOrganizmy();

        for (Organizm o : organizmy) {
            if(o.getAlive()) o.akcja();
        }

        organizmy.addAll(noweOrganizmy);
        noweOrganizmy.clear();

        usunMartwych();
        rysujSwiat();
        this.dodajLog("Tura " + tura);
        tura++;
    }

    public void rysujSwiat() {
        // Opóźnienie odświeżania dla Swing, w przeciwnym wypadku mam exception error
        javax.swing.SwingUtilities.invokeLater(() -> winManager.odswierzPanel());
    }

    // Zwraca pierwszy w kolejnosci organizm zajmujacy dane pole
    public Organizm organizmNaPolu(int x, int y) {
        Organizm roslina = null; // roslina jest drugoplanowa jesli jest na tym samym polu co zwierze
        for (Organizm o : organizmy) {
            if (o.getX() == x && o.getY() == y && o.getAlive())
            {
                if(o instanceof Zwierze)
                    return o;
                else
                    roslina = o;
            }
        }

        for (Organizm o : noweOrganizmy) {
            if (o.getX() == x && o.getY() == y && o.getAlive()) {
                if(o instanceof Zwierze)
                    return o;
                else
                    roslina = o;
            }
        }

        return roslina;
    }

    //dodaje organizm do listy nowych organizmow
    public void dodajOrganizm(Organizm o) {
        noweOrganizmy.add(o);
    }

    private void usunMartwych() {
        for (int i = 0; i < organizmy.size(); i++)
        {
            if(!organizmy.get(i).getAlive())
            {
                organizmy.remove(i);
                i--;
            }
        }
    }

    //Sortuje organizmy wedlug pierwszenstwa do akcji
    private void sortujOrganizmy() {
        organizmy.sort((a,b)->{
            if(a.getInicjatywa() != b.getInicjatywa())
                return Integer.compare(a.getInicjatywa(), b.getInicjatywa());
            return Integer.compare(a.getWiek(), b.getWiek());
        });
    }

    public void setKlikniety(KeyEvent key) {
        this.klikniety = key.getKeyCode();
    }

    public int getKlikniety(){return klikniety;}

    public void dodajLog(String log) {
        winManager.dodajLog(log);
    }

    public ZapisaneDane getDane() {
        return new ZapisaneDane(organizmy, tura, klikniety, winManager.getRows(), winManager.getCols());
    }

    // Wczytuje Dane z jasona i nadpisuje nimi Swiat
    public void setDane(String dane) {
        JsonObject json = JsonParser.parseString(dane).getAsJsonObject();
        this.tura = json.get("tura").getAsInt();
        this.klikniety = json.get("klikniety").getAsInt();
        this.winManager.setRows(json.get("rows").getAsInt());
        this.winManager.setCols(json.get("cols").getAsInt());
        this.organizmy.clear();
        this.organizmy = organizmyFromJson(json.getAsJsonArray("organizmy"));
        this.noweOrganizmy = organizmyFromJson(json.getAsJsonArray("noweOrganizmy"));
        rysujSwiat();
    }

    // Tworzy liste organizmow za pomoca jsona
    public List<Organizm> organizmyFromJson(JsonArray organizmy) {
        List<Organizm> lista = new ArrayList<>();
        if(organizmy == null) return lista;
        for(int i = 0; i< organizmy.size(); i++)
        {
            JsonObject jorg = organizmy.get(i).getAsJsonObject();

            if(!jorg.has("znak")) continue;

            int x = jorg.get("x").getAsInt();
            int y = jorg.get("y").getAsInt();

            Organizm o = null;
            switch (jorg.get("znak").getAsString())
            {
                case "A": //Antylopa
                    o = new Antylopa(x,y,this);
                    break;
                case "Cz": //Czlowiek
                    o = new Czlowiek(x,y,this);
                    break;
                case "L" ://Lis
                    o = new Lis(x,y,this);
                    break;
                case "O" ://Owca
                    o = new Owca(x,y,this);
                    break;
                case "W" ://Wilk
                    o = new Wilk(x,y,this);
                    break;
                case "Z" ://Zolw
                    o = new Zolw(x,y,this);
                    break;
                case "BS": //Barszcz Sosonowskiego
                    o = new BarszczSosnowskiego(x,y,this);
                    break;
                case "G" ://Guarana
                    o = new Guarana(x,y,this);
                    break;
                case "M" ://Mlecz
                    o = new Mlecz(x,y,this);
                    break;
                case "T" ://Trawa
                    o = new Trawa(x,y,this);
                    break;
                case "WJ": //Wilcze Jagody
                    o = new WilczeJagody(x,y,this);
                    break;
            }

            if(o == null) continue;

            o.setAlive(jorg.get("isAlive").getAsBoolean());
            o.setSila(jorg.get("sila").getAsInt());
            o.setWiek(jorg.get("wiek").getAsInt());
            if(o instanceof Zwierze) {
                ((Zwierze) o).setPoprzedniX(jorg.get("poprzedniX").getAsInt());
                ((Zwierze) o).setPoprzedniY(jorg.get("poprzedniY").getAsInt());
            }
            lista.add(o);
        }
        return lista;
    }

    public void AutogenerujOrganizmy(int count) {
        Random rand = new Random();
        for (int i = 0; i<count;i++)
        {
            List<String> movelist = Arrays.asList(
                    "Antylopa", "Lis", "Owca", "Wilk", "Zolw", "Barszcz Sosnowskiego","Guarana","Mlecz","Trawa","Wilcze Jagody"
            );
            Collections.shuffle(movelist);

            winManager.dodajOrganizmKomboBox(rand.nextInt(winManager.getCols()),rand.nextInt(winManager.getRows()), movelist.get(0));
        }
    }

    public Tryb getTryb()
    {
        return tryb;
    }
}
