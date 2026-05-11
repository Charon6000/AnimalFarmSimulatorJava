package Zwierzeta;

import Manager.Swiat;
import Parent.Zwierze;

import java.awt.*;

public class Wilk extends Zwierze {
    public Wilk(int x, int y, Swiat swiat)
    {
        super(9,5,"W",x,y, Color.BLACK, swiat);
    }

    @Override
    public Wilk Klon() {
        return new Wilk(getX(), getY(), swiat);
    }
}
