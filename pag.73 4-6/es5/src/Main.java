import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Risposta[] risp1 = {
                new Risposta("Zurigo", false),
                new Risposta("Berna", true),
                new Risposta("Basilea", false),
                new Risposta("Ginevra", false)
        };
        Domanda d1 = new Domanda("Qual è la capitale della Svizzera?", risp1);
        d1.setValore(2);

        Risposta[] risp2 = {
                new Risposta("Parigi", true),
                new Risposta("Marsiglia", false),
                new Risposta("Lione", false),
                new Risposta("Tolosa", false)
        };
        Domanda d2 = new Domanda("Qual è la capitale della Francia?", risp2);
        d2.setValore(3);

        Quiz q = new Quiz("Le capitali europee");
        q.add(d1);
        q.add(d2);

        System.out.println(q);
        System.out.println("\n--- Somministrazione ---");

        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= q.getQuanteDomande(); i++) {
            Domanda d = q.getDomanda(i);
            System.out.println(d);
            System.out.print("Risposta (1-4): ");
            int scelta = sc.nextInt();
            boolean giusta = d.rispondi(scelta);
            System.out.println(giusta ? "Corretto!\n" : "Sbagliato.\n");
        }

        System.out.println("Hai risposto a " + q.getQuanteRisposte() + " domande.");
        System.out.println("Punteggio ottenuto: " + q.getPunteggio() + " su " + q.getTotale());
    }
}
