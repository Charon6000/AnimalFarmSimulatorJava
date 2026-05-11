package Rosliny;

import Manager.Swiat;
import Parent.Roslina;

import java.awt.*;

public class Guarana extends Roslina {
    public Guarana(int x, int y, Swiat swiat)
    {
        super(0, "G", x, y, Color.blue, swiat);
    }

    @Override
    public Guarana Klon() {
        return new Guarana(getX(), getY(), swiat);
    }
}
