import java.util.Random;
import java.util.Scanner;

public class Loteria {
    int[][] wynikiLoteri;

    public Loteria(int ileWylosowac){
        this.wynikiLoteri = new int[ileWylosowac][6];
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ile wygenerować losowań?");
        int ileWylosowac = sc.nextInt();
        Loteria obiekt = new Loteria(ileWylosowac);
        obiekt.wyswietlanie();
    }

    public void wypelnianie() {
        Random random = new Random();

        for (int i = 0; i < wynikiLoteri.length; i++) {
            for (int j = 0; j < wynikiLoteri[i].length; j++) {

                int liczba;
                boolean powtorzenie;

                do {
                    liczba = random.nextInt(49) + 1;
                    powtorzenie = false;

                    for (int k = 0; k < j; k++) {
                        if (wynikiLoteri[i][k] == liczba) {
                            powtorzenie = true;
                            break;
                        }
                    }

                } while (powtorzenie);

                wynikiLoteri[i][j] = liczba;
            }
        }
    }
    public void wyswietlanie(){
        wypelnianie();
        int[] zliczone = zliczanie();
        for (int i = 0; i < wynikiLoteri.length; i++) {
            System.out.print("Losowanie "+(i+1)+":");
            for (int j = 0; j < wynikiLoteri[i].length; j++) {
                System.out.print(" "+wynikiLoteri[i][j]+" ");
            }
            System.out.println();
        }
        for (int i = 0; i < zliczone.length; i++) {
            System.out.println("Wystąpienie liczby"+(i+1)+": "+zliczone[i]);
        }
    }
    /**********************************************
    nazwa funkcji: zliczanie
    opis funkcji: funkcja tworzy nową tablice wystąpień i przechodząc po wynikach losowania dodaje 1 jeśli liczba wystąpiła
    parametry: brak
    zwracany typ i opis: tablica liczb całkowitych - zwracamy tablice ilości wystąpień liczb z losowania
    autor: 213769420
    ***********************************************/
    public int[] zliczanie(){
        int[] wystapienia = new int[49];
        for (int i = 0; i < wynikiLoteri.length; i++) {
            for (int j = 0; j < wynikiLoteri[i].length; j++) {
                int liczba = wynikiLoteri[i][j];
                wystapienia[liczba-1]++;
            }
        }
        return wystapienia;
    }
}
