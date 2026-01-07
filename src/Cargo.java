public class Cargo extends Vagone {
    private String tipoMerci;
    private double pesoMerci;
    private boolean imballaggio;

    // constructor
    public Cargo(int idVagone, double pesoVagone, String tipoMerci, double pesoMerci, boolean imballaggio) {
        super(idVagone, pesoVagone);
        this.tipoMerci = tipoMerci;
        this.pesoMerci = pesoMerci;
        this.imballaggio = imballaggio;
    }

    // getters and setters

    public String getTipoMerci() {
        return this.tipoMerci;
    }

    public void setTipoMerci(String tipoMerci) {
        this.tipoMerci = tipoMerci;
    }

    public double getPesoMerci() {
        return this.pesoMerci;
    }

    public void setPesoMerci(double pesoMerci) {
        this.pesoMerci = pesoMerci;
    }

    public boolean isImballaggio() {
        return this.imballaggio;
    }

    public boolean getImballaggio() {
        return this.imballaggio;
    }

    public void setImballaggio(boolean imballaggio) {
        this.imballaggio = imballaggio;
    }

    // calcola peso
    @Override
    public double calcolaPeso() {
        double peso = getPesoVagone() + pesoMerci;
        if (imballaggio) {
            peso += pesoMerci * 0.10;
        }
        return peso;
    }

    // toString
    @Override
    public String toString() {
        return "CARGO {" +
                "id Vagone = " + getIdVagone() +
                ", pesoTotale = " + calcolaPeso() +
                ", tipoMerci = " + getTipoMerci() +
                ", imballaggio = " + (getImballaggio() ? "Si" : "No") +
                "}";
    }
}
