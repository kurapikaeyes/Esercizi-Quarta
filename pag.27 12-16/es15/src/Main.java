import java.util.Scanner;

//15. Chiedere all’utente di inserire un numero N positivo e far inserire N numeri float e stampare
//la media solo dei numeri maggiori di 100
public class Main {
    public static void main(String[] args) {
        int N, cont = 0;
        float somma = 0, buffer;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero positivo:");
        N = in.nextInt();
        if(N<=0)
            System.exit(1);

        for (int i = 0; i < N; i++) {
            System.out.println("Inserisci un numero float:");
            buffer = in.nextFloat();
            if(buffer > 100) {
                somma += buffer;
                cont++;
            }
        }

        System.out.println("La media e' " + (somma/cont));
    }
}