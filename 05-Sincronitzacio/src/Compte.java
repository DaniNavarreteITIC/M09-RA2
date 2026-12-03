public class Compte {
    private static Compte instancia;
    private float saldo;

    private Compte() {
        this.saldo = 0.0f;
    }

    public static synchronized Compte getInstancia() {
        if (instancia == null) {
            instancia = new Compte();
        }
        return instancia;
    }

    public synchronized float getSaldo() {
        return saldo;
    }

    public synchronized void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public synchronized void ingressar(float quantitat) {
        float nouSaldo = getSaldo() + quantitat;
        setSaldo(nouSaldo);
    }

    public synchronized void retirar(float quantitat) {
        float nouSaldo = getSaldo() - quantitat;
        setSaldo(nouSaldo);
    }
}