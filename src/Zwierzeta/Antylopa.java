package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Zwierze;

import java.awt.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.List;

public class Antylopa extends Zwierze {
    public Antylopa(int x, int y, Swiat swiat)
    {
        super(4,4,"A", x, y, Color.YELLOW, swiat);
    }

    @Override
    public void akcja()
    {
        akcja(2);
    }

    @Override
    public void kolizja(Organizm inny) {
        Random rand = new Random();
        if(rand.nextInt(2) == 0)
        {
            Ucieczka(inny);
            return;
        }
        super.kolizja(inny);
    }

    private void Ucieczka(Organizm inny)
    {
        // Lista losowych ruchów
        List<int[]> movelist = Arrays.asList(
                new int[]{1,2},   new int[]{1,1},   new int[]{1,0},   new int[]{1,-1},   new int[]{1,-2},
                new int[]{-1,2},  new int[]{-1,1},  new int[]{-1,0},  new int[]{-1,-1},  new int[]{-1,-2},
                new int[]{0,2},   new int[]{0,1},   new int[]{0,-1},  new int[]{0,-2},
                new int[]{2,2},   new int[]{2,1},   new int[]{2,0},   new int[]{2,-1},   new int[]{2,-2},
                new int[]{-2,2},  new int[]{-2,1},  new int[]{-2,0},  new int[]{-2,-1},  new int[]{-2,-2}
        );
        Collections.shuffle(movelist);

        // Sprawdzam czy po ruchu będzie kolizja, jeśli nie to się rusza
        for (int[] mv : movelist)
        {
            if(getX() + mv[0] < 0 || getX() + mv[0] > this.swiat.winManager.getCols())
                continue;
            if(getY() + mv[1] <0 || getY() + mv[1] > this.swiat.winManager.getRows())
                continue;

            Organizm o = swiat.organizmNaPolu(getX() + mv[0], getY() + mv[1]);
            if(o == null)
            {
                setX(getX() + mv[0]);
                setY(getY() + mv[1]);
                setAlive(true);
                return;
            }
        }
        super.kolizja(inny);
    }

    @Override
    public Antylopa Klon() {
        return new Antylopa(getX(), getY(), swiat);
    }

}
