package Manager;

import Parent.Organizm;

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
    }

    public void wykonajTure()
    {
        for (Organizm o : organizmy)
            o.akcja();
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
