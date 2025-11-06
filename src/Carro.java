public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private boolean ligado;
    private int velocidade;
    private byte marcha;

    /// Construtor

    public Carro(String marca, String modelo, String cor){
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ligado = false;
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
        return this.ligado;
    }

    public int getVelocidade() {
        return this.velocidade;
    }

    // Métodos comportamentais (Ação do carro)

    public void ligar(){
        if (!this.ligado){
            this.ligado = true;
            System.out.println("O Crro foi desligado");

        } else{
            System.out.println("O carro ja está ligado");
        }
    }

    public void desligar(){
        if ( this.ligado && this.velocidade == 0){
            this.ligado = false;
            System.out.println("O carro foi desligado");

        }else if (this.velocidade > 0) {
            System.out.println("Pare o carro antes de desligar!");
        } else {
            System.out.println("O carro já está desligado.");
        }
    }

    public void acelerar(int incremento) {
        if (this.ligado) {
            this.velocidade += incremento;
            if(this.velocidade>0 && this.velocidade<20){
                this.marcha = 1;
            } else if (this.velocidade>=20 && this.velocidade<=30) {
                this.marcha = 2;
            } else{
                this.marcha = 0;
            }
            System.out.println("Acelerando... Velocidade atual: " + this.velocidade + " km/h");
        } else {
            System.out.println("Não é possível acelerar com o carro desligado!");
        }
    }

    public void frear(int decremento) {
        if (this.velocidade > 0) {
            this.velocidade -= decremento;
            if (this.velocidade < 0) {
                this.velocidade = 0;
            }
            System.out.println("Freando... Velocidade atual: " + this.velocidade + " km/h");
        } else {
            System.out.println("O carro já está parado.");
        }
    }

    // Métodos para exibir informações
    public void exibirInformacoes() {
        System.out.println("=== Informações do Carro ===");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("Ligado: " + (this.ligado ? "Sim" : "Não"));
        System.out.println("Velocidade atual: " + this.velocidade + " km/h");
        System.out.println("Marcha: " + this.marcha);

        System.out.println("============================");
    }


}
