import java.util.Arrays;

public class SitoEratostenesa {

    private static final int GORNA_GRANICA = 100;
    private static final int NAJMNIEJSZA_LICZBA_PIERWSZA = 2;

    public static void main(String[] args) {
        // Indeks tablicy odpowiada liczbie; indeksy 0 i 1 nie są używane
        boolean[] czyPierwsza = new boolean[GORNA_GRANICA + 1];

        wypelnijSito(czyPierwsza);
        wyswietlLiczbyPierwsze(czyPierwsza);
    }

    private static void wypelnijSito(boolean[] czyPierwsza) {
        int gornaGranica = czyPierwsza.length - 1;
        Arrays.fill(czyPierwsza, true);

        // i * i <= n jest równoważne warunkowi i <= pierwiastek z n
        for (int i = NAJMNIEJSZA_LICZBA_PIERWSZA; i * i <= gornaGranica; i++) {
            if (czyPierwsza[i]) {
                for (int wielokrotnosc = 2 * i; wielokrotnosc <= gornaGranica; wielokrotnosc += i) {
                    czyPierwsza[wielokrotnosc] = false;
                }
            }
        }
    }

    private static void wyswietlLiczbyPierwsze(boolean[] czyPierwsza) {
        System.out.println("Liczby pierwsze z przedziału 2.." + (czyPierwsza.length - 1) + ":");

        String separator = "";
        for (int liczba = NAJMNIEJSZA_LICZBA_PIERWSZA; liczba < czyPierwsza.length; liczba++) {
            if (czyPierwsza[liczba]) {
                System.out.print(separator + liczba);
                separator = ", ";
            }
        }
        System.out.println();
    }
}
