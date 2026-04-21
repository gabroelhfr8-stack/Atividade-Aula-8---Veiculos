
public class CarroBuilder implements VeiculoBuilder {

    private Veiculo veiculo;

    public CarroBuilder() {
        this.veiculo = new Veiculo();
    }

    @Override
    public void construirMotor() {
        veiculo.setMotor("Motor 2.0 Turbo Flex");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Automatica 6 marchas");
    }

    @Override
    public void pintar() {
        veiculo.setCor("Preto Perolado");
    }

    @Override
    public void montarRodas() {
        veiculo.setRodas("4 rodas aro 17");
    }

    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }
}
