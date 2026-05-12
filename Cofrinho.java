import java.util.ArrayList;

public class Cofrinho {

    public ArrayList<Moeda> listaMoedas;

    public Cofrinho() {
        listaMoedas = new ArrayList<>();
    }

    // adicionar moedas
    public void adicionarMoedas(Moeda moeda, double quantidade) {
        // Verificar se a moeda já existe no cofrinho
        for (Moeda m : listaMoedas) {
            if (m.moeda.equals(moeda.moeda)) {
            	// Aumenta a quantidade da moeda existente
                m.aumentarMoedas(quantidade); 
                return;
            }
        }
        // Se a moeda não existir, adiciona uma nova instância
        moeda.aumentarMoedas(quantidade);
        listaMoedas.add(moeda);
    }

    // remover moedas
    public void removerMoeda(Moeda moeda, double quantidade) {
        for (Moeda m : listaMoedas) {
            if (m.moeda.equals(moeda.moeda)) {
            	// Diminui a quantidade da moeda
                m.diminuirMoedas(quantidade); 
                if (m.quantidade == 0) {
                	 // Remove a moeda se a quantidade for 0
                    listaMoedas.remove(m);
                }
                return;
            }
        }
        System.out.println("Não há moedas desse tipo para serem removidas!");
    }

    // listar as moedas
    public void listarMoedas() {
        boolean temMoeda = false;
        for (Moeda moeda : listaMoedas) {
            moeda.info();
            temMoeda = true;
        }
        if (!temMoeda) {
            System.out.println("Não há moedas no cofrinho!");
        }
    }

    // cálculo do total em Reais
    public double totalEmReais() {
        double totalReais = 0;
        for (Moeda moeda : listaMoedas) {
            totalReais += moeda.totalCalculo();
        }
        return totalReais;
    }
}