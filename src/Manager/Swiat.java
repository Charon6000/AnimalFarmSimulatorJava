package Manager;

import Parent.Organizm;
import Rosliny.BarszczSosnowskiego;
import Rosliny.Mlecz;
import Rosliny.Trawa;
import Rosliny.WilczeJagody;
import Zwierzeta.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Swiat
{
    private List<Organizm> organizmy;
    public WinManager winManager;

    public Swiat(int rows, int cols)
    {
        this.organizmy = new ArrayList<Organizm>();
        winManager = new WinManager(rows, cols, this);
        dodajOrganizm(new WilczeJagody(0,0, this));
        dodajOrganizm(new Owca(15,15, this));
        dodajOrganizm(new Lis(20,20, this));
        dodajOrganizm(new Zolw(22,20, this));
        dodajOrganizm(new Antylopa(22,30, this));
        dodajOrganizm(new BarszczSosnowskiego(40,40,this));
        dodajOrganizm(new Trawa(5,0,this));
        dodajOrganizm(new Mlecz(10,10,this));
        rysujSwiat();
    }

    public void wykonajTure()
    {
        usunMartwych();
        sortujOrganizmy();
        for (Organizm o : organizmy) {
            o.akcja();
        }
        sprawdzKolizje();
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
        for (Organizm o : organizmy)
        {
            if(o.getX()== x && o.getY() == y)
                return o;
        }
        return null;
    }

    public void dodajOrganizm(Organizm o)
    {
        javax.swing.SwingUtilities.invokeLater(() -> {
        organizmy.add(o);
        });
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

    private void sprawdzKolizje()
    {
        for(Organizm a : organizmy)
        {
            for(Organizm b : organizmy)
            {
                if(a == b) continue;
                if(a.getX() == b.getX() && a.getY() == b.getY())
                    b.kolizja(a);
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
}
