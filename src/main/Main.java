package main;
import modelo.*;
import util.InterfaceUsuario;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        InterfaceUsuario interfaceUsuario = new InterfaceUsuario();
        ArrayList<Financiamento> listaFinanciamentos = new ArrayList<>();

        System.out.println("\n--- Cadastro de financiamento ");
        Financiamento financiamentoUsuario = interfaceUsuario.lerDadosFinanciamento();
        listaFinanciamentos.add(financiamentoUsuario);

        listaFinanciamentos.add(new Financiamento(340000, 20, 0.08));
        listaFinanciamentos.add(new Financiamento(250000, 18, 0.09));

        listaFinanciamentos.add(new Apartamento(500000, 30, 0.10));
        listaFinanciamentos.add(new Apartamento(450000, 25, 0.20));
        listaFinanciamentos.add(new Terreno(180000, 15, 0.12));

        double somaValoresImoveis = 0;
        double somaTotaisFinanciamentos = 0;

        System.out.println("\nFinanciamentos cadastrados:");
        NumberFormat formatoBR = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        for (Financiamento f : listaFinanciamentos) {
            System.out.println("Pagamento mensal: " + formatoBR.format(f.calcularPagamentoMensal()));
            System.out.println("Total a pagar: " + formatoBR.format(f.calcularTotalPagamento()));
            System.out.println("______________________");

            somaValoresImoveis += f.getValorImovel();
            somaTotaisFinanciamentos += f.calcularTotalPagamento();
        }

            System.out.println("Soma dos valores dos imóveis: " + formatoBR.format(somaValoresImoveis));
            System.out.println("Soma total dos financiamentos: " + formatoBR.format(somaTotaisFinanciamentos));
        }
    }
