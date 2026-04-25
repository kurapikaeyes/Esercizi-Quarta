import java.util.Scanner;

//2. Chiedere all’utente di inserire una variabile float e poi stamparla
public class Main {
    public static void main(String[] args) {
        float n;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero reale: ");
        n = in.nextFloat();
        System.out.println("n = " + n);
    }
}