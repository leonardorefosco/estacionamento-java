import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        Connection conn = Conexao.conectar();

        int op;

        while(true){

            System.out.println("\nEstacionamento SEGURO");
            System.out.println("------------------------");
            System.out.println("1 - Estacionar");
            System.out.println("2 - Retirar");
            System.out.println("3 - Olhar vagas");
            System.out.println("4 - Sair");

            op = ler.nextInt();

            // ---------------- ESTACIONAR ----------------
            if(op == 1){

                System.out.println("Digite a vaga (0 a 9):");
                int vaga = ler.nextInt();

                System.out.println("Digite a placa:");
                ler.nextLine();
                String placa = ler.nextLine();

                try {

                    // verifica se vaga já existe
                    String check = "SELECT * FROM veiculos WHERE vaga = ?";
                    PreparedStatement psCheck = conn.prepareStatement(check);
                    psCheck.setInt(1, vaga);

                    ResultSet rs = psCheck.executeQuery();

                    if(rs.next()){
                        System.out.println("Vaga ocupada!");
                    } else {

                        String sql = "INSERT INTO veiculos (placa, vaga) VALUES (?, ?)";

                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, placa);
                        ps.setInt(2, vaga);

                        ps.execute();

                        System.out.println("Carro estacionado!");
                    }

                } catch(Exception e){
                    System.out.println(e);
                }
            }

            // ---------------- RETIRAR ----------------
            else if(op == 2){

                System.out.println("Digite a placa:");
                ler.nextLine();
                String placa = ler.nextLine();

                try {

                    String sql = "DELETE FROM veiculos WHERE placa = ?";

                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, placa);

                    int linhas = ps.executeUpdate();

                    if(linhas > 0){
                        System.out.println("Carro removido!");
                    } else {
                        System.out.println("Placa não encontrada!");
                    }

                } catch(Exception e){
                    System.out.println(e);
                }
            }

            // ---------------- LISTAR ----------------
            else if(op == 3){

                try {

                    String sql = "SELECT * FROM veiculos";
                    PreparedStatement ps = conn.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery();

                    System.out.println("\nVAGAS:");

                    while(rs.next()){
                        System.out.println(
                            "Vaga " + rs.getInt("vaga") +
                            " - Placa " + rs.getString("placa")
                        );
                    }

                } catch(Exception e){
                    System.out.println(e);
                }
            }

            // ---------------- SAIR ----------------
            else if(op == 4){
                System.out.println("Saindo...");
                break;
            }

            else{
                System.out.println("Opção inválida");
            }
        }
    }
}