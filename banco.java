public class banco {
    String nombre_cliente;
    Integer num_cuenta;
    Double saldo;

    public banco(String nombre_cliente, Integer num_cuenta, Double saldo) {
    this.nombre_cliente = nombre_cliente;
    this.num_cuenta = num_cuenta;
    this.saldo = saldo;
}
    public void mostrarInfo() {
        System.out.println("El nombre del cliente es: " + nombre_cliente);
        System.out.println("El numero de cuenta es: " + num_cuenta);
        System.out.println("El saldo es: " + saldo);
    }
    public void retirar(Double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Se han retirado: " + monto);
        } else {
            System.out.println("Saldo insuficiente para retirar: " + monto);
        }
    }
    public void depositar(Double monto) {
        saldo += monto;
        System.out.println("Se han depositado: " + monto);
    }

    public void transferir(banco cuentaDestino, Double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            cuentaDestino.depositar(monto);
            System.out.println("Se han transferido: " + monto + " a la cuenta de " + cuentaDestino.nombre_cliente);
        } else {
            System.out.println("Saldo insuficiente para transferir: " + monto);
        }
    }

    public static void main(String[] args) {
        banco cliente1 = new banco("Camilo", 123456, 1000.0);
        banco cliente2 = new banco("Juan", 654321, 500.0);

        cliente1.mostrarInfo();
        System.out.println();
        cliente1.retirar(200.0);
        cliente1.mostrarInfo();
        System.out.println();
        cliente1.depositar(500.0);
        cliente1.mostrarInfo();
        System.out.println();
        cliente1.transferir(cliente2, 300.0);
        cliente1.mostrarInfo();
        cliente2.mostrarInfo();
    }
}
