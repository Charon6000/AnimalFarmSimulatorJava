package Parent;

import Manager.Swiat;

import java.awt.*;

public abstract class Roslina extends Organizm{
    int szansaRozprzestrzenienia = 20;
    public Roslina(int sila, String znak, int x, int y, Color color, Swiat swiat)
    {
        super(sila, 0, znak, x, y, color, swiat);
    }

    public int getSzansaRozprzestrzenienia()
    {
        return szansaRozprzestrzenienia;
    }

    public void setSzansaRozprzestrzenienia(int szansaRozprzestrzenienia)
    {
        this.szansaRozprzestrzenienia = szansaRozprzestrzenienia;
    }
}
