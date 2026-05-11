package Manager;

import Parent.Organizm;
import Zwierzeta.Lis;
import Zwierzeta.Owca;
import Zwierzeta.Wilk;
import Zwierzeta.Zolw;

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
        dodajOrganizm(new Wilk(0,0, this));
        dodajOrganizm(new Owca(15,15, this));
        dodajOrganizm(new Lis(20,20, this));
        dodajOrganizm(new Zolw(22,20, this));
        rysujSwiat();
    }

    public void wykonajTure()
    {
        for (Organizm o : organizmy)
            o.akcja();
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
        organizmy.add(o);
    }
}
