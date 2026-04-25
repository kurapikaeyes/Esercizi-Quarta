import java.util.Scanner;

//4. Chiedere all’utente di inserire una variabile intera, una float e una double e poi stamparle in
//ordine inverso di acquisizione
public class Main {
    public static void main(String[] args) {
        int variabileInt;
        float variabileFloat;
        double variabileDouble;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero intero: ");
        variabileInt = in.nextInt();

        System.out.println("Inserisci un numero reale: ");
        variabileFloat = in.nextFloat();

        System.out.println("Inserisci un numero double: ");
        variabileDouble = in.nextDouble();

        System.out.println("Double: " + variabileDouble);
        System.out.println("FLoat: " + variabileFloat);
        System.out.println("Int: " + variabileInt);
    }
}