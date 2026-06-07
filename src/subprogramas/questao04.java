/*
4) Uma fábrica precisa embalar brinquedos em esferas de tamanhos
padronizados (10cm, 15cm, 20cm e 25cm).

Para cada lote informado, o programa deve:
- Receber as dimensões da caixa (largura, altura e profundidade);
- Calcular a diagonal da caixa;
- Determinar a menor esfera capaz de acomodar a caixa;
- Contabilizar a quantidade de brinquedos por tamanho de esfera;
- Informar os brinquedos que não podem ser embalados;
- Calcular o tamanho médio das caixas não embaladas;
- Registrar inclusões com quantidade de brinquedos incorreta.
*/

package subprogramas;

import java.text.DecimalFormat;
import java.util.Scanner;

public class questao04 {

	// Scanner para entrada de dados
	static Scanner s = new Scanner(System.in);

	// Formatação para valores decimais
	static DecimalFormat df = new DecimalFormat("####0.00");

	// Contadores de brinquedos por tamanho de esfera
	static int quant10 = 0;
	static int quant15 = 0;
	static int quant20 = 0;
	static int quant25 = 0;

	// Contadores de brinquedos fora do padrão
	static int quantFora = 0;
	static double somaFora = 0;
	static int contFora = 0;

	// Controle de inclusões inválidas
	static int qntIncorreta = 0;
	static int contadorInclusao = 0;
	static String inclusoesInvalidas = "";

	public static void main(String[] args) {

		// Repete até o usuário informar valor negativo na largura
		while (true) {

			contadorInclusao++;

			// Recebe as dimensões da caixa
			System.out.println("Informe a medida da largura da caixa(-1 para terminar).");
			double larg = s.nextDouble();

			// Encerra a entrada de dados
			if (larg < 0)
				break;

			System.out.println("Informe a medida da altura da caixa");
			double alt = s.nextDouble();

			System.out.println("Informe a medida da profundidade da caixa");
			double prof = s.nextDouble();

			System.out.println("Informe a quantidade de brinquedos deste lote");
			int quant = s.nextInt();

			// Verifica se a quantidade informada é inválida
			if (quant <= 0) {

				qntIncorreta++;

				inclusoesInvalidas += contadorInclusao + "ª inclusão\n";
			}

			// Processa os dados da caixa
			processa(larg, prof, alt, quant);
		}

		// Exibe os resultados finais
		imprime();
	}

	// Método que calcula a diagonal espacial da caixa
	// Fórmula: √(largura² + altura² + profundidade²)
	public static double calculaDiagonal(double l, double p, double a) {

		double somaQuadrados = Math.pow(l, 2)
				+ Math.pow(a, 2)
				+ Math.pow(p, 2);

		double md = Math.sqrt(somaQuadrados);

		return md;
	}

	// Método que determina a esfera adequada para a caixa
	public static void selecionaEsfera(double maiorDiagonal, int quantBrinquedos) {

		// Ignora quantidades inválidas
		if (quantBrinquedos <= 0) {
			return;
		}

		// Caixa não pode ser embalada
		if (maiorDiagonal > 25) {

			quantFora += quantBrinquedos;

			somaFora += maiorDiagonal;

			contFora++;

		}

		// Cabe em esfera de 25 cm
		else if (maiorDiagonal > 20) {

			quant25 += quantBrinquedos;

		}

		// Cabe em esfera de 20 cm
		else if (maiorDiagonal > 15) {

			quant20 += quantBrinquedos;

		}

		// Cabe em esfera de 15 cm
		else if (maiorDiagonal > 10) {

			quant15 += quantBrinquedos;

		}

		// Cabe em esfera de 10 cm
		else {

			quant10 += quantBrinquedos;
		}
	}

	// Método responsável por exibir os resultados finais
	public static void imprime() {

		System.out.println("Quant. de brinquedos em esferas de 10cm: " + quant10);
		System.out.println("Quant. de brinquedos em esferas de 15cm: " + quant15);
		System.out.println("Quant. de brinquedos em esferas de 20cm: " + quant20);
		System.out.println("Quant. de brinquedos em esferas de 25cm: " + quant25);
		System.out.println("Quant. de brinquedos que não podem ser embalados: " + quantFora);

		// Exibe a média das diagonais que não puderam ser embaladas
		if (contFora > 0) {

			System.out.println("Tam. médio das caixas que não serão embaladas: "
					+ df.format((double) somaFora / contFora));
		}

		// Exibe a quantidade de inclusões inválidas
		System.out.println("Quant. de quantidades incorretas: " + qntIncorreta);

		// Exibe quais inclusões foram inválidas
		if (qntIncorreta > 0) {

			System.out.println("Inclusões inválidas:");

			System.out.println(inclusoesInvalidas);
		}
	}

	// Método responsável pelo processamento dos dados
	public static void processa(double larg, double prof, double alt, int quant) {

		// Calcula a diagonal da caixa
		double maiorD = calculaDiagonal(larg, prof, alt);

		// Seleciona a esfera adequada
		selecionaEsfera(maiorD, quant);
	}
}