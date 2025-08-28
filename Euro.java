package cofre;


//Classe que herda de moeda com extends, representa euro
public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("euro: " + valor);
    }

    @Override
    public double converter() {
        return this.valor*6.32;//no dia 26/08/25
    }
    //aplicando conceitos de polimorfismo e herança 
}

