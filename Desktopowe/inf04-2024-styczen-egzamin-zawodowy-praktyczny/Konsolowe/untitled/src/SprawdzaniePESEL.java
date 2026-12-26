import java.util.Scanner;

public class SprawdzaniePESEL {
    int[] pesel = {5, 5, 0, 3, 0, 1, 0, 1, 1, 9, 3};
    int[] wagi = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3};
    public static void main(String[] args){
        SprawdzaniePESEL obiekt = new SprawdzaniePESEL();
        Scanner sc = new Scanner(System.in);
        System.out.println("Proszę podać PESEL: ");
        String tekst = sc.nextLine();
        for (int i = 0; i < 11; i++) {
            obiekt.pesel[i] = tekst.charAt(i) - '0';
        }
        if(obiekt.sprawdzenePluci(obiekt.pesel) == 'K'){
            System.out.println("Kobieta");
        }else{
            System.out.println("Mężczyzna");
        }

        if(obiekt.peselCheck(obiekt.pesel)){
            System.out.println("Suma kontrolna jest zgodna");
        }else{
            System.out.println("Suma kontrolna jest niezgodna");
        }
    }
    public Boolean peselCheck(int[] pesel){
        int S = 0;
        int R;
        for (int i = 0; i < wagi.length; i++) {
            S += pesel[i]*wagi[i];
        }
        int M = S % 10;
        if(M == 0){
            R = 0;
        } else{
            R = 10 - M;
        }
        if(R == pesel[10]){
            return true;
        }else{
            return false;
        }
    }
    public char sprawdzenePluci(int[] pesel){
        if(pesel[9] % 2 == 0){
            return 'K';
        }else{
            return 'M';
        }

    }
}