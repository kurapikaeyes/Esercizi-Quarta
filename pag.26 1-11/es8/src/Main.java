import java.util.Scanner;

//8. Chiedere all’utente di inserire una variabile double e stamparla dopo averla divisa per mille
//miliardi
public class Main {
    public static void main(String[] args) {
        double n;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero double: ");
        n = in.nextDouble();

        //L = long
        System.out.println(n/1000000000000L);
    }
}