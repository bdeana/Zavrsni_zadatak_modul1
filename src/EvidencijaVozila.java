import java.io.*;
import java.util.ArrayList;

public class EvidencijaVozila{

    public ArrayList<Vozilo> listaVozila = new ArrayList<>();



    public void dodajVozilo(Vozilo v){
          listaVozila.add(v);
    }
    public void ispisiVozila(){
        for (Vozilo v : listaVozila) {
            v.prikaziPodatke();

        }
    }
    public void spremiPodatkeUDatoteku(String datoteka) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(datoteka))) {

            for (Vozilo v : listaVozila) {
                bw.write(v.prikaziPodatke());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }


    public void ucitajPodatkeIzDatoteke(String datoteka) {

        try (BufferedReader br = new BufferedReader(new FileReader(datoteka))) {

            String red;

            while ((red = br.readLine()) != null) {

                String[] dijelovi = red.split("\\.");

                String podatak = dijelovi[0];
                System.out.println(podatak);
            }

        } catch (IOException e) {
            System.out.println("Greška pri učitavanju: " + e.getMessage());
        }
    }

}
