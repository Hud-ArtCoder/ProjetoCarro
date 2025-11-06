public class Main {
    public static void main(String[] args) {


        // Criação do objeto carro
        Carro meuCarro = new Carro("Toyota", "Corolla", "Prata");
        meuCarro.ligar();
        meuCarro.ligar();
        meuCarro.acelerar(5);
        meuCarro.acelerar(10);
        meuCarro.frear(2);
        meuCarro.exibirInformacoes();

    }
}