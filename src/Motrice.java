public class Motrice extends Vagone {
    private int pesoMotore;
    private int potenza;

    // constructor
    public Motrice(int idVagone, double pesoVagone, int pesoMotore, int potenza) {
        super(idVagone, pesoVagone);
        this.pesoMotore = pesoMotore;
        this.potenza = potenza;
    }

    // getters and setters

    public int getPesoMotore() {
        return this.pesoMotore;
    }

    public void setPesoMotore(int pesoMotore) {
        this.pesoMotore = pesoMotore;
    }

    public int getPotenza() {
        return this.potenza;
    }

    public void setPotenza(int potenza) {
        this.potenza = potenza;
    }

    // calcola peso
    @Override
    public double calcolaPeso() {
        return getPesoVagone() + pesoMotore;
    }

    // toString

    @Override
    public String toString() {
        return "MOTRICE {" +
                "id Vagone = " + getIdVagone() +
                ", pesoTotale = " + calcolaPeso() +
                ", potenza = " + getPotenza() +
                "}";
    }

}
