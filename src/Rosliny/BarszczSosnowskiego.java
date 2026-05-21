package Rosliny;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Roslina;
import Parent.Tryb;
import Parent.Zwierze;

import java.awt.*;

public class BarszczSosnowskiego extends Roslina {
    public BarszczSosnowskiego(int x, int y, Swiat swiat)
    {
        super(10, "BS", x, y, Color.RED, swiat);
    }

    @Override
    public void akcja() {
        super.akcja();
        zabijajSasiadow();
    }

    @Override
    public void kolizja(Organizm inny) {
        if(inny instanceof Zwierze)
            inny.setAlive(false);
        else
            super.kolizja(inny);
    }

    @Override
    public BarszczSosnowskiego Klon() {
        return new BarszczSosnowskiego(getX(), getY(), swiat);
    }

    private void zabijajSasiadow() {
        // Sprawdzam czy okolicy sa zwierzeta i je usuwam
        for (int dy = -1; dy <=1; dy++) {
            for (int dx = -1; dx <=1; dx++) {

                //pomijanie kolizji dla hexalow ze wzgledu na 6scio sosiedztwo
                if(dx == 1 && dy!= 0 && swiat.getTryb()== Tryb.Hexal) continue;

                Organizm o = swiat.organizmNaPolu(getX() + dx, getY() + dy);
                if (o instanceof Zwierze)
                    o.setAlive(false);
            }
        }
    }
}
