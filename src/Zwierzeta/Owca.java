package Zwierzeta;

import Manager.Swiat;
import Parent.Zwierze;

import java.awt.*;

public class Owca extends Zwierze {
    public Owca(int x, int y, Swiat swiat)
    {
        super(4,4,"O", x,y, Color.lightGray, swiat);
    }

    @Override
    public Owca Klon() {
        return new Owca(getX(), getY(), swiat);
    }
}
