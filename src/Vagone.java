public abstract class Vagone {
    private int idVagone;
    private double pesoVagone;

    // getters and setters

    public int getIdVagone() {
        return this.idVagone;
    }

    public void setIdVagone(int idVagone) {
        this.idVagone = idVagone;
    }

    public double getPesoVagone() {
        return this.pesoVagone;
    }

    public void setPesoVagone(double pesoVagone) {
        this.pesoVagone = pesoVagone;
    }

    // abstract method
    public abstract double calcolaPeso();

    // constructor
    public Vagone(int idVagone, double pesoVagone) {
        this.idVagone = idVagone;
        this.pesoVagone = pesoVagone;
    }

    // toString

    @Override
    public String toString() {
        return "{" +
                " idVagon = " + getIdVagone() +
                ", pesoVagone = " + getPesoVagone() +
                "}";
    }

}
