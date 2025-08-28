package cofre;

//Classe que herda de moeda com extends, representa real
public class Real extends Moeda {

	 public Real(double valor) {
	     super(valor);
	 }
	
	 @Override
	 public void info() {
	     System.out.println("Real: " + valor);
	 }
	
	 @Override
	 public double converter() {
		 //valor atual, pois ja esta na moeda real
	     return this.valor;
	 }
}

