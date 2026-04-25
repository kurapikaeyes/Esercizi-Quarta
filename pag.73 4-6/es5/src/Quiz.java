public class Quiz {
    private String titolo;
    private Domanda[] domande;
    private int numeroDomande;

    public Quiz(String titolo) {
        this.titolo = titolo;
        this.domande = new Domanda[100];
        this.numeroDomande = 0;
    }

    public Quiz(Quiz altro) {
        this.titolo = altro.titolo;
        this.domande = new Domanda[100];
        this.numeroDomande = altro.numeroDomande;
        for (int i = 0; i < numeroDomande; i++) {
            this.domande[i] = new Domanda(altro.domande[i]);
        }
    }

    public void add(Domanda d) {
        if (numeroDomande < 100) {
            domande[numeroDomande] = d;
            numeroDomande++;
        }
    }

    public int getQuanteDomande() {
        return numeroDomande;
    }

    public int getQuanteRisposte() {
        int count = 0;
        for (int i = 0; i < numeroDomande; i++) {
            if (domande[i].completata())
                count++;
        }
        return count;
    }

    public int[] getDomandeNonDate() {
        int count = 0;
        for (int i = 0; i < numeroDomande; i++)
            if (!domande[i].completata()) count++;

        int[] indici = new int[count];
        int j = 0;
        for (int i = 0; i < numeroDomande; i++)
            if (!domande[i].completata()) indici[j++] = i + 1;
        return indici;
    }

    public Domanda getDomanda(int indice) {
        if (indice < 1 || indice > numeroDomande)
            return null;
        return domande[indice - 1];
    }

    public int getTotale() {
        int tot = 0;
        for (int i = 0; i < numeroDomande; i++) {
            tot += domande[i].getValore();
        }
        return tot;
    }

    public int getPunteggio() {
        int punteggio = 0;
        for (int i = 0; i < numeroDomande; i++) {
            int p = domande[i].getPunteggio();
            if (p > 0)
                punteggio += p;
        }
        return punteggio;
    }

    @Override
    public String toString() {
        return "Quiz: " + titolo +
                "\nNumero domande: " + numeroDomande +
                "\nPunteggio totale: " + getTotale() + " punti";
    }
}