package Garagem;
import java.util.Objects;

public class Veiculo implements Comparable<Veiculo> {
    private String modelo;
    private String categoria;
    private double preco;

    public Veiculo(String modelo, String categoria, double preco) {
        this.modelo = modelo;
        this.categoria = categoria;
        this.preco = preco;
    }

    public String getModelo() { return modelo; }
    public String getCategoria() { return categoria; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return modelo + " [" + categoria + "] $ " + preco;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Veiculo)) {
            return false;
        }
        Veiculo outro = (Veiculo) o;
        return Objects.equals(modelo, outro.modelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelo);
    }

    @Override
    public int compareTo(Veiculo outro) {
        return Double.compare(this.preco, outro.preco);
    }
}
