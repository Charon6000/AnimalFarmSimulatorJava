package Parent;

import Manager.Swiat;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public abstract class Roslina extends Organizm{

    int szansaRozprzestrzenienia = 20; // Szansa w procentach

    public Roslina(int sila, String znak, int x, int y, Color color, Swiat swiat)
    {
        super(sila, 0, znak, x, y, color, swiat);
    }

    @Override
    public void akcja()
    {
        Random rand = new Random();
        if(rand.nextInt(100)<szansaRozprzestrzenienia)
            Rozprzestrzen();

        zwiekszWiek();
    }

    @Override
    public void kolizja(Organizm inny){
        if(this == inny || !inny.getAlive()) return;

        if(inny.getSila() >= getSila())
            setAlive(false);
        else
            inny.setAlive(false);
    }

    public int getSzansaRozprzestrzenienia()
    {
        return szansaRozprzestrzenienia;
    }

    public void setSzansaRozprzestrzenienia(int szansaRozprzestrzenienia)
    {
        this.szansaRozprzestrzenienia = szansaRozprzestrzenienia;
    }

    protected void Rozprzestrzen()
    {
        // Lista losowych mozliwosci rozprzestrzenienia
        List<int[]> movelist = Arrays.asList(
                new int[]{1,1},   new int[]{1,0},  new int[]{1,-1},
                new int[]{-1,1},  new int[]{-1,0}, new int[]{-1,-1},
                new int[]{0,1},   new int[]{0,-1}
        );
        Collections.shuffle(movelist);

        // Sprawdzam czy na miejscu nie ma juz rosliny
        for (int[] mv : movelist)
        {
            if(getX() + mv[0] < 0 || getX() + mv[0] > this.swiat.winManager.getCols())
                continue;
            if(getY() + mv[1] <0 || getY() + mv[1] > this.swiat.winManager.getRows())
                continue;

            Organizm o = swiat.organizmNaPolu(getX() + mv[0], getY() + mv[1]);
            if(o==null || !o.getZnak().equals(getZnak()))
            {
                // Klonuje rosline w wolnym miejscu
                Roslina r = Klon();
                r.setX(getX() + mv[0]);
                r.setY(getY() + mv[1]);
                swiat.dodajOrganizm(r);
                break;
            }
        }
    }

    public abstract Roslina Klon();
}
