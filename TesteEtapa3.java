package Garagem;

public class TesteEtapa3 {
    public static void main(String[] args) {
        Garagem g = new Garagem("Lucia");
        g.adicionar(new Veiculo("Infernus", "Esportivo", 440000.0));
        g.adicionar(new Veiculo("Patriot", "SUV", 50000.0));
        g.adicionar(new Veiculo("Faggio", "Moto", 5000.0));
        g.adicionar(new Veiculo("Banshee", "Esportivo", 105000.0));

        System.out.println("Por preco:");
        for (Veiculo v : g.ordenadosPorPreco()) {
            System.out.println("  " + v);
        }
        System.out.println("Ordem original mantida:");
        g.listar();
    }
}
