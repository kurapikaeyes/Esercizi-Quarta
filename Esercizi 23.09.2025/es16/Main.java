import java.util.ArrayList;
import java.util.Scanner;

//16. Chiedere all’utente di inserire un numero N positivo e due numeri float A e B. Successivamente
//far inserire N numeri float e contare quanti sono i valori inseriti compresi tra A e B
public class Main {
    public static void main(String[] args) {
        int N, cont = 0;
        float A, B, C, buffer;
        ArrayList<Float> valori_compresi = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci un numero positivo:");
        N = in.nextInt();
        if(N<=0)
            System.exit(1);

        System.out.println("Inserisci primo numero float:");
        A = in.nextFloat();
        System.out.println("Inserisci secondo numero float:");
        B = in.nextFloat();

        if(A>B){
            C = A;
            A = B;
            B = C;
        }

        for (int i = 0; i < N; i++) {
            System.out.println("Inserisci un numero float:");
            buffer = in.nextFloat();
            if(buffer >= A && buffer <= B){
                cont++;
                valori_compresi.add(buffer);
            }
        }

        if(cont>0){
            if(cont==1){
                System.out.println("C'e' " + cont + " numero compreso tra A e B:");
                System.out.println(valori_compresi.getFirst());
            }
            else{
                System.out.println("Ci sono " + cont + " numeri compresi tra A e B:");
                for(float i : valori_compresi){
                    System.out.print(i + " ");
                }
            }
        }
        else
            System.out.println("Non ci sono i numeri compresi tra A e B");
    }
}