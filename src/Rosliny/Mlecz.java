package Rosliny;

import Manager.Swiat;
import Parent.Roslina;

import java.awt.*;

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
        super.akcja();
        super.akcja();
        super.akcja();
        wiek-=2;
    }
}
