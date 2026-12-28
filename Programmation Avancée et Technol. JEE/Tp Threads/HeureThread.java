
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;


public class HeureThread implements Runnable{
    public void run(){
        SimpleDateFormat sdf=new SimpleDateFormat("HH:mm:ss",Locale.FRANCE);        
        sdf.setTimeZone(TimeZone.getTimeZone("Africa/Casablanca"));
        while( true ){
            String hr=sdf.format(new Date());
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
            }
            System.out.print("Il est: "+hr+"\r");
        }
    }
    public static void main(String[] args) {
        HeureThread hr=new HeureThread();
        Thread tr=new Thread(hr);
        tr.start();
    }    
}