import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel();
        boolean stop = true;
        int num;

        while(stop){
            System.out.println("==============================");
            System.out.println("       Sistema de Hotel");
            System.out.println("==============================");

            System.out.println("[1] - Cadastrar Quarto");
            System.out.println("[2] - Listar Quarto");
            System.out.println("[3] - Reservar Quarto");
            System.out.println("[4] - Canselar Reserva");
            System.out.println("[0] - Sair");
            System.out.println("Digite a opção que deseja escolher: ");

            int opcao = scanner.nextInt();

            switch(opcao){
                case 1:
                    System.out.println("Digite o número do quarto: ");
                    num = scanner.nextInt();

                    System.out.println("Escolha o tipo de quarto: ");
                    System.out.println("1 - Simples");
                    System.out.println("2 - Duplo");
                    System.out.println("3 - Luxo");

                    int tipoOpcao = scanner.nextInt();
                    String tipo = "";

                    if(tipoOpcao == 1){
                        tipo = "Simples";
                    }else if(tipoOpcao == 2){
                        tipo = "Duplo";
                    } else if(tipoOpcao == 3){
                        tipo = "Luxo";
                    }else{
                        System.out.println("Tipo inválido");
                        System.out.println("Tente novamente o cadastro");
                        continue;
                    }

                    Quarto q = new Quarto(num, tipo);
                    hotel.adicionarQuarto(q);
                    break;
                case 2:
                    hotel.listarQuarto();
                    break;
                case 3:
                    System.out.println("Digite o número do quarto: ");
                    num = scanner.nextInt();
                    hotel.reservarQuarto(num);
                    break;
                case 4:
                    System.out.println("Digite o número do quarto: ");
                    num = scanner.nextInt();
                    hotel.cancelarReserva(num);
                    break;
                case 0:
                    System.out.println("Programa Finalizando!! ");
                    stop = false;
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }
        }
        scanner.close();
    }
}