package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Zwierze;

import java.awt.*;
import java.util.Random;

public class Zolw extends Zwierze {
    public Zolw(int x, int y, Swiat swiat)
    {
        super(2,1,"Z", x, y, Color.green, swiat);
    }

    @Override
    public void akcja()
    {
        Random rand = new Random();
        if(rand.nextInt(4) == 0)
            super.akcja();
        else
            zwiekszWiek();
    }

    @Override
    public Zolw Klon() {
        return new Zolw(getX(), getY(), swiat);
    }

    @Override
    public void kolizja(Organizm inny)
    {
        if(inny instanceof Zwierze && inny.getSila() < 5)
        {
            ((Zwierze) inny).WrocNaPoprzedniaPozycje();
            setAlive(true);
            return;
        }
        super.kolizja(inny);

    }

}
