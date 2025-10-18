public class ContaCorrente extends Conta implements Tributavel {

    private static final double TAXA_SAQUE = 0.5;
    private static final double ALIQUOTA_IMPOSTO = 0.01;

    public ContaCorrente(int numero, int agencia, double saldo) {
        super(numero, agencia, saldo);
    }

    @Override
    public boolean sacar(double valor) {
        double valorTaxado = valor + TAXA_SAQUE;
        if (this.getSaldo() >= valorTaxado) {

            this.setSaldo(this.getSaldo() - valorTaxado);
            System.out.printf("Saque na Conta Corrente realizado: %.2f%n \n", valorTaxado);
            System.out.printf("Saldo Conta Corrente atual: %.2f%n \n", this.getSaldo());
            return true;

        } else {
            System.out.printf("Saque de %.2f Falhou", valorTaxado);
            return false;
        }
    }

    @Override
    public double getValorImposto(){
        return this.getSaldo() * ALIQUOTA_IMPOSTO;
    }
}
