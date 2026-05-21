package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Tryb;
import Parent.Zwierze;
import Rosliny.Mlecz;
import Rosliny.Trawa;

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

    public void Ucieczka() {
        // Lista losowych ruchów
        List<int[]> movelist = Arrays.asList(
                new int[]{1,0}, new int[]{-1,1},  new int[]{-1,0},  new int[]{-1,-1}, new int[]{0,1},   new int[]{0,-1}
        );

        if(swiat.getTryb() == Tryb.Grid) // dla hexa 6scio sasiedztwo
        {
            movelist.add(new int[]{1,1});
            movelist.add(new int[]{1,-1});
        }

        Collections.shuffle(movelist);

        // Sprawdzam czy po ruchu będzie kolizja, jeśli nie to się rusza
        for (int[] mv : movelist)
        {
            if(getX() + mv[0] < 0 || getX() + mv[0] > this.swiat.winManager.getCols())
                continue;
            if(getY() + mv[1] <0 || getY() + mv[1] > this.swiat.winManager.getRows())
                continue;

            Organizm o = swiat.organizmNaPolu(getX() + mv[0], getY() + mv[1]);
            if(o == null || o instanceof Trawa || o instanceof Mlecz)
            {
                setX(getX() + mv[0]);
                setY(getY() + mv[1]);
                setAlive(true);
                return;
            }
        }
    }

    @Override
    public Antylopa Klon() {
        return new Antylopa(getX(), getY(), swiat);
    }

    public  boolean czyUcieka()
    {
        return new Random().nextInt(2) == 0;
    }

}
