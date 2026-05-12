// Classe mãe de moedas
public abstract class Moeda {

    public double valor;
    public String moeda;
    public double quantidade;

    public Moeda(double valor, String moeda) {
        this.valor = valor;
        this.moeda = moeda;
        this.quantidade = 0;
    }

    public void info() {
        System.out.println(moeda + " vale " + valor + " reais. Quantidade: " + quantidade);
    }

    public void aumentarMoedas(double quantidade) {
        this.quantidade += quantidade;
    }

    public void diminuirMoedas(double quantidade) {
        if (this.quantidade >= quantidade) {
            this.quantidade -= quantidade;
        } else {
            System.out.println("Não há moedas para serem removidas!");
        }
    }

    public double totalCalculo() {
        return this.valor * this.quantidade;
    }
}
