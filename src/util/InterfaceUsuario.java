package util;
import modelo.Financiamento;
import java.util.Scanner;

public class InterfaceUsuario{
    public Financiamento lerDadosFinanciamento(){
        Scanner scanner = new Scanner(System.in);

        double pedirValorImovel;
        while (true) {
            System.out.println("Digite o valor do imovel: ");
           pedirValorImovel = scanner.nextDouble();
            if (pedirValorImovel < 0) {
                System.out.println("O valor do financiamento não pode ser negativo. Por favor, digite novamente:");
                continue;
            }
                break;
            }
        int pedirPrazoFinanciamento;
        while (true) {
        System.out.print("Digite o prazo do financiamento em anos: ");
        pedirPrazoFinanciamento = scanner.nextInt();
            if (pedirPrazoFinanciamento < 0) {
                System.out.println("O valor do prazo do financiamento não pode ser negativo. Por favor, digite novamente:");
                continue;
            }
            break;
        }

        double pedirTaxaJuros;
        while (true) {
        System.out.print("Digite a taxa de juros: ");
        pedirTaxaJuros = scanner.nextDouble();
            if (pedirTaxaJuros < 0) {
                System.out.println("O valor da taxa de juros não pode ser negativo. Por favor, digite novamente:");
                continue;
            }
            break;
        }
        return new Financiamento(pedirValorImovel,pedirPrazoFinanciamento, pedirTaxaJuros);
    }
}

