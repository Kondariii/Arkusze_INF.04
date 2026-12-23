import java.util.Scanner;

public class NajDzielnik {
    public static void main(String[] args){
        NajDzielnik obiekt = new NajDzielnik();
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        int dzielnik;
        do{
            System.out.println("Podaj pierwszą liczbę (dodatnią): ");
            a = sc.nextInt();
        }while (a <= 0);
        do{
            System.out.println("Podaj drugą liczbę (dodatnią): ");
            b = sc.nextInt();
        }while (b <= 0);
        dzielnik = obiekt.wspolnyDzielnik(a, b);
        System.out.println("NWD = " + dzielnik);
    }
    /**********************************************
     nazwa funkcji: wspolnyDzielnik
     opis funkcji: wyznacza największy wspólny dzielnik dwóch liczb algorytmem Euklidesa
     parametry: a - pierwsza liczba całkowita dodatnia
     b - druga liczba całkowita dodatnia
     zwracany typ i opis: int - największy wspólny dzielnik liczb a i b
     autor: MEEEEEE
     ***********************************************/
    public int wspolnyDzielnik(int a, int b){
        while(a != b){
            if(a > b){
                a = a - b;
            }else{
                b = b - a;
            }
        }
        return a;
    }
}