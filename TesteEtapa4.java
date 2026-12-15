package Garagem;

public class TesteEtapa4 {
    public static void main(String[] args) {
        Garagem g = new Garagem("Lucia");
        g.registrarViagem("Infernus", 30);
        g.registrarViagem("Sanchez", 12);
        g.registrarViagem("Infernus", 45);
        g.registrarViagem("Banshee", 20);
        g.relatorioKm();
    }
}
