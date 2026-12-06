import java.io.*;
import java.util.Scanner;
public class TestEtudiant {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Etudiant et;
        System.out.println("Veuillez saisir les données d'un etudiant:");
        System.out.println("Nom: "); 
        String nom=in.nextLine();
        System.out.println("Email: "); 
        String mail=in.next();
        System.out.println("Âge: ");
        int age=in.nextInt();
        System.out.println("Moyenne: ");
        float moy=in.nextFloat();
        et=new Etudiant(nom, mail, age, moy);
        try{
            FileOutputStream fos= new FileOutputStream(
                                new File(".","etudiants.dat"));
            ObjectOutputStream oos= new ObjectOutputStream(fos);
            oos.writeObject(et);
            et=new Etudiant("Yahya", "yahya@gmail.com", 24, 12.5F);
            oos.writeObject(et);
            oos.close();
            //Afficher la liste des étudiants enregistrés
            FileInputStream fis= new FileInputStream(new File(".","etudiants.dat"));
            ObjectInputStream ois= new ObjectInputStream(fis);
            Etudiant etud=(Etudiant)ois.readObject();
            System.out.println(etud);
            ois.close();            
        }
        catch(Exception e){
            System.err.println("Erreur: "+e.getMessage());
        }
    }
}