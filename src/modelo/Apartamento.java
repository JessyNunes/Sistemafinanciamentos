package modelo;

public class Apartamento extends Financiamento{
    public Apartamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
    }
    public double calcularPagamentoMensal() {
        double totalPagamento = this.valorImovel * (1 + (this.taxaJurosAnual * this.prazoFinanciamento));
        return totalPagamento / (this.prazoFinanciamento * 12);
    }

}
