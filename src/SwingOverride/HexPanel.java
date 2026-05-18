package SwingOverride;

import Manager.Swiat;

import javax.swing.*;

public class HexPanel extends JPanel {
    int rows, cols;
    Swiat swiat;
    public HexPanel(int rows, int cols, Swiat swiat)
    {
        this.rows = rows;
        this.cols = cols;
        this.swiat = swiat;
    }

}
