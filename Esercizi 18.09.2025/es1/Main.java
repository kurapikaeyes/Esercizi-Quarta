import java.util.Scanner;

//1. Chiedere all’utente di inserire una variabile intera e poi stamparla
public class Main {
    public static void main(String[] args) {
        int n;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero intero: ");
        n = in.nextInt();
        System.out.println("n = " + n);
    }
}