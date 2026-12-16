package HilosSuper;

public class Caja {

    private boolean ocupada = false;
    private int numero;

    public Caja(int numero) {
        this.numero = numero;
    }

    public synchronized void atender(int cliente) {

        while (ocupada) {
            try {
                wait();
            } catch (InterruptedException e) {
                return;
            }
        }

        ocupada = true;

        System.out.println("Caja " + numero + " atendiendo al cliente " + cliente);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            return;
        }

        System.out.println("Caja " + numero + " terminó con el cliente " + cliente);

        ocupada = false;

        notifyAll();
    }
}
