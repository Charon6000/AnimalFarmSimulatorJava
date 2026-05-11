package Rosliny;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Roslina;

import java.awt.*;

public class Trawa extends Roslina {
    public Trawa(int x, int y, Swiat swiat)
    {
        super(0, "T", x, y, Color.GREEN, swiat);
    }

    @Override
    public Trawa Klon() {
        return new Trawa(getX(), getY(), swiat);
    }
}
