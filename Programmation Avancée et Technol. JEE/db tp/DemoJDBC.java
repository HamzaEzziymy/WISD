import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DemoJDBC {
    public static void main(String[] agrs) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con;
        Statement stmt;
        ResultSet res;

        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/java_jee_db_cours",
            "root",
            ""
        );

        stmt = con.createStatement();

        // ///////////////// delete 
        // int req2 = stmt.executeUpdate("delete from students where id=12");
        // if(req2 == 1){
        //     System.out.println("Student deleted successfully !");
        // }else{
        //     System.out.println("Student not found !");
        // }

        
        // ////////////////////////// select
        res = stmt.executeQuery("select * from students");
        while(res.next()){
            for(int i = 1; i <= 3; i++){
                System.out.print("|"+res.getString(i) + "|");
            }
            System.out.println();
        }

        // ////////////////////////////////insert
        // int req = stmt.executeUpdate("INSERT INTO students SET nom='ahmadi', prenom='ahmad', age=30");
        // if(req == 1){
        //     System.out.println("Student added successfully !");
        // }

    
        // /////////////////////////////insert with prepared statement
        PreparedStatement pstmt = con.prepareStatement("INSERT INTO students SET nom=?, prenom=?, age=?");
        pstmt.setString(1, "Khaldi");
        pstmt.setString(2, "Khalid");
        pstmt.setInt(3, 32);
        // pstmt.executeUpdate();


        ////////////////////////// closes
        res.close();
        con.close();
        stmt.close();
        pstmt.close();

    }
}