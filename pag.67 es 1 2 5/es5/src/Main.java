import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LocalDate[] dati = new LocalDate[3];
        boolean trovate = false;

        for (int i = 0; i < dati.length; i++) {
            System.out.print("Inserisci la data " + (i + 1) + " (formato anno-mese-giorno): ");
            String dataInput = in.nextLine();
            dati[i] = LocalDate.parse(dataInput);
        }
        System.out.print("Inserisci il valore da cercare: ");
        int valore = in.nextInt();

        System.out.println("1 Filtra per giorno");
        System.out.println("2 Filtra per mese");
        System.out.println("3 Filtra per anno");

        int scelta = in.nextInt();
        switch (scelta) {
            case 1:
                for (LocalDate data : dati) {
                    if (data.getDayOfMonth() == valore) {
                        System.out.println(data);
                        trovate = true;
                    }
                }
                break;

            case 2:
                for (LocalDate data : dati) {
                    if (data.getMonthValue() == valore) {
                        System.out.println(data);
                        trovate = true;
                    }
                }
                break;

            case 3:
                for (LocalDate data : dati) {
                    if (data.getYear() == valore) {
                        System.out.println(data);
                        trovate = true;
                    }
                }
                break;
        }

        if (!trovate) {
            System.out.println("Nessun data trovata");
        }
    }
}