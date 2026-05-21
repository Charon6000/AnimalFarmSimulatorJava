package SwingOverride;

import Manager.Swiat;
import Parent.Organizm;
import Parent.Tryb;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class HexPanel extends JPanel {
    private final int rows, cols, hexMargin = 3, hexRadius = 20, panelMargin = 30;
    private final double yscale = 1.5, xscale = Math.sqrt(3);
    private final Color defaultColor = Color.WHITE;
    Swiat swiat;
    private final List<double[]> pktySzescianu;
    private final List<double[]> pktyKwadratu;
    Tryb tryb;

    public HexPanel(int rows, int cols, Swiat swiat, Tryb tryb)
    {
        this.rows = rows;
        this.cols = cols;
        this.swiat = swiat;
        this.tryb = tryb;

        this.pktyKwadratu = Arrays.asList(
                new double[]{1,1}, new double[]{1,-1},
                new double[]{-1,-1}, new double[]{-1,1}
        );

        this.pktySzescianu = Arrays.asList(
                new double[]{0,1}, new double[]{1,0.5}, new double[]{1,-0.5},
                new double[]{0,-1}, new double[]{-1,-0.5},new double[]{-1,0.5}
        );

        //ustawiam rozmiar planszy w tym okna
        int szerokosc = (int) (cols * hexRadius * xscale) + 50;
        int wysokosc = (int) (rows * hexRadius * yscale) + 50;

        this.setPreferredSize(new Dimension(szerokosc, wysokosc));
    }

    @Override
    protected void paintComponent(Graphics g) // kolorowanie odpowiednio do napodkanego organizmu
    {
        super.paintComponent(g);
        Graphics g2d = (Graphics2D)g;
        for (int row = 0; row < rows; row++)
        {
            for (int col = 0; col<cols;col++)
            {
                double x = (col*hexRadius * xscale); // razy pierw z 3 aby dopasowac do szerokosci ekranu

                if(row%2 == 1 && tryb== Tryb.Hexal) // rysowanie tak aby miały 6 sasiadow
                    x += hexRadius * xscale / 2.0;

                double y = row * hexRadius*yscale;          // razy yscale aby dopasowac do wysokosci ekranu
                x += panelMargin;
                y += panelMargin;
                Polygon hex = makeHex((int)x  ,(int)y);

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
                // centrowanie napisu
                FontMetrics fm = g2d.getFontMetrics();
                int textW  = fm.stringWidth(text);
                int textH  = fm.getAscent();

                g2d.drawString(text, (int) (x - (double) textW /2), (int) (y+ (double) textH /2));
            }
        }

    }

    private Polygon makeHex(int x, int y) {
        Polygon pol =  new Polygon();
        List<double[]> pkty = (tryb == Tryb.Hexal) ? pktySzescianu : pktyKwadratu;

        for (double[] doubles : pkty) {
            int dx = (int) (x + (hexRadius - hexMargin) * doubles[0]);
            int dy = (int) (y + (hexRadius - hexMargin) * doubles[1]);
            pol.addPoint(dx, dy);
        }
        return pol;
    }

    public int getPanelMargin()
    {
        return panelMargin;
    }

    public int getHexRadius()
    {
        return hexRadius;
    }

    public double getYScale(){
        return yscale;
    }

    public double getXScale(){
        return xscale;
    }

}
