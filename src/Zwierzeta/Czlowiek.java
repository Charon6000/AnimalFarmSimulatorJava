package Zwierzeta;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Tryb;
import Parent.Zwierze;
import Rosliny.Mlecz;
import Rosliny.Trawa;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Czlowiek extends Zwierze {
    private int dx, dy, niesmiertelnosc;
    private final Color superColor, normalColor;

    public Czlowiek(int x, int y, Swiat swiat) {
        super(5,4,"Cz",x,y, Color.PINK, swiat);
        dx = dy = 0;
        niesmiertelnosc = -1;
        superColor = Color.WHITE;
        normalColor = Color.YELLOW;
    }

    @Override
    public void akcja() {

        inputSystem();
        setPoprzedniX(getX());
        setPoprzedniY(getY());

        Organizm o = swiat.organizmNaPolu(getX()+dx, getY()+dy);

        if(getX() + dx >=0 && getX() + dx < this.swiat.winManager.getCols() && getY() + dy >=0 && getY() + dy < this.swiat.winManager.getRows()) {
            setX(getX() + dx);
            setY(getY() + dy);

            if(o != null) {
                if(o.getSila()<getSila() || !umiejetnoscAktywna())
                    this.kolizja(o);
                else
                    Ucieczka();
            }
        }
        niesmiertelnosc--;
        zwiekszWiek();

        if(umiejetnoscAktywna())
            setColor(superColor);
        else
            setColor(normalColor);
    }

    @Override
    public Zwierze Klon() {
        return null;
    }

    private void inputSystem() {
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

    public boolean umiejetnoscAktywna() {
        return niesmiertelnosc>0;
    }

    public void WlaczUmiejetnosc() {
        if(niesmiertelnosc <= -5) {
            niesmiertelnosc = 5;
            swiat.dodajLog("C wlacza umiejetnosc");
        }
    }

    public void Ucieczka() {
        // Lista losowych ruchów
        List<int[]> movelist = new ArrayList<>(Arrays.asList(
                new int[]{1,0}, new int[]{-1,1},  new int[]{-1,0},  new int[]{-1,-1}, new int[]{0,1},   new int[]{0,-1}
        ));
        if(swiat.getTryb() == Tryb.Grid) // dla hexa 6scio sasiedztwo
        {
            movelist.add(new int[]{1,1});
            movelist.add(new int[]{1,-1});
        }
        Collections.shuffle(movelist);

        // Sprawdzam czy po ruchu nie wyjdzie za ekran
        for (int[] mv : movelist)
        {
            if(getX() + mv[0] < 0 || getX() + mv[0] > this.swiat.winManager.getCols())
                continue;
            if(getY() + mv[1] <0 || getY() + mv[1] > this.swiat.winManager.getRows())
                return;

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
}
