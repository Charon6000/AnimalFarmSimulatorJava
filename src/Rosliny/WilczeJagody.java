package Rosliny;

import Manager.Swiat;
import Parent.Roslina;

import java.awt.*;

public class WilczeJagody extends Roslina {
    public WilczeJagody(int x, int y, Swiat swiat)
    {
        super(99, "WJ", x, y, Color.MAGENTA, swiat);
    }

    @Override
    public WilczeJagody Klon() {
        return new WilczeJagody(getX(), getY(), swiat);
    }
}
