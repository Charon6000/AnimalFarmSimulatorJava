package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Zwierze;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Czlowiek extends Zwierze {
    private int dx, dy, niesmiertelnosc;
    private Color superColor, normalColor;

    public Czlowiek(int x, int y, Swiat swiat)
    {
        super(5,4,"Cz",x,y, Color.PINK, swiat);
        dx = dy = 0;
        niesmiertelnosc = -1;
        superColor = Color.WHITE;
        normalColor = Color.PINK;
    }

    @Override
    public void akcja() {

        inputSystem();
        Organizm o = swiat.organizmNaPolu(getX()+dx, getY()+dy);

        if(getX() + dx >=0 && getX() + dx < this.swiat.winManager.getCols() && getY() + dy >=0 && getY() + dy < this.swiat.winManager.getRows()) {
            setX(getX() + dx);
            setY(getY() + dy);

            if(o != null)
                o.kolizja(this);
        }
        niesmiertelnosc--;
        zwiekszWiek();

        if(umiejetnoscAktywna())
            setColor(superColor);
        else
            setColor(normalColor);
    }

    @Override
    public void kolizja(Organizm inny) {
        if(umiejetnoscAktywna()) {
            if(inny.getSila() > getSila())
                Ucieczka(inny);
            return;
        }
        super.kolizja(inny);
    }

    @Override
    public Zwierze Klon() {
        return null;
    }

    private void inputSystem()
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
            case KeyEvent.VK_E:
                WlaczUmiejetnosc();
            default:
                break;
        }
    }

    private boolean umiejetnoscAktywna()
    {
        return niesmiertelnosc>=0;
    }

    public void WlaczUmiejetnosc()
    {
        if(niesmiertelnosc < 0)
            niesmiertelnosc = 5;
    }

    private void Ucieczka(Organizm inny)
    {
        // Lista losowych ruchów
        List<int[]> movelist = Arrays.asList(
                new int[]{1,1},   new int[]{1,0},   new int[]{1,-1},
                new int[]{-1,1},  new int[]{-1,0},  new int[]{-1,-1},
                new int[]{0,1},   new int[]{0,-1}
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
}
