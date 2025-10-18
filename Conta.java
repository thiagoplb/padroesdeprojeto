public class Conta {

    private int numero;
    private int agencia;
    private double saldo;

    public Conta(int numero, int agencia, double saldo) {
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
    }

    public boolean depositar(double valor) {
        if (valor>0){
            this.saldo += valor;
            System.out.printf("Deposito: R$ %.2f\n", valor);
            return true;
        } else{
            System.out.println("Depósito invalido");
            return false;
        }
    }

    public boolean sacar(double valor) {
        if (valor <= this.saldo && valor > 0) {
            this.saldo -= valor;
            //System.out.printf("Saque: R$ %.2f\n", valor);
            return true;
        }else {
            //System.out.println("Saque invalido");
            return false;
        }
    }

    public void transferir(double valor, Conta destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.printf("Transferência: R$ %.2f realizada para a conta %d\n", valor, destino.getNumero());
        } else {
            System.out.println("Transferência invalida");
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
