package superm;

public class Cliente extends Thread {

    int numeroCLiente;
    Caja[] cajas;
     int numeroCaja;



    public Cliente(int numeroCLiente, Caja[] cajas) {
        this.numeroCLiente = numeroCLiente;
        this.cajas = cajas;
         Random random = new Random();
        numeroCaja = random.nextInt(3) + 1;
    }

    @Override
    public void run()
    {
 ;
        cajas[numeroCaja].atender(numeroCLiente);

    }

}

