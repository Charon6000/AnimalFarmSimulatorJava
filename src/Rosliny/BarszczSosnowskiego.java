package Rosliny;

import Manager.Swiat;
import Parent.Roslina;

import java.awt.*;

public class BarszczSosnowskiego extends Roslina {
    public BarszczSosnowskiego(int x, int y, Swiat swiat)
    {
        super(10, "BS", x, y, Color.RED, swiat);
    }

    @Override
    public BarszczSosnowskiego Klon() {
        return new BarszczSosnowskiego(getX(), getY(), swiat);
    }
}
