package Rosliny;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Roslina;
import Parent.Zwierze;

import java.awt.*;

public class Guarana extends Roslina {
    public Guarana(int x, int y, Swiat swiat)
    {
        super(0, "G", x, y, Color.blue, swiat);
    }

    @Override
    public void kolizja(Organizm inny) {
        if(inny instanceof Zwierze) {
            inny.zwiekszSile(3);
            setAlive(false);
        }
        else
            super.kolizja(inny);
    }

    @Override
    public Guarana Klon() {
        return new Guarana(getX(), getY(), swiat);
    }
}
