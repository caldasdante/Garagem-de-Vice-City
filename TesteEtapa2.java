package Garagem;

import java.util.HashSet;
import java.util.Set;

public class TesteEtapa2 {
    public static void main(String[] args) {
        Veiculo a = new Veiculo("Banshee", "Esportivo", 105000.0);
        Veiculo b = new Veiculo("Banshee", "Esportivo", 105000.0);
        System.out.println("a.equals(b): " + a.equals(b));

        Set<Veiculo> desejados = new HashSet<>();
        desejados.add(a);
        desejados.add(b);
        System.out.println("Desejados: " + desejados.size());

        Garagem g = new Garagem("Jason");
        System.out.println("Adicionou? " + g.adicionar(new Veiculo("Infernus", "Esportivo", 440000.0)));
        System.out.println("Adicionou? " + g.adicionar(new Veiculo("Infernus", "Esportivo", 440000.0)));
        g.adicionar(a);
        g.adicionar(new Veiculo("Patriot", "SUV", 50000.0));
        g.adicionar(new Veiculo("Faggio", "Moto", 5000.0));
        g.listar();
        System.out.println("Categorias: " + g.categorias());
    }
}
