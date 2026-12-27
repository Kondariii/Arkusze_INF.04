import java.util.Random;
import java.util.Scanner;

public class GraKosci {
    public static void main(String[] args){
        GraKosci obiekt = new GraKosci();
        Scanner scanner = new Scanner(System.in);
        char ponownie;
        int ileKosci = 0;
        do {
            while (ileKosci < 3 || ileKosci > 10) {
                System.out.println("Ile kostek chcesz rzucić? (3 - 10)");
                ileKosci = scanner.nextInt();
            }
            int[] tabKosci = obiekt.losowanie(ileKosci);
            for (int i = 0; i < tabKosci.length; i++) {
                System.out.println("Kostka " + (i + 1) + ": " + tabKosci[i]);
            }
            int punkty = obiekt.liczeniePunktow(tabKosci);
            System.out.println("Liczba uzyskanych punktów: " + punkty);
            System.out.println("Jeszcze raz? (t/n)");
            ponownie = scanner.next().charAt(0);
        }while(ponownie == 't');
    }
    /************************************************
    nazwa: losowanie
    opis: losuje pseudolosowe liczby do tablicy
    parametry: ileKosci - parametr określający ilość losowanych kości
    zwracany typ i opis: tablica liczb całkowitych "tabKosci" - zwraca tablicę wartości wylosowanych kości
    autor: 00001
    ************************************************/
    public int[] losowanie(int ileKosci){
        Random random = new Random();
        int[] tabKosci = new int[ileKosci];
        for (int i = 0; i < ileKosci; i++) {
            tabKosci[i] = random.nextInt(6)+1;
        }
        return tabKosci;
    }
    /************************************************
     nazwa: liczeniePunktow
     opis: zlicza punkty przechodząc po tablicy i sprawdzając powtórzenia
     parametry: tabKosci - tablica wartości wylosowanych kości
     zwracany typ i opis: liczba całkowita - uzyskana po sprawdzeniu liczba punktów
     autor: 00001
     ************************************************/
    public int liczeniePunktow(int[] tabKosci) {
        int punkty = 0;

        for (int i = 0; i < tabKosci.length; i++) {
            int sprawdzana = tabKosci[i];
            int ileTrafien = 0;

            for (int j = 0; j < tabKosci.length; j++) {
                if (sprawdzana == tabKosci[j]) {
                    ileTrafien++;
                }
            }

            if (ileTrafien >= 2) {
                punkty += sprawdzana;
            }
        }

        return punkty;
    }
}
