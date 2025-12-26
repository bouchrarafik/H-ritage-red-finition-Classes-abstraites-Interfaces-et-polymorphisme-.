package exercice3;

//Créez une classe de base appelée Vehicule avec les attributs et méthodes suivants :
//• Attributs :
//▪ nom : Une chaîne de caractères représentant le nom du véhicule.
//▪ prix : Un double représentant le prix du véhicule.


 class Vehicule {
    protected String nom;
    protected double prix;

    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }
    //• Méthodes :▪ emettreSon(): Une méthode qui affiche un son générique du véhicule (par
//exemple, "Le véhicule émet un son inconnu.").
    public void emettreSon() {
        System.out.println("Le véhicule émet un son inconnu.");
    }

    //Une méthode qui affiche des informations de base sur
//le véhicule, y compris son nom et son prix.
    public void afficherInformations() {
        System.out.println("Nom : " + nom);
        System.out.println("Prix : " + prix + " DH");
    }
}

//Créez des sous-classes pour différents types de véhicules, par exemple :
//• Voiture : une classe qui hérite de Vehicule et a les attributs supplémentaires modele,
//annee, et redéfinit la méthode emettreSon() pour afficher "La voiture vrombit.".
class Voiture extends Vehicule {
    private String modele;
    private int annee;

    public Voiture(String nom, double prix, String modele, int annee) {
        super(nom, prix);
        this.modele = modele;
        this.annee = annee;
    }

    @Override
    public void emettreSon() {
        System.out.println("La voiture vrombit.");
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Modèle : " + modele);
        System.out.println("Année : " + annee);
    }
}



//• Moto : une classe qui hérite de Vehicule et a les attributs supplémentaires marque,
//puissance, et redéfinit la méthode emettreSon() pour afficher "La moto rugit.".
class Moto extends Vehicule {
    private String marque;
    private int puissance;

    public Moto(String nom, double prix, String marque, int puissance) {
        super(nom, prix);
        this.marque = marque;
        this.puissance = puissance;
    }

    @Override
    public void emettreSon() {
        System.out.println("La moto rugit.");
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Marque : " + marque);
        System.out.println("Puissance : " + puissance + " CV");
    }
}



//• Avion : une classe qui hérite de Vehicule et a les attributs supplémentaires
//compagnie, vitesseMax, et redéfinit la méthode emettreSon() pour afficher "L'avion
//fait un bruit de moteur puissant.".
class Avion extends Vehicule {
    private String compagnie;
    private int vitesseMax;

    public Avion(String nom, double prix, String compagnie, int vitesseMax) {
        super(nom, prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    @Override
    public void emettreSon() {
        System.out.println("L'avion fait un bruit de moteur puissant.");
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Compagnie : " + compagnie);
        System.out.println("Vitesse max : " + vitesseMax + " km/h");
    }
}



//Créez un programme principal (une classe) pour tester vos classes en créant des objets de
//différents types de véhicules, en définissant les attributs spécifiques à chaque véhicule, y
//compris le prix, et en appelant la méthode emettreSon() pour faire émettre le son spécifique
//de chaque véhicule. Enfin, affichez toutes les informations, y compris les attributs
//supplémentaires et le prix, avec la méthode afficherInformations().


public class Main {
    public static void main(String[] args) {

        // Création d'une voiture
        Voiture voiture = new Voiture("Peugeot 208", 180000, "GT Line", 2024);

        // Création d'une moto
        Moto moto = new Moto("Yamaha ", 170000, "Yamaha", 300);

        // Création d'un avion
        Avion avion = new Avion("Boeing ", 98000000, "Royal Air Maroc", 800);

        System.out.println("===== VOITURE =====");
        voiture.emettreSon();
        voiture.afficherInformations();

        System.out.println("\n===== MOTO =====");
        moto.emettreSon();
        moto.afficherInformations();

        System.out.println("\n===== AVION =====");
        avion.emettreSon();
        avion.afficherInformations();
    }
}

