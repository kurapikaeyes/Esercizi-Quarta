public class Domanda {
    private String testo;
    private Risposta[] risposte;
    private int valore;
    private int rispostaUtente;

    public Domanda(String testo, Risposta[] risposte) {
        this.testo = testo;
        this.risposte = new Risposta[4];
        for (int i = 0; i < 4; i++) {
            this.risposte[i] = risposte[i];
        }
        this.valore = 1;
        this.rispostaUtente = 0;
    }

    public Domanda(Domanda altra) {
        this.testo = altra.testo;
        this.risposte = new Risposta[4];
        for (int i = 0; i < 4; i++) {
            this.risposte[i] = altra.risposte[i];
        }
        this.valore = altra.valore;
        this.rispostaUtente = 0;
    }

    public boolean rispondi(int scelta) {
        if (scelta < 1 || scelta > 4) return false;
        rispostaUtente = scelta;
        return risposte[scelta-1].isCorretta();
    }

    public void setValore(int valore) {
        if (valore >= 0)
            this.valore = valore;
    }

    public int getValore() {
        return valore;
    }

    public int getPunteggio() {
        if (rispostaUtente == 0)
            return -1;
        if (risposte[rispostaUtente - 1].isCorretta())
            return valore;
        else
            return 0;
    }

    public boolean completata() {
        return rispostaUtente != 0;
    }

    public String getRispostaCorretta() {
        for (int i = 0; i < 4; i++) {
            if (risposte[i].isCorretta())
                return risposte[i].getTesto();
        }
        return null;
    }

    public String getRispostaData() {
        if (rispostaUtente == 0)
            return null;
        return risposte[rispostaUtente - 1].getTesto();
    }

    @Override
    public String toString() {
        String s = testo + "\n";
        for (int i = 0; i < 4; i++) {
            s += (i + 1) + ") " + risposte[i].getTesto() + "\n";
        }
        return s;
    }
}
