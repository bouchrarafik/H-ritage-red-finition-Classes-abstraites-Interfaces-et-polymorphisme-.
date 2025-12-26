package exercice7;



 abstract class Paiement {
    protected double montant;
    protected String numeroTransaction;

    public Paiement(String numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
    }

    public abstract void effectuerPaiement(double montant);
}

class PayPal extends Paiement {
    private String email;

    public PayPal(String numeroTransaction, String email) {
        super(numeroTransaction);
        this.email = email;
    }

    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.println("Paiement de " + montant + "€ effectué via PayPal pour l'email : " + email +
                " (Transaction : " + numeroTransaction + ")");
    }
}

class CarteCredit extends Paiement {
    private String numeroCarte;

    public CarteCredit(String numeroTransaction, String numeroCarte) {
        super(numeroTransaction);
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.println("Paiement de " + montant + "€ effectué avec la carte : " + numeroCarte +
                " (Transaction : " + numeroTransaction + ")");
    }
}

class Commande {
    private double montant;
    private Paiement moyenPaiement;

    public Commande(double montant, Paiement moyenPaiement) {
        this.montant = montant;
        this.moyenPaiement = moyenPaiement;
    }

    public void processPayment() {
        System.out.println("Traitement de la commande de " + montant + "€");
        moyenPaiement.effectuerPaiement(montant);
        System.out.println("--------------------------------");
    }
}

class Main {
    public static void main(String[] args) {
        CarteCredit carte = new CarteCredit("TXN1001", "1234-5678-9012-3456");
        PayPal paypal = new PayPal("TXN1002", "user@example.com");

        Commande commande1 = new Commande(150.0, carte);
        Commande commande2 = new Commande(89.99, paypal);

        commande1.processPayment();
        commande2.processPayment();
    }
}