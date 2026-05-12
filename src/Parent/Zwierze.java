package Parent;
import Manager.Swiat;
import Rosliny.BarszczSosnowskiego;
import Rosliny.Guarana;
import Rosliny.WilczeJagody;
import Zwierzeta.Antylopa;
import Zwierzeta.Czlowiek;
import Zwierzeta.Zolw;

import java.awt.Color;
import java.util.Random;

public abstract class Zwierze extends Organizm{
    private int poprzedniX, poprzedniY;

    public Zwierze(int sila, int inicjatywa, String znak, int x, int y, Color color, Swiat swiat) {
        super(sila, inicjatywa, znak, x, y, color, swiat);
    }

    @Override
    public void akcja()
    {
        akcja(1);
    }

    public void akcja(int speed) {
        Random rand = new Random();
        poprzedniX= getX();
        poprzedniY = getY();
        int dx = getX() + (rand.nextInt(3)-1) * speed;
        int dy = getY() + (rand.nextInt(3)-1) * speed;
        Organizm o = swiat.organizmNaPolu(dx, dy);

        if(dx >0 && dx < this.swiat.winManager.getCols() && dy >0 && dy < this.swiat.winManager.getRows()) {
            setX(dx);
            setY(dy);

            if(o != null) {
                if (o.getSila() < getSila())
                    o.kolizja(this);
                else
                    this.kolizja(o);
            }
        }
        zwiekszWiek();
    }

    @Override
    public void kolizja(Organizm inny) {
        if(this == inny || !inny.getAlive()) return;

        if(inny.getZnak().equals(this.getZnak()))
        {
            Rozprzestrzen();
            return;
        }

        if(inny instanceof Zolw)
        {
            if(((Zolw) inny).czyOdbija(this)) {
                WrocNaPoprzedniaPozycje();
                return;
            }
        } else if (inny instanceof Czlowiek) {
            if(((Czlowiek) inny).umiejetnoscAktywna() && getSila() > inny.getSila())
            {
                ((Czlowiek) inny).Ucieczka(this);
                return;
            }
        } else if (inny instanceof Antylopa) {
            if(((Antylopa) inny).czyUcieka())
            {
                ((Antylopa) inny).Ucieczka(this);
                return;
            }
        } else if (inny instanceof Guarana) {
            zwiekszSile(3);
            inny.setAlive(false);
            return;
        } else if (inny instanceof WilczeJagody || inny instanceof BarszczSosnowskiego) {
            this.setAlive(false);
            inny.setAlive(false);
        }

        if(inny.getSila() >= getSila())
            setAlive(false);
        else
            inny.setAlive(false);
    }

    public abstract Zwierze Klon();

    public void WrocNaPoprzedniaPozycje() {
        setX(poprzedniX);
        setY(poprzedniY);
    }

    @Override
    protected void Rozprzestrzen() {
        Random rand = new Random();
        int dx = getX() + rand.nextInt(3)-1;
        int dy = getY() + rand.nextInt(3)-1;
        Organizm o = swiat.organizmNaPolu(dx,dy);
        if(o== null || !o.getAlive()) {
            Zwierze klon = Klon();
            klon.setX(dx);
            klon.setY(dy);
            swiat.dodajOrganizm(klon);
        }
        WrocNaPoprzedniaPozycje();
    }

    public int getPoprzedniX() {
        return poprzedniX;
    }

    public int getPoprzedniY() {
        return poprzedniY;
    }

    public void setPoprzedniX(int poprzedniX) {
        this.poprzedniX = poprzedniX;
    }

    public void setPoprzedniY(int poprzedniY) {
        this.poprzedniY = poprzedniY;
    }
}
