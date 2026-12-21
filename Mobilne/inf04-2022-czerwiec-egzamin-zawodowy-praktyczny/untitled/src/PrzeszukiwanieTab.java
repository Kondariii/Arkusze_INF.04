import java.util.Random;
import java.util.Scanner;

public class PrzeszukiwanieTab {
    int[] tablica = new int[51];

    public static void main(String[] args) {
        PrzeszukiwanieTab program = new PrzeszukiwanieTab();
        program.wypelnianie();
        int index = program.wyszukiwanie();
        System.out.print("Tablica 50 pseudolosowych elementów od 1 do 100: ");
        for (int i = 0; i < program.tablica.length - 1; i++) {
            System.out.print(program.tablica[i] + ", ");
        }
        System.out.println();
        if (index == -1) {
            System.out.println("Nie odnaleziono Twojej liczby.");
        } else {
            System.out.println("Odnaleziono Twoją liczbę pod indeksem: " + index);
        }
    }

    public void wypelnianie() {
        Random generator = new Random();
        for (int i = 0; i < tablica.length - 1; i++) {
            tablica[i] = generator.nextInt(100) + 1;
        }
    }
    /************************************************************
     * nazwa funkcji: wyszukiwanie
     * argumenty: brak
     * typ zwracany: int, indeks odnalezionego elementu
     *              lub -1, jeśli element nie został znaleziony
     * informacje: Wyszukiwanie elementu metodą liniową
     *             z wykorzystaniem wartownika.
     * autor: TWÓJ NUMER ZDAJĄCEGO
     ************************************************************/
    public int wyszukiwanie() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Jaką liczbę chcesz wyszukać (1-100)?: ");
        int szukana = scanner.nextInt();
        scanner.close();
        tablica[tablica.length - 1] = szukana;
        int i = 0;
        while (szukana != tablica[i]) {
            i++;
        }
        if (i == tablica.length - 1) {
            return -1;
        }
        return i;
    }
}