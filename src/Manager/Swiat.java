package Manager;

import Parent.Organizm;
import Rosliny.BarszczSosnowskiego;
import Rosliny.Mlecz;
import Rosliny.Trawa;
import Rosliny.WilczeJagody;
import Zwierzeta.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class Swiat
{
    private List<Organizm> organizmy;
    private List<Organizm> noweOrganizmy;
    public WinManager winManager;
    private int klikniety;

    public Swiat(int rows, int cols)
    {
        this.organizmy = new ArrayList<Organizm>();
        this.noweOrganizmy = new ArrayList<Organizm>();
        winManager = new WinManager(rows, cols, this);
        dodajOrganizm(new Wilk(0,0, this));
        dodajOrganizm(new Wilk(5,5, this));
        dodajOrganizm(new Wilk(3,3, this));
        dodajOrganizm(new Trawa(22,20, this));
        dodajOrganizm(new Trawa(22,21, this));
        dodajOrganizm(new Trawa(22,22, this));
        dodajOrganizm(new Trawa(22,23, this));
        dodajOrganizm(new Antylopa(22,30, this));
        dodajOrganizm(new Antylopa(23,30, this));
        dodajOrganizm(new Antylopa(24,30, this));
        dodajOrganizm(new Antylopa(25,30, this));
        dodajOrganizm(new Czlowiek(40,40,this));
        wykonajTure();
    }

    public void wykonajTure()
    {
        sortujOrganizmy();
        for (Organizm o : organizmy) {
            if(o.getAlive()) o.akcja();
        }

        organizmy.addAll(noweOrganizmy);
        noweOrganizmy.clear();

        usunMartwych();
        rysujSwiat();
    }

    public void rysujSwiat()
    {
        // Opóźnienie odświeżania dla Swing, w przeciwnym wypadku mam exception error
        javax.swing.SwingUtilities.invokeLater(() -> {
            winManager.odswierzPanel();
        });
    }

    public Organizm organizmNaPolu(int x, int y)
    {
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

    private void usunMartwych()
    {
        for (int i = 0; i < organizmy.size(); i++)
        {
            if(!organizmy.get(i).getAlive())
            {
                organizmy.remove(i);
                i--;
            }
        }
    }

    private void sortujOrganizmy()
    {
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
}
