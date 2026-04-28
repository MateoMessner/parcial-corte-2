public class VagonCubico extends Vagon {

    private int alto;
    private int ancho;
    private int profundidad;

    public VagonCubico(int alto, int ancho, int profundidad) {
        this.alto = alto;
        this.ancho = ancho;
        this.profundidad = profundidad;
    }

    @Override
    public double calcularVolumen() {
        return alto * ancho * profundidad;
    }
}