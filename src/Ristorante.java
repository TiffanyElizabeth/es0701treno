public class Ristorante extends Vagone {
    private double pesoTavoli;
    private double pesoAttrezzature;

    // constructor
    public Ristorante(int idVagone, double pesoVagone, double pesoTavoli, double pesoAttrezzature) {
        super(idVagone, pesoVagone);
        this.pesoTavoli = pesoTavoli;
        this.pesoAttrezzature = pesoAttrezzature;
    }

    // getters and setters
    public double getPesoTavoli() {
        return this.pesoTavoli;
    }

    public void setPesoTavoli(double pesoTavoli) {
        this.pesoTavoli = pesoTavoli;
    }

    public double getPesoAttrezzature() {
        return this.pesoAttrezzature;
    }

    public void setPesoAttrezzature(double pesoAttrezzature) {
        this.pesoAttrezzature = pesoAttrezzature;
    }

    // calcolaPeso
    @Override
    public double calcolaPeso() {
        return getPesoVagone() + getPesoAttrezzature() + getPesoTavoli();
    }

    // toString
    @Override
    public String toString() {
        return "PASSEGGERI {" +
                "id Vagone = " + getIdVagone() +
                ", pesoTotale = " + calcolaPeso() +
                ", pesoTavoli = " + getPesoTavoli() +
                ", pesoAttrezzature = " + getPesoAttrezzature() +
                "}";
    }
}
