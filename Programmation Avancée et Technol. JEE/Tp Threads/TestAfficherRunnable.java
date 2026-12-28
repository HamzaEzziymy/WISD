// public class TestAfficherRunnable {
//     public static void main (String arg[]){
//         Ecrire e1=new Ecrire("bonjour",15);
//         Ecrire e2= new Ecrire("Salut", 10);
//         Ecrire e3 = new Ecrire("\n", 10);
//         Thread t1 = new Thread (e1) ;
//         t1.start() ;
//         Thread t2 = new Thread (e2) ;
//         t2.start() ;
//         Thread t3 = new Thread (e3) ;
//         t3.start() ;
//     }
// }

// class Ecrire implements Runnable{
//     private String texte ;
//     private int nb;
//     public Ecrire (String txt, int n){
//         texte = txt ;
//         nb = n ;
//     }
//     public void run (){
//         for (int i=0 ; i<nb ; i++)
//         {
//             System.out.print (texte) ;
//         }
//     }
// }
