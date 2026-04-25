import java.util.Scanner;

//3. Chiedere all’utente di inserire una variabile double e poi stamparla
public class Main {
    public static void main(String[] args) {
        double n;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero double: ");
        n = in.nextDouble();
        System.out.println("n = " + n);
    }
}