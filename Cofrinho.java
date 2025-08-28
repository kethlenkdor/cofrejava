package cofre;

//para organizar os codigos com os metodos
//importa classe lista dinamica
import java.util.ArrayList; 

public class Cofrinho {
    private ArrayList<Moeda> listaMoedas = new ArrayList<>(); // cria atributo listaMoedas

    public void adicionar(Moeda mo) { //moeda é a classe e m o nome da variavel objeto
        listaMoedas.add(mo);
    }

    public void remover(Moeda mo) {
        listaMoedas.remove(mo);
    }
    
    public void listagemMoedas() {
        for (Moeda mo : listaMoedas) {//loop para percorrer a lista
            mo.info();//polimorfismo, cada moeda chama seu próprio método info()
        }
    }

    public double totalConvertido() {
        double tot = 0; //variavel que acumula as moedas 
        for (Moeda mo : listaMoedas) {
            tot += mo.converter();
        }
        return tot;
    }
}
