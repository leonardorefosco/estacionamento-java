
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static void main(String[] args) {

        try {

            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/estacionamento",
                "root",
                ""
            );

            System.out.println("Conectado!");

        } catch (Exception e) {

            System.out.println("Erro.");
            System.out.println(e);
        }
    }
}

