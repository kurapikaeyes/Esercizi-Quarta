import java.util.Scanner;

//5. Chiedere all’utente di inserire una variabile intera e poi stampare la variabile aumentata di 10
//unità, di 100 unità e di 1000 unità
public class Main {
    public static void main(String[] args) {
        int n;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero intero: ");
        n = in.nextInt();

        System.out.println("1) " + (n+10));
        System.out.println("2) " + (n+100));
        System.out.println("3) " + (n+1000));
    }
}