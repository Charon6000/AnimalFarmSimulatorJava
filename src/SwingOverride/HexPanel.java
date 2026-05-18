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
                double x = (col*hexRadius * Math.sqrt(3)); // razy pierw z 3 aby dopasowac do szerokosci ekranu

                if(row%2 == 1) // rysowanie tak aby miały 6 sasiadow
                    x += hexRadius * Math.sqrt(3) / 2.0;

                double y = row * hexRadius*1.2;          // razy 1.2 aby dopasowac do wysokosci ekranu

                Polygon hex = makeHex((int)x,(int)y);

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

                //rysowanie znaku

                if(o==null) continue;

                String text = o.getZnak();
                g2d.setColor(Color.BLACK);
                // cenmtorwanie napisu
                FontMetrics fm = g2d.getFontMetrics();
                int textW  = fm.stringWidth(text);
                int textH  = fm.getAscent();

                g2d.drawString(text, (int) (x - (double) textW /2), (int) (y+ (double) textH /2));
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
