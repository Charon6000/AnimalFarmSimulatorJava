package Parent;
import Manager.Swiat;
import java.awt.Color;
import java.nio.channels.WritableByteChannel;
import java.util.Random;

public abstract class Zwierze extends Organizm{
    protected int poprzedniX, poprzedniY;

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
        poprzedniX=getX();
        poprzedniY = getY();
        int x = (rand.nextInt(3)-1)*speed;
        int y = (rand.nextInt(3)-1)*speed;
        Organizm o = swiat.organizmNaPolu(getX()+x, getY()+y);

        if(getX() + x >0 && getX() + x < this.swiat.winManager.getCols() && getY() + y >0 && getY() + y < this.swiat.winManager.getRows()) {
            setX(getX() + x);
            setY(getY() + y);

            if(o != null)
                o.kolizja(this);
        }
        zwiekszWiek();
    }

    @Override
    public void kolizja(Organizm inny) {
        if(this == inny || !inny.getAlive()) return;

        if(inny.getZnak().equals(this.getZnak()))
        {
            Rozprzestrzen();
        }
        else if(inny.getSila() >= getSila())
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
}
