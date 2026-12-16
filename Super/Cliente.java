package HilosSuper;


import java.util.Random;

public class Cliente extends Thread {

    private int numero;
    private Caja[] cajas;
    int numeroCaja;

    public Cliente(int numero, Caja[] cajas) {
        this.numero = numero;
        this.cajas = cajas;
        Random random = new Random();
        numeroCaja = random.nextInt(3) + 1;
    }

    @Override
    public void run() {

        cajas[numeroCaja].atender(numero);
    }
}
