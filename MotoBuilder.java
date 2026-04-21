
public class MotoBuilder implements VeiculoBuilder {

    private Veiculo veiculo;

    public MotoBuilder() {
        this.veiculo = new Veiculo();
    }

    @Override
    public void construirMotor() {
        veiculo.setMotor("Motor Monocilindrico 300cc");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual 6 marchas");
    }

    @Override
    public void pintar() {
        veiculo.setCor("Azul Fosco");
    }

    @Override
    public void montarRodas() {
        veiculo.setRodas("2 rodas aro 17");
    }

    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }
}
