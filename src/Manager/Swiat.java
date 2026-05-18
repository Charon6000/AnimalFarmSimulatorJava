package Manager;

import Parent.Organizm;
import Parent.Tryb;
import Parent.ZapisaneDane;
import Parent.Zwierze;
import Rosliny.*;
import Zwierzeta.*;
import com.google.gson.*;

import java.awt.event.KeyEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public class Swiat
{
    private List<Organizm> organizmy;
    private List<Organizm> noweOrganizmy;
    public transient WinManager winManager;
    private int klikniety, tura;

    public Swiat(int rows, int cols, Tryb tryb) {
        this.organizmy = new ArrayList<Organizm>();
        this.noweOrganizmy = new ArrayList<Organizm>();
        winManager = new WinManager(rows, cols, this, tryb);
        this.tura = 1;
        dodajOrganizm(new Wilk(0,0, this));
        dodajOrganizm(new Wilk(5,5, this));
        dodajOrganizm(new Wilk(3,3, this));
        dodajOrganizm(new Mlecz(3,4, this));
        dodajOrganizm(new Guarana(3,5, this));
        dodajOrganizm(new Mlecz(22,20, this));
        dodajOrganizm(new Owca(22,21, this));
        dodajOrganizm(new Owca(22,22, this));
        dodajOrganizm(new Owca(25,30, this));
        dodajOrganizm(new Czlowiek(20,20,this));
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
        javax.swing.SwingUtilities.invokeLater(() -> {
            winManager.odswierzPanel();
        });
    }

    public Organizm organizmNaPolu(int x, int y) {
        for (Organizm o : organizmy) {
            if (o.getX() == x && o.getY() == y && o.getAlive())
                return o;
        }

        for (Organizm o : noweOrganizmy) {
            if (o.getX() == x && o.getY() == y && o.getAlive())
                return o;
        }

        return null;
    }

    public void dodajOrganizm(Organizm o)
    {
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

    private void sortujOrganizmy() {
        organizmy.sort((a,b)->{
            if(a.getInicjatywa() != b.getInicjatywa())
                return Integer.compare(a.getInicjatywa(), b.getInicjatywa());
            return Integer.compare(a.getWiek(), b.getWiek());
        });
    }

    public void setKlikniety(KeyEvent key)
    {
        this.klikniety = key.getKeyCode();
    }

    public int getKlikniety(){return klikniety;}

    public void dodajLog(String log) {
        winManager.dodajLog(log);
    }

    public ZapisaneDane getDane() {
        return new ZapisaneDane(organizmy, tura, klikniety, winManager.getRows(), winManager.getCols());
    }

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

    public List<Organizm> organizmyFromJson(JsonArray organizmy) {
        List<Organizm> lista = new ArrayList<Organizm>();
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
}
