import java.util.ArrayList;
import java.util.List;

abstract class Document {
    protected String code;
    protected String titre;

    protected Document(String code, String titre) {
        this.code = code;
        this.titre = titre;
    }

    public void afficher() {
        System.out.print("Code : " + code + ", titre : " + titre);
    }
}

class Livre extends Document {
    private String auteur;

    public Livre(String code, String titre, String auteur) {
        super(code, titre);
        this.auteur = auteur;
    }

    @Override
    public void afficher() {
        System.out.print("[Livre] ");
        super.afficher();
        System.out.println(", auteur : " + auteur);
    }
}

class Magazine extends Document {
    private int numero;

    public Magazine(String code, String titre, int numero) {
        super(code, titre);
        this.numero = numero;
    }

    @Override
    public void afficher() {
        System.out.print("[Magazine] ");
        super.afficher();
        System.out.println(", numéro : " + numero);
    }
}

class Bibliotheque {
    private final List<Document> documents = new ArrayList<>();

    public void ajouter(Document d) {
        documents.add(d);
    }

    public void afficher() {
        for (Document d : documents) {
            d.afficher(); // appel polymorphe
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Bibliotheque bibliotheque = new Bibliotheque();
        bibliotheque.ajouter(new Livre("L001", "Les Misérables", "Victor Hugo"));
        bibliotheque.ajouter(new Magazine("M001", "Science & Vie", 1250));
        bibliotheque.afficher();
    }
}