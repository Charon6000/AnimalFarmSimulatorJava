package Parent;
import Manager.Swiat;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public abstract class Organizm
{
    private int sila, wiek;
    private final int inicjatywa;
    private int x, y;
    protected transient Swiat swiat;
    private transient Color color;
    private String znak;
    private boolean isAlive;

    protected Organizm(int sila, int inicjatywa, String znak,int x, int y, Color color, Swiat swiat) {
        wiek = 0;
        this.sila = sila;
        this.inicjatywa = inicjatywa;
        this.znak = znak;
        this.x = x;
        this.y = y;
        this.color = color;
        this.swiat = swiat;
        this.isAlive = true;
    }

    public abstract void akcja();

    public abstract void kolizja(Organizm inny);

    public JLabel rysuj() {
        JLabel komorka = new JLabel(znak, SwingConstants.CENTER);
        komorka.setOpaque(true);
        komorka.setBackground(color);
        return komorka;
    }

    public int getSila() {
        return sila;
    }

    public int getInicjatywa() {
        return inicjatywa;
    }

    public int getWiek() {
        return wiek;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean getAlive() {
        return isAlive;
    }

    public String getZnak(){
        return znak;
    }

    public Color getColor(){
        return color;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y= y;
    }

    public void setSila(int s) {
        this.sila= s;
    }

    public void setWiek(int w) {
        this.wiek= w;
    }

    public void setSwiat(Swiat swiat) {
        this.swiat= swiat;
    }

    public void zwiekszWiek() {
        wiek++;
    }

    public void zmniejszWiek() {
        wiek--;
    }

    public void zwiekszSile(int s) {
        sila+=s;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public void setColor(Color newColor){color=newColor;}

    public abstract Organizm Klon();

    protected abstract void Rozprzestrzen();


}
