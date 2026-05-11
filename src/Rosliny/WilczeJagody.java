package Rosliny;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Roslina;
import Parent.Zwierze;

import java.awt.*;

public class WilczeJagody extends Roslina {
    public WilczeJagody(int x, int y, Swiat swiat)
    {
        super(99, "WJ", x, y, Color.MAGENTA, swiat);
    }

    @Override
    public void kolizja(Organizm inny) {
        if(inny instanceof Zwierze)
            inny.setAlive(false);
        else
            super.kolizja(inny);
    }

    @Override
    public WilczeJagody Klon() {
        return new WilczeJagody(getX(), getY(), swiat);
    }
}
