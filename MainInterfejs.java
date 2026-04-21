public class MainInterfejs {

    public static void main(String[] args) {

        Pojazd auto = new Samochod("Toyota Corolla", 1800);
        Pojazd elektryk = new SamochodElektryczny("Tesla Model 3", 80);

        auto.wyswietlStatus();
        elektryk.wyswietlStatus();

        Silnikowy silnikowy = (Silnikowy) auto;
        silnikowy.uruchomSilnik();
        auto.jedz();
        auto.zatrzymajSie();

        Elektryczny el = (Elektryczny) elektryk;
        System.out.println("Poziom naładowania: " + el.getPoziomNaladowania() + "%");

        elektryk.jedz();
        elektryk.jedz();

        System.out.println("Poziom po jeździe: " + el.getPoziomNaladowania() + "%");

        el.naladujAkumulator();

        System.out.println("auto instanceof Pojazd: " + (auto instanceof Pojazd));
        System.out.println("auto instanceof Silnikowy: " + (auto instanceof Silnikowy));
        System.out.println("auto instanceof Elektryczny: " + (auto instanceof Elektryczny));
    }
}
