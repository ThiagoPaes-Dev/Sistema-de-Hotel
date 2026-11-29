import java.util.ArrayList;

public class Hotel {

    ArrayList<Quarto> quartos = new ArrayList<>();

    public void adicionarQuarto(Quarto quarto){
        quartos.add(quarto);
    }

    public void listarQuarto(){
        System.out.println("==========================");
        System.out.println("     Lista de Quartos");
        System.out.println("==========================");

        for(int i = 0; i < quartos.size(); i++) {
            System.out.println("Número: " + quartos.get(i).getNum());
            System.out.println("Tipo: " + quartos.get(i).getTipo());

            if (quartos.get(i).getDisponibilidade()) {
                System.out.println("Disponibildade: Disponível");
            } else {
                System.out.println("Disponibilidade: Indisponível");
            }
            System.out.println();
        }
    }

    public void reservarQuarto(int numeroQuarto){
        for(int i = 0; i < quartos.size(); i++){
            if (quartos.get(i).getNum() == numeroQuarto){
                quartos.get(i).setDisponibilidade(false);
                System.out.println("Quarto Reservado");
            }else{
                System.out.println("Quarto Indisponível");
            }
        }
        System.out.println("Quarto não encontrado");
    }

    public void cancelarReserva(int numeroQuarto){
        for(int i = 0; i < quartos.size(); i++){
            if (quartos.get(i).getNum() == numeroQuarto){
                quartos.get(i).setDisponibilidade(true);
                System.out.println("Quarto não estáva Reservado");
            }else{
                quartos.get(i).setDisponibilidade(true);
                System.out.println("Quarto Indisponível");
            }
        }
        return;
    }

}
