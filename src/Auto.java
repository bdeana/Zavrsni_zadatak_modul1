public class Auto extends Vozilo{
    private int brojVrata;

    public Auto(String marka, String registracija, int godinaProizvodnje, int brojVrata) {
        super(marka, registracija, godinaProizvodnje);
        if (brojVrata<=0){
            throw new NeispravniPodaciException("Provjerite broj vrata");
        } else {
            this.brojVrata = brojVrata;
        }
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) {
        this.brojVrata = brojVrata;
    }

    @Override
    public String prikaziPodatke(){
        return "Auto marke " + getMarka() +  " ima registraciju " + getRegistracija() + ", godina proivodnje je " + getGodinaProizvodnje() + ", broj vrata: " + brojVrata + ".";
    }
}
