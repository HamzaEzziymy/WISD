public class TestAfficher{
    public static void main (String args[]){
        Afficher t1=new Afficher ("Bonjour",15);
        Afficher t2= new Afficher ("Salut", 10);
        Afficher t3 = new Afficher ("\n", 10);
        t1.start();
        t2.start();
        t3.start();
    }
}

class Afficher extends Thread{
    private String texte ;
    private int nb;
    public Afficher (String txt, int n){
        texte = txt ;
        nb = n ;
    }
    public void run (){
        for (int i=0 ; i<nb ; i++)
        System.out.print(texte) ;
    }
}
