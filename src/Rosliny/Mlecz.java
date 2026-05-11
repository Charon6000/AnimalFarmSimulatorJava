package Rosliny;

import Manager.Swiat;
import Parent.Roslina;

import java.awt.*;
import java.util.Random;

public class Mlecz extends Roslina {
    public Mlecz(int x, int y, Swiat swiat)
    {
        super(0, "M", x, y, Color.pink, swiat);
    }

    @Override
    public Mlecz Klon() {
        return new Mlecz(getX(), getY(), swiat);
    }

    @Override
    public void akcja()
    {
        Random rand = new Random();
        for (int i =0; i<3;i++) {
            if (rand.nextInt(100) < getSzansaRozprzestrzenienia()) {
                Rozprzestrzen();
                break;
            }
        }
        zwiekszWiek();
    }
}
