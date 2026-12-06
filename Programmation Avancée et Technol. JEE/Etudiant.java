import java.io.Serializable;

public class Etudiant implements Serializable {
    private String nom;
    private String prenom;
    private int age;
    private float moyenne;
    public Etudiant(String n,String p,int a, float m){
        nom=n;prenom=p;age=a;moyenne=m;
    }
    public String toString(){
        return "Nom de l'étudiant : "+nom+" Prenom : "+prenom+" Avec Age de : "+age+" Moyenne : "+moyenne+"/20";
    }
}
