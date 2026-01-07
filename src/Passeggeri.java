public class Passeggeri extends Vagone {
    private int numeroPasseggeri;
    private static final int PESO_MEDIO_PASSEGGERO = 70;

    // constructor
    public Passeggeri(int idVagone, double pesoVagone, int numeroPasseggeri) {
        super(idVagone, pesoVagone);
        this.numeroPasseggeri = numeroPasseggeri;
    }

    // getters and setters
    public int getNumeroPasseggeri() {
        return this.numeroPasseggeri;
    }

    public void setNumeroPasseggeri(int numeroPasseggeri) {
        this.numeroPasseggeri = numeroPasseggeri;
    }

    // calcola peso
    @Override
    public double calcolaPeso() {
        return getPesoVagone() + (numeroPasseggeri * PESO_MEDIO_PASSEGGERO);
    }

    // toString
    @Override
    public String toString() {
        return "PASSEGGERI {" +
                "id Vagone = " + getIdVagone() +
                ", pesoTotale = " + calcolaPeso() +
                ", numeroPasseggeri = " + getNumeroPasseggeri() +
                "}";
    }
}
