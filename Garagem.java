package Garagem;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Garagem {

    private String dono;
    private List<Veiculo> veiculos = new ArrayList<>();
    private Map<String, Integer> km = new TreeMap<>();

    public Garagem(String dono) {
        this.dono = dono;
    }

    public boolean adicionar(Veiculo v) {
        if (veiculos.contains(v)) {
            return false;
        }

        veiculos.add(v);
        return true;
    }

    public void listar() {
        System.out.println("Garagem de " + dono + " (" + veiculos.size() + " veiculos)");

        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + veiculos.get(i));
        }
    }

    public double totalGasto() {
        double total = 0;

        for (Veiculo v : veiculos) {
            total += v.getPreco();
        }

        return total;
    }

    public Veiculo buscar(String modelo) {
        for (Veiculo v : veiculos) {
            if (v.getModelo().equalsIgnoreCase(modelo)) {
                return v;
            }
        }

        return null;
    }

    public boolean remover(String modelo) {
        Veiculo v = buscar(modelo);

        if (v != null) {
            veiculos.remove(v);
            return true;
        }

        return false;
    }

    public Set<String> categorias() {
        Set<String> categorias = new TreeSet<>();

        for (Veiculo v : veiculos) {
            categorias.add(v.getCategoria());
        }

        return categorias;
    }

    public List<Veiculo> ordenadosPorPreco() {
        List<Veiculo> copia = new ArrayList<>(veiculos);

        Collections.sort(copia);

        return copia;
    }

    public void registrarViagem(String modelo, int distancia) {
        km.put(modelo, km.getOrDefault(modelo, 0) + distancia);
    }

    public void relatorioKm() {
        for (Map.Entry<String, Integer> e : km.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue() + " km");
        }
    }

}
