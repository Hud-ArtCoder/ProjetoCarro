public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private boolean ligago;
    private int velocidade;
    private byte marcha;

    /// Construtor

    public Carro(String marca, String modelo, String cor){
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ligago = false;
        this.velocidade = 0;
        this.marcha = 0;
    }

    // Métodos Getters e Setters

    public String getMarca(){
        return this.marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public String setCor(String cor) {
        return this.cor = cor;
    }

    public boolean isLigago() {
        return this.ligago;
    }

    public int getVelocidade() {
        return this.velocidade;
    }

    // Métodos comportamentais (Ação do carro)

    public void ligar(){

    }
}
