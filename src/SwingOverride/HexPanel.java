package SwingOverride;

import Manager.Swiat;
import Parent.Organizm;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class HexPanel extends JPanel {
    private int rows, cols, hexMargin = 3, hexRadius = 20;
    private Color defaultColor = Color.WHITE;
    Swiat swiat;
    public HexPanel(int rows, int cols, Swiat swiat)
    {
        this.rows = rows;
        this.cols = cols;
        this.swiat = swiat;
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics g2d = (Graphics2D)g;

        for (int row = 0; row < rows; row++)
        {
            for (int col = 0; col<cols;col++)
            {
                int x = (int)(col*hexRadius * Math.sqrt(3));
                int y = (int)(row * hexRadius*1.5);
                Polygon hex = makeHex(x,y);

                // rysowanie hexa gdy zwierze na polu
                Organizm o = swiat.organizmNaPolu(row, col);
                if(o != null)
                    g2d.setColor(o.getColor());
                else
                    g2d.setColor(defaultColor);
                g2d.fillPolygon(hex);

                //ramka
                g2d.setColor(Color.BLACK);
                g2d.drawPolygon(hex);

                //dodac rysowanie znaku

            }
        }

    }

    private Polygon makeHex(int x, int y)
    {
        Polygon pol =  new Polygon();

        int r = hexRadius;
        List<double[]> pkty = Arrays.asList(
                new double[]{0,1}, new double[]{1,0.5}, new double[]{1,-0.5},
                new double[]{0,-1}, new double[]{-1,-0.5},new double[]{-1,0.5}
        );
        for (int i = 0 ; i<6; i++)
        {
            int dx = (int)(x + (hexRadius-hexMargin) * pkty.get(i)[0]);
            int dy = (int)(y + (hexRadius-hexMargin) * pkty.get(i)[1]);
            pol.addPoint(dx,dy);
        }
        return pol;
    }

}
