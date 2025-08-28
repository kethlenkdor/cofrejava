// Classe Cofrinho/Principal
// Atributo -listaMoedas (privado)
// Metodos: + adicionar(Moeda), + remover(Moeda), + listagemMoedas(), + totalConvertido()

// Classe Abstrata Moeda
// Atributo: valor : double
// Métodos abstratos: + info(), + converter()

// Subclasses de Moeda: Dolar, Euro, Real
// Herança: Real, Dolar, Euro herdam de Moeda (classe abstrata)
// Polimorfismo: métodos info() e converter() sobrescritos em cada moeda

package cofre;

import java.util.Scanner;

// classe principal que mostra o menu e interage com o usuário
public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        int option = 0;

        while (option != 5) {
            System.out.println("\n** COFRE **");
            System.out.println("1- Adicionar moeda, 2- Remover moeda, 3- Listar moedas, "
            		+ "4- Calcular total r$, 5- Sair");
            System.out.print("Escolha uma opcao: ");
            option = teclado.nextInt();

            switch (option) {
                case 1: //adicionar moeda
                    System.out.println("Qual moeda deseja adicionar? 1-real ou 2-dolar ou 3-euro");
                    System.out.print("Escolha uma opcao: ");
                    int tipo = teclado.nextInt();
                    System.out.print("Digite o valor da moeda: ");
                    double valor = teclado.nextDouble();

                    Moeda moeda = null;
                    if (tipo == 1) moeda = new Real(valor);
                    else if (tipo == 2) moeda = new Dolar(valor);
                    else if (tipo == 3) moeda = new Euro(valor);

                    if (moeda != null) {
                        cofrinho.adicionar(moeda);
                        System.out.println("Moeda adicionada!");
                        try {
                            Thread.sleep(1000); // pausa 1 segundos
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    break;

                case 2://remover moeda
                	cofrinho.listagemMoedas();
                    System.out.println("Qual moeda deseja remover? 1-real ou 2-dolar ou 3-euro");
                    System.out.print("Escolha uma opcao: ");
                    tipo = teclado.nextInt();       
                    System.out.print("Digite o valor: ");
                    valor = teclado.nextDouble();

                    moeda = null;
                    if (tipo == 1) moeda = new Real(valor);
                    else if (tipo == 2) moeda = new Dolar(valor);
                    else if (tipo == 3) moeda = new Euro(valor);

                    if (moeda != null) {
                        cofrinho.remover(moeda);
                        System.out.println("Moeda removida!");
                    }
                    try {
                        Thread.sleep(1000); // pausa 1 segundos
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    break;

                case 3://listar moeda
                		cofrinho.listagemMoedas();
                    try {
                        Thread.sleep(2000); // pausa 2 segundos
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    break;

                case 4://total
                	System.out.printf("Total real: R$ %.2f\n", cofrinho.totalConvertido());
                    try {
                        Thread.sleep(2000); // pausa 1 segundos
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    break;

                case 5://encerrar
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        teclado.close();
    }
}

