import Manager.Swiat;
import Zwierzeta.Owca;
import Zwierzeta.Wilk;

public class Main {

    public static void main(String[] args)
    {
        Swiat swiat = new Swiat(50,50);
        swiat.dodajOrganizm(new Wilk(0,0, swiat));
        swiat.dodajOrganizm(new Owca(15,15, swiat));
        swiat.rysujSwiat();
    }
}