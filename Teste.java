package UNIDADE_2;

public class Teste {

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.setCor("Preto");
        carro1.setTipo("SUV");
        carro1.setPlaca("IHJ1234");
        carro1.setNumPortas(5);
        
        System.out.println("A cor do carro1 é " + carro1.getCor());
        System.out.println("O tipo do carro1 é " + carro1.getTipo());
        System.out.println("A placa do carro1 é " + carro1.getPlaca());
        System.out.println("O carro1 tem " + carro1.getNumPortas() + " portas ");
    }
}
