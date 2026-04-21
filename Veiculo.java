
public class Veiculo {

    private String motor;
    private String transmissao;
    private String cor;
    private String rodas;

    

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public void setTransmissao(String transmissao) {
        this.transmissao = transmissao;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setRodas(String rodas) {
        this.rodas = rodas;
    }

    

    public String getMotor() {
        return motor;
    }

    public String getTransmissao() {
        return transmissao;
    }

    public String getCor() {
        return cor;
    }

    public String getRodas() {
        return rodas;
    }

    

    @Override
    public String toString() {
        return "+---------------------------------+" +
               "\n| Motor       : " + motor +
               "\n| Transmissao : " + transmissao +
               "\n| Cor         : " + cor +
               "\n| Rodas       : " + rodas +
               "\n+---------------------------------+";
    }
}
