import java.util.Scanner;

//9. Chiedere all’utente di inserire una variabile float e una intera e stampare il prodotto tra le due
public class Main {
    public static void main(String[] args) {
        float f;
        int i;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero reale: ");
        f = in.nextFloat();

        System.out.println("Inserisci un numero intero: ");
        i = in.nextInt();

        System.out.println(f+i);
    }
}