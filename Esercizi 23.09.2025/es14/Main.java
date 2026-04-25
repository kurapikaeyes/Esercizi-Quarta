import java.util.Scanner;

//14. Chiedere all’utente di inserire un numero N positivo e far inserire N numeri float e stampare
//la media
public class Main {
    public static void main(String[] args) {
        int N;
        float somma = 0;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero positivo:");
        N = in.nextInt();
        if(N<=0)
            System.exit(1);

        for (int i = 0; i < N; i++) {
            System.out.println("Inserisci un numero float:");
            somma += in.nextFloat();
        }

        System.out.println("La media e' " + (somma/N));
    }
}