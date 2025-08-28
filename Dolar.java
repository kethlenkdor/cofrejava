package cofre;

//Classe que herda de moeda com extends, representa dolar
public class Dolar extends Moeda {

	// Construtor para a classe mae
	 public Dolar(double valor) {
	     super(valor);
	 }

	 // override indica que um método da subclasse está reescrevendo um metodo da superclasse
	 @Override
	 public void info() {
	     System.out.println("dólar: " + valor);
	 }

	 // Conversão do dolar para reais
	 @Override
	 public double converter() {
	     return this.valor*5.43; //no dia 26/08/25
	 }
}
