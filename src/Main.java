import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        EvidencijaVozila e = new EvidencijaVozila();

        Auto a1 = new Auto("Renault", "os-111-aa", 2019, 5);
        Auto a2 = new Auto("Škoda", "pu-222-bb", 2016, 5);
        Auto a3 = new Auto("VW", "zg-333-cc", 2020, 3);

        Motocikl m1 = new Motocikl("Honda", "os-444-dd", 2017, "tip1");
        Motocikl m2 = new Motocikl("Yamaha", "pu-555-ee", 2026, "tip2");
        Motocikl m3 = new Motocikl("Ducati", "zg-666-ff", 2024, "tip3");

        e.dodajVozilo(a1);
        e.dodajVozilo(a2);
        e.dodajVozilo(a3);
        e.dodajVozilo(m1);
        e.dodajVozilo(m2);
        e.dodajVozilo(m3);

        e.spremiPodatkeUDatoteku("vozila.txt");
        e.ucitajPodatkeIzDatoteke("vozila.txt");


    }
}
