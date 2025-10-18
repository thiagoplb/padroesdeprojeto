public class ContaPoupanca extends Conta{
    public ContaPoupanca(int numero, int agencia, double saldo){
        super(numero, agencia, saldo);
    }

    @Override
    public boolean sacar(double valor){
        boolean saqueValido = super.sacar(valor);
        if(saqueValido){
            System.out.printf("Saque na Conta Poupança realizado com sucesso no valor de %.2f!\n", valor);
            System.out.printf("Saldo atual da Conta Poupnça %.2f\n",this.getSaldo());

        }
        return saqueValido;
    }
}
