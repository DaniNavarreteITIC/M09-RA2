import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random;

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
        this.random = new Random();
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void menjar() {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + getName() + " menja");
                    try {
                        Thread.sleep(1000 + random.nextInt(1001));
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    gana = 0;
                    haMenjat = true;

                } else {
                    forquillaEsquerra.setEnUs(false);
                    gana++;
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra (" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    System.out.println("Filòsof: " + getName() + " gana = " + gana);
                    esperarReintent();
                }
            } else {
                gana++;
                System.out.println("Filòsof: " + getName() + " espera (esquerra ocupada)");
                System.out.println("Filòsof: " + getName() + " gana = " + gana);
                esperarReintent();
            }
        }
    }

    private void esperarReintent() {
        try {
            Thread.sleep(500 + random.nextInt(501));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}