package cofre;

//abstrata, nao pode ser instanciada direto, apenas serve como modelo
public abstract class Moeda {
	protected double valor;

	//construtor: usado para criar a moeda com um valor
    public Moeda(double valor) { 
        this.valor = valor;
    }
    
    
    //para remover corretamente as moedas, tem que ser igual
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // compara os objetos
        if (obj == null || getClass() != obj.getClass()) return false; //se nao for igual

        Moeda outra = (Moeda) obj; //converter pois é igual
        return Double.compare(this.valor, outra.valor) == 0;
    }

    //cada moeda implementa o metodo
    public abstract void info();
    //cada moeda converte de acordo com sua formula
    public abstract double converter();
}
