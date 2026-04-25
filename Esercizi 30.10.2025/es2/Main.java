import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int giorno, mese, anno;
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci il giorno: ");
        giorno = in.nextInt();
        System.out.println("Inserisci il mese: ");
        mese = in.nextInt();
        System.out.println("Inserisci l'anno: ");
        anno = in.nextInt();

        LocalDate oggi = LocalDate.of(anno, mese, giorno);
        System.out.println("Oggi: " + oggi);
        System.out.println("Domani: " + oggi.plusDays(1));
        System.out.println("Tra un mese: " + oggi.plusMonths(1));
        System.out.println("Tra un anno: " + oggi.plusYears(1));
    }
}