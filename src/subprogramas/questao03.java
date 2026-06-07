/*
3) Elabore um programa que receba a massa inicial de um material
radioativo e calcule o tempo necessário para que sua massa seja
menor ou igual a 0,5 grama.

Sabendo que:
- A cada 50 segundos a massa é reduzida à metade;
- O programa deve informar a massa final e o tempo total;
- Deve calcular o tempo médio dos materiais informados;
- Deve identificar o material que levou mais tempo e menos tempo
para atingir a massa mínima.
*/

package subprogramas;

import java.util.Scanner;

public class questao03 {

	public static void main(String[] args) {

		// Scanner para entrada de dados
		Scanner s = new Scanner(System.in);

		// Contador de materiais informados
		int somaMateriais = 0;

		// Acumulador dos tempos para cálculo da média
		int somaTempos = 0;

		// Armazena o nome do material com maior tempo
		String nomeMaiorTempo = "";

		// Armazena o maior tempo encontrado
		int maiorTempo = 0;

		// Armazena o nome do material com menor tempo
		String nomeMenorTempo = "";

		// Inicializado com o maior valor possível
		// para facilitar a busca do menor tempo
		int menorTempo = Integer.MAX_VALUE;

		// Pergunta inicial ao usuário
		System.out.println("Deseja informar um material? S/N");
		String informa = s.next();

		// Enquanto o usuário desejar continuar
		while (informa.equalsIgnoreCase("S")) {

			// Recebe os dados do material
			System.out.println("Informe o nome do material: ");
			String nome = s.next();

			System.out.println("Qual a massa inicial (em g) do material: ");
			double massaInicial = s.nextDouble();

			// Calcula o tempo necessário para atingir a massa mínima
			int tempo = calculaTempo(massaInicial);

			// Verifica se é o maior tempo encontrado
			if (tempo > maiorTempo) {
				maiorTempo = tempo;
				nomeMaiorTempo = nome;
			}

			// Verifica se é o menor tempo encontrado
			if (tempo < menorTempo) {
				menorTempo = tempo;
				nomeMenorTempo = nome;
			}

			// Calcula a massa final do material
			double massaFinal = calculaMassaFinal(massaInicial);

			// Acumula os tempos para cálculo da média
			somaTempos += tempo;

			// Converte os segundos em horas, minutos e segundos
			int horas = tempo / 3600;
			int restoHoras = tempo % 3600;

			int minutos = restoHoras / 60;
			int segundos = restoHoras % 60;

			// Exibe os resultados do material
			System.out.println("A massa inicial é " + massaInicial + "g");
			System.out.println("A massa final é " + massaFinal + "g");
			System.out.println("Tempo total: " + horas + "h " + minutos + "min " + segundos + "s");

			// Pergunta se deseja informar outro material
			System.out.println("Deseja informar um material? S/N");
			informa = s.next();

			// Incrementa a quantidade de materiais processados
			somaMateriais++;
		}

		// Calcula e exibe o tempo médio
		if (somaMateriais > 0) {

			double media = (double) somaTempos / somaMateriais;

			System.out.println("O tempo médio dos materiais informados foi: "
					+ media + " segundos.");

		} else {

			System.out.println("Nenhum material foi informado.");
		}

		// Exibe o material que levou mais tempo
		System.out.println("O material que levou mais tempo para alcançar a massa mínima foi "
				+ nomeMaiorTempo + " com tempo " + maiorTempo);

		// Exibe o material que levou menos tempo
		System.out.println("O material que levou menos tempo para alcançar a massa mínima foi "
				+ nomeMenorTempo + " com tempo " + menorTempo);

		s.close();
	}

	// Método que calcula o tempo necessário para que
	// a massa fique menor ou igual a 0,5g
	public static int calculaTempo(double massaInicial) {

		double massa = massaInicial;
		int tempo = 0;

		// A cada 50 segundos a massa é reduzida pela metade
		while (massa > 0.5) {
			massa = massa / 2;
			tempo += 50;
		}

		return tempo;
	}

	// Método que calcula a massa final do material
	public static double calculaMassaFinal(double massaInicial) {

		double massa = massaInicial;

		// Reduz a massa pela metade até atingir 0,5g ou menos
		while (massa > 0.5) {
			massa = massa / 2;
		}

		return massa;
	}
}