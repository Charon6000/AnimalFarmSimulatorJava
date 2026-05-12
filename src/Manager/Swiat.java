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
        dodajOrganizm(new BarszczSosnowskiego(0,0, this));
        dodajOrganizm(new Owca(15,15, this));
        dodajOrganizm(new Lis(20,20, this));
        dodajOrganizm(new Zolw(22,20, this));
        dodajOrganizm(new Antylopa(22,30, this));
        dodajOrganizm(new Czlowiek(40,40,this));
        dodajOrganizm(new Trawa(5,0,this));
        dodajOrganizm(new Mlecz(10,10,this));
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
