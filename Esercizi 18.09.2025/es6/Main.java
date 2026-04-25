import java.util.Scanner;

//6. Chiedere all’utente di inserire una variabile intera e poi stampare la variabile moltiplicata per
//100, divisa per 10 (divisione intera) e il resto della divisione della variabile per 3
public class Main {
    public static void main(String[] args) {
        int n;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero intero: ");
        n = in.nextInt();

        System.out.println("1) " + (n*100));
        System.out.println("2) " + (n/10));
        System.out.println("3) " + (n%3));
    }
}