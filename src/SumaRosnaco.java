import java.util.Scanner;

/**
 * 1. Wzorując się na przykładzie 1 napisz program SumaRosnaco, z użyciem pętli
 * while(), który ustawi początkową wartość licznika na 0 i będzie go zwiększał do
 * maksymalnej sumowanej liczby (zamiast zmniejszać, jak to miało miejsce w
 * przykładzie 1).1. Wzorując się na przykładzie 1 napisz program SumaRosnaco, z użyciem pętli
 * while(), który ustawi początkową wartość licznika na 0 i będzie go zwiększał do
 * maksymalnej sumowanej liczby (zamiast zmniejszać, jak to miało miejsce w
 * przykładzie 1).
 */

public class SumaRosnaco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Wprowadź liczbę, której sumę policzymy: ");
        int n = sc.nextInt();
        int licznik = 0;
        int suma = 0;
        while(licznik <= n){
            suma += licznik;
            licznik++;
        }
        System.out.println("Suma liczb od 0 do " + n +" wynosi: " + suma );
        }
}