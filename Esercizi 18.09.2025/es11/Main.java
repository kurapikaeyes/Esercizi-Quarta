import java.util.Scanner;

//11. Chiedere all’utente di inserire due variabili double di valore compreso tra un miliardo e
//due miliardi e stamparle, successivamente stamparne la somma, la differenza e il prodotto,
//interpretando i risultati ottenuti
public class Main {
    public static void main(String[] args) {
        double a, b;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci due numeri double tra un miliardo (1000000000) e due miliardi (2000000000): ");
        a = in.nextDouble();
        if(a<1000000000 || a>2000000000) {
            System.err.println("Il numero non e' compreso nell'intervallo");
            System.exit(1);
        }
        b = in.nextDouble();
        if(b<1000000000 || b>2000000000) {
            System.err.println("Il numero non e' compreso nell'intervallo");
            System.exit(1);
        }

        System.out.println("Somma: " + (a+b));
        System.out.println("Differenza: " + (a-b));
        System.out.println("Prodotto: " + (a*b));
    }
}