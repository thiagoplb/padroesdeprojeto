import java.util.Random;
import java.util.Scanner;

public class Main {

    public static double CalculadorDeImposto(Tributavel tributavel) {
        double imposto = tributavel.getValorImposto();
        return imposto;
    }

    public static void main(String[] args) {

        double saldoInicial = 0;
        Random random = new Random();
        int numeroCC = random.nextInt(999) + 1000;
        int numeroCP = random.nextInt(999) + 2000;

        ContaCorrente cc = new ContaCorrente(numeroCC,12345,saldoInicial);
        ContaPoupanca cp = new ContaPoupanca(numeroCP,12345,saldoInicial);

        Cliente cliente = new Cliente("Thiago Barreto", "333.333.333-33");

        cliente.criarConta(cp);
        cliente.criarConta(cc);

        System.out.printf("Cliente: %s criou a conta %d na agência %d\n", cliente.getNome(), cc.getNumero(), cc.getAgencia());
        System.out.printf("Cliente %s criou a conta %d na agência %d\n", cliente.getNome(), cp.getNumero(), cp.getAgencia());

        System.out.println("\nOperações CC\n");
        cc.depositar(1000);
        cc.sacar(350);
        cc.transferir(200,cc);

        System.out.println("\nOperações CP\n");
        cp.depositar(1000);
        cp.sacar(500);
        cp.transferir(200,cp);

        CalculadorDeImposto(cc);

        }
    }
