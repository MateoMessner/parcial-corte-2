public class VagonCilindrico extends Vagon {

    private int radio;
    private int largo;

    public VagonCilindrico(int radio, int largo) {
        this.radio = radio;
        this.largo = largo;
    }

    @Override
    public double calcularVolumen() {
        return Math.PI * Math.pow(radio, 2) * largo;
    }
}