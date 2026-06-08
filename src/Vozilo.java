public class Vozilo {
    private String registracija;
    private String marka;
    private int godinaProizvodnje;

    public Vozilo(String marka, String registracija, int godinaProizvodnje) {
        if (godinaProizvodnje < 0){
            throw new NeispravniPodaciException("Provjerite godinu proizvodnje");
        } else {
            this.marka = marka;
            this.registracija = registracija;
            this.godinaProizvodnje = godinaProizvodnje;
        }
    }

    public void ucitajPodatke(int godinaProizvodnje, String marka, String registracija) {
        this.godinaProizvodnje = godinaProizvodnje;
        this.marka = marka;
        this.registracija = registracija;
    }

    public String getRegistracija() {
        return registracija;
    }

    public void setRegistracija(String registracija) {
        this.registracija = registracija;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public String prikaziPodatke(){
        return "Vozilo marke " + marka +  " ima registraciju " + registracija + " i godina proivodnje je " + godinaProizvodnje +".";
    }
}
