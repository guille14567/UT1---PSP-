package superm;

public class Caja {

    String numeroCaja;
    boolean libre = true;

    public Caja(String numeroCaja) {
        this.numeroCaja = numeroCaja;
    }

   public synchronized void atender (int numeroCLiente)  {

        while (!libre) {
            try {
                wait();
            } catch (InterruptedException e) {
                return;
            }
        }

        libre = false;

        System.out.println(numeroCaja + " atendiendo al cliente " + numeroCLiente);

        try {
            Thread.sleep(5000);
        }catch (InterruptedException i ){
            return;
        }

        System.out.println(numeroCaja + " terminó de antender al cliente " + numeroCLiente);

        libre = true;

        notifyAll();

    }
}
