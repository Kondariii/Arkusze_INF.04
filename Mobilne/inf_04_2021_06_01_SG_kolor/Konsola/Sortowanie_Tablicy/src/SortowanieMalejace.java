import java.util.Scanner;

public class SortowanieMalejace {
    private int[] tablica = new int[10];

    public static void main(String[] args) {
        SortowanieMalejace program = new SortowanieMalejace();
        program.wczytajTablice();
        program.sortowanie();
        int najwiekszaLiczba = program.najLiczba();
        System.out.println("Największą liczbą jest: "+najwiekszaLiczba);
}
    private void wczytajTablice(){
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < tablica.length; i++){
            System.out.println("Podaj liczbę ("+(i+1)+" z "+tablica.length+"):");
            tablica[i] = sc.nextInt();
        }
}
    private void sortowanie(){
        for(int i = 0; i < tablica.length - 1; i++){
            int maxIndex = i;
            for(int j = i + 1; j < tablica.length; j++){
                if(tablica[j] > tablica[maxIndex]){
                    maxIndex = j;
                }
            }
            int temp = tablica[i];
            tablica[i] = tablica[maxIndex];
            tablica[maxIndex] = temp;
        }
        System.out.println("Posortowana tablica:");
        for(int i = 0; i < tablica.length; i++){
            System.out.println(tablica[i]+" ");
        }
    }
    /********************************************************
     * nazwa funkcji: sortowanie
     * parametry wejściowe: brak
     * wartość zwracana: brak (sortuje tablicę malejąco i wypisuje ją)
     * autor: TWÓJ_PESEL
     * ****************************************************/
    private int najLiczba(){
        int najwiekszaLiczba = tablica[0];
        for(int i = 0; i < tablica.length; i++){
            if(najwiekszaLiczba < tablica[i]){
                najwiekszaLiczba = tablica[i];
            }
        }

        return najwiekszaLiczba;
    }
    /********************************************************
     * nazwa funkcji: najLiczba
     * parametry wejściowe: brak
     * wartość zwracana: największa liczba w tablicy
     * autor: TWÓJ_PESEL
     * ****************************************************/

}


// Nie wiem czy program powinien wypisywać największąLiczbę czy tylko zwracać z metody.
// Selection Sort polega na założeniu, że element o indeksie i
// jest największy w nieposortowanej części tablicy.
// Następnie sprawdzamy kolejne elementy.
// Jeśli znajdziemy większy element, zapamiętujemy jego indeks,
// ale nie wykonujemy jeszcze zamiany.
// Po sprawdzeniu całej nieposortowanej części tablicy
// zamieniamy największy znaleziony element z elementem o indeksie i.
// Powtarzamy operację dla kolejnych indeksów.
