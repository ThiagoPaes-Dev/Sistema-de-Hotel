public class Quarto {

    private int num;
    private String tipo;
    private boolean disponibilidade;

    public Quarto(int num, String tipo){
        this.num = num;
        this.tipo = tipo;
        this.disponibilidade = true;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
}
