package persona;

public class CuentaBancaria {
    static int count=0;
    private long numero;
    private long saldo;


    public CuentaBancaria(long saldo) {
        this.numero = ++count;
        this.saldo = saldo;
    }

    public CuentaBancaria() {
        numero = ++count;
        this.saldo = 0;
    }

    public void deposito(long valor) {
        this.saldo += valor;
    }
    public void retiro(long valor) {
        if(this.saldo < valor) {
            System.out.println("Saldo insuficiente, NO PUEDE RETIRAR");
            return;
        }
        this.saldo -= valor;
    }

    public long getBalance() {
        return this.saldo;
    }

    public long getNumero() {
        return this.numero;
    }
}
