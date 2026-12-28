import java.sql.Connection;

import com.mysql.cj.jdbc.MysqlDataSource;

public class Connexion {
    MysqlDataSource ds = new MysqlDataSource();
    ds.setURL("jdbc:mysql://localhost:3306/java_jee_db_cours");
    ds.setUser("root");
    ds.setPassword("");
    Connection conn = ds.getConnection();
}
