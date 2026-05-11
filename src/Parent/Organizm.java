package Parent;
import Manager.Swiat;

import javax.swing.*;
import java.awt.*;

public abstract class Organizm
{
    private int sila, inicjatywa;
    protected int wiek;
    private int x, y;
    protected Swiat swiat;
    private Color color;
    private String znak;

    protected Organizm(int sila, int inicjatywa, String znak,int x, int y, Color color, Swiat swiat)
    {
        wiek = 0;
        this.sila = sila;
        this.inicjatywa = inicjatywa;
        this.znak = znak;
        this.x = x;
        this.y = y;
        this.color = color;
        this.swiat = swiat;
    }

    public abstract void akcja();
    public abstract void kolizja(Organizm inny);

    public JLabel rysuj()
    {
        JLabel komorka = new JLabel(znak, SwingConstants.CENTER);
        komorka.setOpaque(true);
        komorka.setBackground(color);
        return komorka;
    }

    public int getSila()
    {
        return sila;
    }
    public int getInicjatywa()
    {
        return inicjatywa;
    }
    public int getWiek()
    {
        return wiek;
    }
    public int getX()
    {
        return x;
    }
    public int getY()
    {
        return y;
    }
    public String getZnak(){return znak;}
    public Color getColor(){return color;}

    public void setX(int x)
    {
        this.x = x;
    }
    public void setY(int y)
    {
        this.y= y;
    }
    public void zwiekszWiek()
    {
        wiek++;
    }

}
