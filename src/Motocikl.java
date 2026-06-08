public class Motocikl extends Vozilo{
    private String tipMotora;

    public Motocikl(String marka, String registracija, int godinaProizvodnje, String tipMotora) {
        super(marka, registracija, godinaProizvodnje);
        if (tipMotora == null) {
            throw new NeispravniPodaciException("Provjerite tip motora");
        } else{
            this.tipMotora = tipMotora;
        }
    }

    public String getTipMotora() {
        return tipMotora;
    }

    public void setTipMotora(String tipMotora) {
        this.tipMotora = tipMotora;
    }
    @Override
        public String prikaziPodatke(){
            return "Motocikl marke " + getMarka() +  " ima registraciju " + getRegistracija() + ", godina proivodnje je " + getGodinaProizvodnje() + ", tip motora: " + tipMotora + ".";
        }
}
