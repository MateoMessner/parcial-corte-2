public class Main {
    public static void main(String[] args) {

        Vagon v1 = new VagonCubico(2, 3, 4);
        Vagon v2 = new VagonCilindrico(3, 10);

        System.out.println("Cubico: " + v1.calcularVolumen());
        System.out.println("Cilindrico: " + v2.calcularVolumen());
    }
}