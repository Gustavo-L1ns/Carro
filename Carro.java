package UNIDADE_2;

public class Carro {

    String cor;
    String tipo;
    String placa;
    int numPortas;

//declaração de métodos
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
        //THIS MOSTRA QUE A VARIAVEL PERTENCE A CLASSE E NÃO AO MÉTODO.
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(int numPortas) {
        this.numPortas = numPortas;
    }
    
}
