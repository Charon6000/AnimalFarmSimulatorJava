package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Zwierze;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Czlowiek extends Zwierze {
    private int dx, dy;
    public Czlowiek(int x, int y, Swiat swiat)
    {
        super(5,4,"Cz",x,y, Color.PINK, swiat);
        dx = dy = 0;
    }

    @Override
    public void akcja() {

        setKierunek();
        Organizm o = swiat.organizmNaPolu(getX()+dx, getY()+dy);

        if(getX() + dx >0 && getX() + dx < this.swiat.winManager.getCols() && getY() + dy >0 && getY() + dy < this.swiat.winManager.getRows()) {
            setX(getX() + dx);
            setY(getY() + dy);

            if(o != null)
                o.kolizja(this);
        }
        zwiekszWiek();
    }

    @Override
    public Zwierze Klon() {
        return null;
    }

    private void setKierunek()
    {
        switch (swiat.getKlikniety())
        {
            case KeyEvent.VK_UP:
                dx = -1;
                dy = 0;
                break;
            case KeyEvent.VK_DOWN:
                dx = 1;
                dy = 0;
                break;
            case KeyEvent.VK_RIGHT:
                dx = 0;
                dy = 1;
                break;
            case KeyEvent.VK_LEFT:
                dx = 0;
                dy = -1;
                break;
            default:
                break;
        }
    }
}
