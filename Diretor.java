
public class Diretor {

    private VeiculoBuilder builder;

    public void setBuilder(VeiculoBuilder builder) {
        this.builder = builder;
    }

    
    public void construir() {
        builder.construirMotor();
        builder.construirTransmissao();
        builder.pintar();
        builder.montarRodas();
    }

    public Veiculo getVeiculo() {
        return builder.getVeiculo();
    }
}
