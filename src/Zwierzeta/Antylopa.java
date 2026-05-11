package Zwierzeta;

import Manager.Swiat;
import Parent.Zwierze;

import java.awt.*;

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
    public Antylopa Klon() {
        return new Antylopa(getX(), getY(), swiat);
    }

}
