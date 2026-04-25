import java.util.Scanner;

//12. Chiedere all’utente di inserire un numero N positivo e un carattere C e stampare una serie
//composta dal carattere C ripetuto N volte, ma andando a capo ogni volta che vengono stampati
//5 caratteri C
public class Main {
    public static void main(String[] args) {
        int N;
        char C;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero positivo:");
        N = in.nextInt();
        if(N<=0)
            System.exit(1);

        System.out.println("Inserisci un carattere:");
        C = in.next().charAt(0);

        for (int i = 0; i < N; i++) {
            if(i%5==0 && i!=0){
                System.out.println();
            }
            System.out.print(C + " ");
        }
    }
}