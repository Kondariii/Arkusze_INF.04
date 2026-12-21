import java.util.Scanner;

public class Sortowanie {
    Scanner skaner = new Scanner(System.in);
    int[] tablica = new int[10];

    public static void main(String[] args) {
        Sortowanie sortowanie = new Sortowanie();
        sortowanie.wczytajTablice();
        sortowanie.sortujMalejaco();
        for (int liczba : sortowanie.tablica) {
            System.out.println(liczba);
        }
    }

    private void wczytajTablice() {
        for (int i = 0; i < tablica.length; i++) {
            System.out.println("Podaj liczbę (" + (i + 1) + " z " + tablica.length + "):");
            tablica[i] = skaner.nextInt();
        }
    }

    /********************************************************
     * nazwa funkcji: sortujMalejaco
     * parametry wejściowe: brak
     * wartość zwracana: brak (sortuje tablicę malejąco metodą przez wybieranie)
     * autor: <numer PESEL zdającego>
     * ****************************************************/
    public void sortujMalejaco() {
        for (int i = 0; i < tablica.length - 1; i++) {
            int najIndeks = i;
            for (int j = i + 1; j < tablica.length; j++) {
                if (tablica[najIndeks] < tablica[j]) {
                    najIndeks = j;
                }
            }
            int pomocnicza = tablica[i];
            tablica[i] = tablica[najIndeks];
            tablica[najIndeks] = pomocnicza;
        }
    }

    /********************************************************
     * nazwa funkcji: znajdzNajwieksza
     * parametry wejściowe: brak
     * wartość zwracana: największa liczba w tablicy
     * autor: <numer PESEL zdającego>
     * ****************************************************/
    private int znajdzNajwieksza() {
        int najwieksza = tablica[0];
        for (int i = 1; i < tablica.length; i++) {
            if (najwieksza < tablica[i]) {
                najwieksza = tablica[i];
            }
        }
        return najwieksza;
    }
}