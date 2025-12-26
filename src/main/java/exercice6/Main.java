package exercice6;


//1-créé l’interface Empruntable avec les méthodes emprunter() et retourner().
interface Empruntable {
    void emprunter();
    void retourner();
}



//2. Classes concrètes Livre
// créez Livre , chacune Implémentez Empruntable.

class Livre implements Empruntable {
    private String titre;
    private String auteur;
    private boolean estEmprunte;

    //Chaque classe doit avoir des attributs spécifiques, tels que le titre, l'auteur pour
//le livre,

    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
        this.estEmprunte = false;

        // Créer un attribut booléen pour suivre l'état d'emprunt de chaque objet.
    }

    @Override
    public void emprunter() {
        if (!estEmprunte) {
            estEmprunte = true;
            System.out.println("Le livre \"" + titre + "\" a été emprunté.");
        } else {
            System.out.println("Le livre \"" + titre + "\" est déjà emprunté !");
        }


    }

    @Override
    public void retourner() {
        if (estEmprunte) {
            estEmprunte = false;
            System.out.println("Le livre \"" + titre + "\" a été retourné.");
        } else {
            System.out.println("Le livre \"" + titre + "\" n'était pas emprunté !");
        }
    }

    @Override
    public String toString() {
        return "Livre: " + titre + " | Auteur: " + auteur;
    }
}



//2. Classes concrètes  DVD
// créez Livre , chacune Implémentez Empruntable.
 class DVD implements Empruntable {
    private String titre;
    private String realisateur;
    private boolean estEmprunte;

//Chaque classe doit avoir des attributs spécifiques, tels que
// le réalisateur pour le DVD.

    public DVD(String titre, String realisateur) {
        this.titre = titre;
        this.realisateur = realisateur;
        this.estEmprunte = false;

        // Créer un attribut booléen pour suivre l'état d'emprunt de chaque objet.
    }

    @Override
    public void emprunter() {
        if (!estEmprunte) {
            estEmprunte = true;
            System.out.println("Le DVD \"" + titre + "\" a été emprunté.");
        } else {
            System.out.println("Le DVD \"" + titre + "\" est déjà emprunté !");
        }
    }

    @Override
    public void retourner() {
        if (estEmprunte) {
            estEmprunte = false;
            System.out.println("Le DVD \"" + titre + "\" a été retourné.");
        } else {
            System.out.println("Le DVD \"" + titre + "\" n'était pas emprunté !");
        }
    }

    @Override
    public String toString() {
        return "DVD: " + titre + " | Réalisateur: " + realisateur;
    }
}



//3-Créez une classe Utilisateur avec un attribut pour le nom de l'utilisateur.
class Utilisateur {
    private String nom;

    public Utilisateur(String nom) {
        this.nom = nom;

        //Ajoutez une méthode emprunterObjet(Empruntable objet) qui prend en
        //paramètre un objet empruntable et appelle la méthode emprunter() sur cet objet.
    }

    public void emprunterObjet(Empruntable objet) {
        System.out.println(nom + " tente d'emprunter un objet :");
        objet.emprunter();
    }

    public void retournerObjet(Empruntable objet) {
        System.out.println(nom + " retourne un objet :");
        objet.retourner();
    }
}


//4. Classe GestionBibliothequeApp :

 class Main {
    public static void main(String[] args) {
        //Dans une classe principale appelée GestionBibliotheque, créez quelques
//instances de Livre, DVD et Utilisateur.
        Livre livre1 = new Livre("Les Mille et Une Nuits", "Salah");
        Livre livre2 = new Livre("Le Pain Nu", "Mohamed Choukri");
        DVD dvd1 = new DVD("L’Île", "Mohamed Diab");
        DVD dvd2 = new DVD("Le Message", "Moustapha Akkad");

        //• Appelez la méthode emprunterObjet() sur l'utilisateur en passant différente
        Utilisateur user1 = new Utilisateur("Mina");
        Utilisateur user2 = new Utilisateur("Ali");

        // Emprunt d'objets • Appelez la méthode emprunterObjet() sur l'utilisateur en passant différentes
        user1.emprunterObjet(livre1);
        user1.emprunterObjet(dvd1);

        user2.emprunterObjet(livre1);
        user2.emprunterObjet(livre2);

        // Retour d'objets • Appelez également la méthode retourner() sur certains objets empruntés.
        user1.retournerObjet(livre1);
        user2.emprunterObjet(livre1);
    }
}

