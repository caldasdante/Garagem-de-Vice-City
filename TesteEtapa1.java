package Garagem;
public class TesteEtapa1 {
    public static void main(String[] args) {
        Garagem g = new Garagem("Lucia");
        g.adicionar(new Veiculo("Infernus", "Esportivo", 440000.0));
        g.adicionar(new Veiculo("Sanchez", "Moto", 7000.0));
        g.adicionar(new Veiculo("Patriot", "SUV", 50000.0));
        g.listar();
        System.out.println("Total gasto: $ " + g.totalGasto());
        System.out.println("Busca 'sanchez': " + g.buscar("sanchez"));
        System.out.println("Busca 'Tanque': " + g.buscar("Tanque"));
        System.out.println("Removeu Sanchez? " + g.remover("Sanchez"));
        System.out.println("Removeu Tanque? " + g.remover("Tanque"));
        g.listar();
    }
}
