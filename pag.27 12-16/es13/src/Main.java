import java.util.Scanner;

//13. Chiedere all’utente di inserire due numeri N e M positivi e stampare N righe composte da M
//caratteri ‘x’ ognuna
public class Main {
    public static void main(String[] args) {
        int N, M;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci primo numero positivo:");
        N = in.nextInt();
        if(N<=0)
            System.exit(1);
        System.out.println("Inserisci secondo numero positivo:");
        M = in.nextInt();
        if(M<=0)
            System.exit(1);

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                System.out.print('x');
            }
            System.out.println();
        }
    }
}