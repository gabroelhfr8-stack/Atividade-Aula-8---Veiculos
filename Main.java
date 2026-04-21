
public class Main {

    public static void main(String[] args) {

        Diretor diretor = new Diretor();

     
        System.out.println("=== Montando CARRO ===");
        diretor.setBuilder(new CarroBuilder());
        diretor.construir();
        Veiculo carro = diretor.getVeiculo();
        System.out.println(carro);

        
        System.out.println("\n=== Montando CAMINHAO ===");
        diretor.setBuilder(new CaminhaoBuilder());
        diretor.construir();
        Veiculo caminhao = diretor.getVeiculo();
        System.out.println(caminhao);

        
        System.out.println("\n=== Montando MOTO ===");
        diretor.setBuilder(new MotoBuilder());
        diretor.construir();
        Veiculo moto = diretor.getVeiculo();
        System.out.println(moto);
    }
}
