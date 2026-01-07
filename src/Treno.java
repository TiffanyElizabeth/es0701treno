import java.util.LinkedList;

public class Treno {
    private String nome;
    private double pesoTotale;
    private LinkedList<Vagone> vagoni;

    // constructor
    public Treno(String nome) {
        this.nome = nome;
        this.vagoni = new LinkedList<>();
    }

    // getters and setters
    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPesoTotale() {
        return this.pesoTotale;
    }

    public void setPesoTotale(double pesoTotale) {
        this.pesoTotale = pesoTotale;
    }

    public LinkedList<Vagone> getVagoni() {
        return this.vagoni;
    }

    public void setVagoni(LinkedList<Vagone> vagoni) {
        this.vagoni = vagoni;
    }

    private int contaMotrici() {
        int count = 0;
        for (Vagone v : vagoni) {
            if (v instanceof Motrice)
                count++;
        }
        return count;
    }

    private int inizioZonaCentrale() {
        return (vagoni.size() > 0 && vagoni.getFirst() instanceof Motrice) ? 1 : 0;
    }

    private int fineZonaCentrale() {
        return (vagoni.size() > 0 && vagoni.getLast() instanceof Motrice)
                ? vagoni.size() - 1
                : vagoni.size();
    }

    // add Carriage
    public void aggiungiVagone(Vagone vagone)
            throws TroppeMotriciException, TroppiRistorantiException {

        if (vagone instanceof Motrice) {
            if (contaMotrici() >= 2) {
                throw new TroppeMotriciException(
                        "Errore: non possono essere più di 2 motrici presenti nel treno");
            }
            vagoni.add(vagone);

        } else if (vagone instanceof Ristorante) {
            aggiungiRistorante((Ristorante) vagone);

        } else {
            vagoni.add(vagone);
        }

        normalizzaMotrici();
        calcolaPesoTotale();
    }

    // addMotrice
    public void aggiungiMotrice(Motrice motrice) throws TroppeMotriciException {
        int numeroMotrici = 0;
        for (Vagone v : vagoni) {
            if (v instanceof Motrice) {
                numeroMotrici++;
            }
        }

        if (numeroMotrici >= 2) {
            throw new TroppeMotriciException("Errore: non possono essere più di 2 motrici presenti nel treno");
        }

        if (numeroMotrici == 0) {
            vagoni.addFirst(motrice);
        } else {
            vagoni.addLast(motrice);
        }
    }

    private void normalizzaMotrici() {
        Motrice prima = null;
        Motrice seconda = null;

        // estrai le motrici
        for (int i = 0; i < vagoni.size(); i++) {
            if (vagoni.get(i) instanceof Motrice) {
                if (prima == null) {
                    prima = (Motrice) vagoni.get(i);
                } else {
                    seconda = (Motrice) vagoni.get(i);
                }
            }
        }

        // rimuovi tutte le motrici
        vagoni.removeIf(v -> v instanceof Motrice);

        // reinserisci correttamente
        if (prima != null) {
            vagoni.addFirst(prima);
        }
        if (seconda != null) {
            vagoni.addLast(seconda);
        }
    }

    // add Ristorante
    public void aggiungiRistorante(Ristorante ristorante) throws TroppiRistorantiException {
        int numeroRistoranti = 0;
        for (Vagone v : vagoni) {
            if (v instanceof Ristorante) {
                numeroRistoranti++;
            }
        }

        if (numeroRistoranti >= 1) {
            throw new TroppiRistorantiException(
                    "Errore: non può essere presente più di un vagone ristorante");
        }

        int start = inizioZonaCentrale();
        int end = fineZonaCentrale();

        int posizioneMeta = start + (end - start) / 2;
        vagoni.add(posizioneMeta, ristorante);
    }

    // find position Ristorante
    public int trovaPosizioneRistorante() {
        for (int i = 0; i < vagoni.size(); i++) {
            if (vagoni.get(i) instanceof Ristorante) {
                return i;
            }
        }
        return -1;
    }

    // calcolaPesoTotale
    public void calcolaPesoTotale() {
        pesoTotale = 0;
        for (Vagone v : vagoni) {
            pesoTotale += v.calcolaPeso();
        }
    }

    // num of carriages
    public int getNumeroVagoni() {
        return vagoni.size();
    }

    // print composizione treno
    public void stampaCompTreno() {
        System.out.println("Numero dei vagoni = " + getNumeroVagoni());
        System.out.println("Composizione del treno:");
        for (int i = 0; i < vagoni.size(); i++) {
            Vagone v = vagoni.get(i);
            String tipoVagone = "";

            if (v instanceof Motrice) {
                tipoVagone = "Motrice";
            } else if (v instanceof Passeggeri) {
                tipoVagone = "Passeggeri";
            } else if (v instanceof Cargo) {
                tipoVagone = "Cargo";
            } else if (v instanceof Ristorante) {
                tipoVagone = "Ristorante";
            }

            System.out.println(i + " - " + tipoVagone);
        }
    }

    // toString
    @Override
    public String toString() {
        return "{" +
                " nome='" + getNome() + "'" +
                ", pesoTotale='" + getPesoTotale() + "'" +
                ", vagoni='" + getVagoni() + "'" +
                "}";
    }

}
