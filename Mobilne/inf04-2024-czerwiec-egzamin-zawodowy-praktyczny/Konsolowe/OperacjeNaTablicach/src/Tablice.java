import java.util.Random;

public class Tablice {
    private final int[] liczby;
    private final int rozmiarTablicy;

    public Tablice(int rozmiarTablicy) {
        this.rozmiarTablicy = rozmiarTablicy;
        this.liczby = new int[this.rozmiarTablicy];
        Random random = new Random();
        for (int i = 0; i < this.rozmiarTablicy; i++) {
            liczby[i] = random.nextInt(1000) + 1;
        }
    }

    public void wyswietlanie() {
        for (int i = 0; i < rozmiarTablicy; i++) {
            System.out.println(i + ": " + liczby[i]);
        }
    }

    /**********************************************
     nazwa metody:          szukanieWystapienia
     opis metody:           szuka pierwszego wystąpienia wartości w tablicy
     parametry:             szukana - wartość do znalezienia
     zwracany typ i opis:   int - indeks elementu lub -1, gdy go nie ma
     autor:                 <numer zdającego>
     **********************************************/
    public int szukanieWystapienia(int szukana) {
        for (int i = 0; i < rozmiarTablicy; i++) {
            if (liczby[i] == szukana) {
                return i;
            }
        }
        return -1;
    }

    public int nieparzyste() {
        int iloscNieparzystych = 0;
        System.out.println("Liczby nieparzyste: ");
        for (int i = 0; i < rozmiarTablicy; i++) {
            if (liczby[i] % 2 != 0) {
                iloscNieparzystych++;
                System.out.println(liczby[i]);
            }
        }
        return iloscNieparzystych;
    }

    public float sredniaArytmetyczna() {
        int suma = 0;
        for (int i = 0; i < rozmiarTablicy; i++) {
            suma += liczby[i];
        }
        return (float) suma / rozmiarTablicy;
    }

    public static void main(String[] args) {
        Tablice obiekt = new Tablice(100);
        obiekt.wyswietlanie();

        int indeks = obiekt.szukanieWystapienia(20);
        if (indeks != -1) {
            System.out.println("Szukana wartość ma indeks: " + indeks);
        }

        int ileNieparzystych = obiekt.nieparzyste();
        System.out.println("Liczb nieparzystych jest: " + ileNieparzystych);

        float srednia = obiekt.sredniaArytmetyczna();
        System.out.println("Średnia arytmetyczna to: " + srednia);
    }
}