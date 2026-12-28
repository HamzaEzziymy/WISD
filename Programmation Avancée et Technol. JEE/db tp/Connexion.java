import java.sql.Connection;
import java.sql.DriverManager;

public class Connexion {
    private static Connection cox=null;
    private String url = "jdbc:mysql://localhost:3306/java_jee_db_cours";
    private static String user = "root";
    private String password = "";

    private Connexion() throws Exception{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            cox = DriverManager.getConnection(url, user, password);
        }catch(Exception e){}
    }

    public static Connection getConnection(String usr){
        user = usr;
        
        if(cox == null){
            new Connexion();
        };
        return cox;
    }

}
