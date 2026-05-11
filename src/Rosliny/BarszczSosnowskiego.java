package Rosliny;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Roslina;
import Parent.Zwierze;

import java.awt.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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

    private void zabijajSasiadow()
    {
        // Lista losowych sasiadow
        List<int[]> movelist = Arrays.asList(
                new int[]{1,1},   new int[]{1,0},  new int[]{1,-1},
                new int[]{-1,1},  new int[]{-1,0}, new int[]{-1,-1},
                new int[]{0,1},   new int[]{0,-1}
        );

        // Sprawdzam czy okolicy sa zwierzeta
        for (int[] mv : movelist)
        {
            Organizm o = swiat.organizmNaPolu(getX() + mv[0], getY() + mv[1]);
            if(o instanceof Zwierze)
                o.setAlive(false);
        }
    }
}
