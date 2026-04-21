public interface Pojazd {

    // Metody — każda klasa MUSI je zaimplementować
    void jedz();
    void zatrzymajSie();
    String getNazwa();

    // Metoda domyślna (ma już implementację)
    default void wyswietlStatus() {
        System.out.println("Pojazd: " + getNazwa() + " jest gotowy do jazdy.");
    }
}
