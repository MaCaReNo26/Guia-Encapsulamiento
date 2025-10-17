class CuentaBancaria {
    private double saldo = 0;
    private String titular;

    public CuentaBancaria(String titular) {
        this.titular = titular;
    }
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito exitoso");
        } else {
            System.out.println("Monto invalido.");
        }
    }
    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso");
        } else {
            System.out.println("Fondos insuficientes");
        }
    }
    public double getSaldo() {
        return saldo;
    }
}

