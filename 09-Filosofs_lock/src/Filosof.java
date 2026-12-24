import java.util.Random;

public class Filosof extends Thread {
    private long iniciGana;
    private long fiGana;
    private long Gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private Random random;

    public Filosof(String nom) {
        super(nom);
        this.random = new Random();
        resetGana();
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

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq (" + forquillaEsquerra.getNum() + 
                           ") dreta (" + forquillaDreta.getNum() + ")");
    }

    public void deixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        Gana = (fiGana - iniciGana) / 1000;
        return Gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        Gana = 0;
    }

    public void menjar() {
        agafarForquilles();
        long ganaActual = calcularGana();
        System.out.println(getName() + " menja amb gana " + ganaActual);
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        deixarForquilles();
    }

    public void pensar() {
        iniciGana = System.currentTimeMillis();
        System.out.println(getName() + " pensant");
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