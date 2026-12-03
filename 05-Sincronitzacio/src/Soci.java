import java.util.Random;

public class Soci extends Thread {
    private final Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random random;
    private final int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstancia();
        this.random = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        int totalMesos = maxAnys * 12;

        for (int mes = 0; mes < totalMesos; mes++) {
            if (mes % 2 == 0) {
                compte.ingressar(aportacio);
            } else {
                compte.retirar(aportacio);
            }

            try {
                Thread.sleep(random.nextInt(esperaMax + 1));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}