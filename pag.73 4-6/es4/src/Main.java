public class Main {
    public static void main(String[] args) {
        ContoCorrente conto = new ContoCorrente("Mario", "Rossi", "IT12345");

        conto.eseguiOperazione(new Operazione("Stipendio", 1500, 2));
        conto.eseguiOperazione(new Operazione("Affitto", 700, 1));
        conto.eseguiOperazione(new Operazione("Auto nuova", 3000, 1)); // saldo insufficiente

        System.out.println(conto);
        System.out.println("\nTutte le operazioni:");
        for (int i = 0; i < 3; i++) {
            System.out.println(conto.getOperazione(i));
        }

        System.out.println("\nOperazioni non eseguite:");
        for (Operazione o : conto.getOperazioniNonEseguite()) {
            System.out.println(o);
        }

        System.out.println("\nOperazioni importanti (>1000€):");
        for (Operazione o : conto.getOperazioniImportanti()) {
            System.out.println(o);
        }
    }
}
