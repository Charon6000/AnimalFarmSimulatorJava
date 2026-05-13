package Parent;

import java.util.List;

public class ZapisaneDane {
    public List<Organizm> organizmy;
    public int tura, klikniety, rows, cols;

    public ZapisaneDane(List<Organizm> organizmy, int tura, int klikniety, int rows, int cols)
    {
        this.organizmy = organizmy;
        this.tura = tura;
        this.klikniety = klikniety;
        this.rows = rows;
        this.cols = cols;
    }
}
