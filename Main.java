
import java.sql.Connection;
import java.util.Scanner;
import java.sql.PreparedStatement;

public class Main{
    public static void main(String[] args){

        Scanner ler = new Scanner(System.in);

        Connection conn = Conexao.conectar();

        String vagas[] = new String[10];
    
        int op;

        while(true){

            System.out.println("Estacionamento REFOSCO");
            System.out.println("------------------------");
            System.out.println("Escolha sua opção.");
            System.out.println("1 - Estacionar");
            System.out.println("2 - Retirar");
            System.out.println("3 - Olhar vagas");
            System.out.println("4 - Sair");
            op = ler.nextInt();

            if(op == 1){

                System.out.println("Você escolheu estacionar, escolha vagas de 0 a 9.");

                int vaga = ler.nextInt();

                while(true){

                    if(vaga>=0 && vaga<=9){
                        break;
                    }

                    System.out.println("Valor incorreto, tente novamente.");
                    System.out.println("Local que deseja estacionar: ");
                    vaga = ler.nextInt();

                }

                if(vagas[vaga]==null){

                    System.out.println("Digite sua placa para estacionar; ");
                    ler.nextLine();
                    String placa;

                    while(true){

                        placa = ler.nextLine();

                        if(placa.length() != 7){
                            System.out.println("Placa inválida, tente novamente.");
                            continue;
                        }
                        else{

                            int i;

                            for(i = 0; i<3; i++){
                                char c = placa.charAt(i);

                                if(Character.isDigit(c)){
                                    System.out.println("Placa inválida, tente novamente.");
                                    break;
                                }
                            }
                            for(i=3; i<placa.length(); i++){
                                char d = placa.charAt(i);

                                if(Character.isLetter(d)){
                                    System.out.println("Placa inválida, tente novamente.");
                                    break;
                                }
                            }
                        }
                        break;
                    }
                    vagas[vaga] = placa;
                }
            }
            else if(op == 2){

                System.out.println("Digite a placa do seu carro: ");
                String retirar_placa;
                int vaga2;
                while(true){
                    ler.nextLine();
                    retirar_placa = ler.nextLine();
                    boolean exist = false;
        
                    for(int i = 0; i<10; i++){
                        if(retirar_placa.equals(vagas[i])){
                        vaga2 = i;
                        exist = true;
                        break;
                        }
                    }

                    if(exist == true){
                        break;
                    }
                    System.out.println("Placa inválida, tente novamente digitar sua placa: ");
                }

                vagas[vaga2] = null;

                System.out.println("Carro liberado, até mais...");
                
            }

            else if(op == 3){
                for(int z = 0; z<10; z++){
                    if(vagas[z]==null){
                        System.out.printf("vaga %d = Liberado\n", z);
                    }
                    else{
                        System.out.printf("vaga %d = %s \n", z, vagas[z]);
                    }
                }
            }
            else if(op == 4){
                System.out.println("Ate logo volte!!!");
                break;
            }
            else{
                System.out.println("Valor inválido, apenas 1, 2, 3 e 4");
            }
        }
        
    }
}
    

