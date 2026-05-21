package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Zwierze;
import Rosliny.Mlecz;
import Rosliny.Trawa;

import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

public class Lis extends Zwierze {
    public Lis(int x, int y, Swiat swiat)
    {
        super(3,7,"L", x, y, Color.RED, swiat);
    }

    @Override
    public void akcja() {
        // Lista losowych ruchów
        List<int[]> movelist = Arrays.asList(
                new int[]{1,1},   new int[]{1,0},  new int[]{1,-1},
                new int[]{-1,1},  new int[]{-1,0}, new int[]{-1,-1},
                new int[]{0,1},   new int[]{0,-1}
        );
        Collections.shuffle(movelist);

        // Sprawdzam czy po ruchu będzie kolizja z silniejszym, jeśli nie to się rusza
        for (int[] mv : movelist)
        {
            if(getX() + mv[0] < 0 || getX() + mv[0] > this.swiat.winManager.getCols())
                continue;
            if(getY() + mv[1] <0 || getY() + mv[1] > this.swiat.winManager.getRows())
                continue;

            Organizm o = swiat.organizmNaPolu(getX() + mv[0], getY() + mv[1]);
            if(o == null || o instanceof Trawa || o instanceof Mlecz || o.getSila() < getSila())
            {
                setX(getX() + mv[0]);
                setY(getY() + mv[1]);
                break;
            }
        }
        zwiekszWiek();
    }

    @Override
    public Lis Klon() {
        return new Lis(getX(), getY(), swiat);
    }
}
