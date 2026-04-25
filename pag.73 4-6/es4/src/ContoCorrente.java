public class ContoCorrente {
    private String nome;
    private String cognome;
    private String codice;
    private double saldo;
    private Operazione[] operazioni;
    private int numeroOperazioni;

    public ContoCorrente(String nome, String cognome, String codice) {
        this.nome = nome;
        this.cognome = cognome;
        this.codice = codice;
        this.saldo = 0.0;
        this.operazioni = new Operazione[100];
        this.numeroOperazioni = 0;
    }

    public void eseguiOperazione(Operazione op) {
        if (numeroOperazioni < operazioni.length) {
            if (op.isPrelievo()) {
                if (saldo >= op.getImporto()) {
                    saldo -= op.getImporto();
                    op.setEseguita(true);
                } else {
                    op.setEseguita(false);
                }
            } else {
                saldo += op.getImporto();
                op.setEseguita(true);
            }
            operazioni[numeroOperazioni] = op;
            numeroOperazioni++;
        }
    }

    public double getSaldo() { return saldo; }
    public String getCodice() { return codice; }
    public String getNominativo() { return nome + " " + cognome; }

    public Operazione getOperazione(int indice) {
        if (indice >= 0 && indice < numeroOperazioni) return operazioni[indice];
        return null;
    }

    public int getNumeroOperazioni() {
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++) {
            if (operazioni[i].isEseguita()) count++;
        }
        return count;
    }

    public Operazione[] getPrelievi() {
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isPrelievo() && operazioni[i].isEseguita()) count++;

        Operazione[] prelievi = new Operazione[count];
        int j = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isPrelievo() && operazioni[i].isEseguita())
                prelievi[j++] = operazioni[i];
        return prelievi;
    }

    public Operazione[] getDepositi() {
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isDeposito() && operazioni[i].isEseguita()) count++;

        Operazione[] depositi = new Operazione[count];
        int j = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isDeposito() && operazioni[i].isEseguita())
                depositi[j++] = operazioni[i];
        return depositi;
    }

    public Operazione[] getOperazioniImportanti() {
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isEseguita() && operazioni[i].getImporto() > 1000)
                count++;

        Operazione[] importanti = new Operazione[count];
        int j = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isEseguita() && operazioni[i].getImporto() > 1000)
                importanti[j++] = operazioni[i];
        return importanti;
    }

    public Operazione[] getOperazioniNonEseguite() {
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (!operazioni[i].isEseguita()) count++;

        Operazione[] nonEseguite = new Operazione[count];
        int j = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (!operazioni[i].isEseguita()) nonEseguite[j++] = operazioni[i];
        return nonEseguite;
    }

    public Operazione[] getOperazioniMese(int mese) {
        if (mese < 1 || mese > 12) return new Operazione[0];
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isEseguita() &&
                    operazioni[i].getData().getMonthValue() == mese) count++;

        Operazione[] meseOps = new Operazione[count];
        int j = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isEseguita() &&
                    operazioni[i].getData().getMonthValue() == mese)
                meseOps[j++] = operazioni[i];
        return meseOps;
    }

    public Operazione[] getOperazioniAnno(int anno) {
        int count = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isEseguita() &&
                    operazioni[i].getData().getYear() == anno) count++;

        Operazione[] annoOps = new Operazione[count];
        int j = 0;
        for (int i = 0; i < numeroOperazioni; i++)
            if (operazioni[i].isEseguita() &&
                    operazioni[i].getData().getYear() == anno)
                annoOps[j++] = operazioni[i];
        return annoOps;
    }

    @Override
    public String toString() {
        return "ContoCorrente di " + getNominativo() +
                " (" + codice + "), saldo: " + String.format("%.2f", saldo) +
                " €, operazioni eseguite: " + getNumeroOperazioni();
    }
}
