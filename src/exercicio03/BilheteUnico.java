package exercicio03;

import java.util.Random;

public class BilheteUnico {
    String usuario;
    double saldo;
    int numero;
    double valorDaTarifa;
    String tipoTarifa;
    final static double tarifa = 5.50;


    public BilheteUnico(String usuario, String tipoTarifa){
       Random rd = new Random();
       this.numero = rd.nextInt(1000,9999);
       this.tipoTarifa = tipoTarifa;
       this.saldo = 0;
    }

    public void passarNaCatraca() {
        double valor = tarifa;
        if (tipoTarifa.equalsIgnoreCase("professor") ||
                tipoTarifa.equalsIgnoreCase("estudante")){
            valor = tarifa/2;
        }
        if (saldo < valor) {
            return;
        }
        saldo -= valor;

    }
}
