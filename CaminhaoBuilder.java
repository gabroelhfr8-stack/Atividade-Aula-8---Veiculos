
public class CaminhaoBuilder implements VeiculoBuilder {

    private Veiculo veiculo;

    public CaminhaoBuilder() {
        this.veiculo = new Veiculo();
    }

    @Override
    public void construirMotor() {
        veiculo.setMotor("Motor Diesel V8 450cv");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual 12 marchas");
    }

    @Override
    public void pintar() {
        veiculo.setCor("Branco Solido");
    }

    @Override
    public void montarRodas() {
        veiculo.setRodas("6 rodas aro 22.5");
    }

    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }
}
