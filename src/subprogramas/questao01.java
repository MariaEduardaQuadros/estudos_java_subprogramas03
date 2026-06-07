/*
1) Elabore um programa que, dado um tipo de forma geométrica,
calcule seu volume e escreva.

Além do cálculo dos volumes, o programa deve:
- Calcular a média geral dos volumes válidos;
- Informar a quantidade de cálculos realizados por figura;
- Informar a quantidade de cálculos inválidos.
*/

package subprogramas;

import java.util.Scanner;

public class questao01 {

	// Contador de cálculos inválidos
	static int contInvalido = 0;

	public static void main(String[] args) {

		// Scanner para entrada de dados
		Scanner s = new Scanner(System.in);

		// Variáveis para cálculo da média dos volumes
		int cont = 0;
		double soma = 0;

		// Contadores de cada figura geométrica
		int contCubo = 0;
		int contParalelepipedo = 0;
		int contCilindro = 0;
		int contEsfera = 0;
		int contCone = 0;

		// Pergunta inicial ao usuário
		System.out.println("Deseja calcular um volume? S/N");
		String calcular = s.next();

		// Enquanto o usuário desejar continuar
		while (calcular.equalsIgnoreCase("S")) {

			// Menu de opções
			System.out.println("Escolha qual forma deseja calcular: [1] Cubo [2] Paralelepipedo [3] Cilindro [4] Esfera [5] Cone");

			int tipo = s.nextInt();

			// Chama o método responsável pelo cálculo
			double result = calcula(tipo, s);

			// Verifica se houve erro nos dados informados
			if (result == -1) {

				System.out.println("Dados inválidos.");

			} else {

				System.out.println("Volume: " + result);

				// Acumula os volumes para cálculo da média
				soma += result;
				cont++;

				// Conta quantas vezes cada figura foi calculada
				if (tipo == 1) {
					contCubo++;
				} else if (tipo == 2) {
					contParalelepipedo++;
				} else if (tipo == 3) {
					contCilindro++;
				} else if (tipo == 4) {
					contEsfera++;
				} else if (tipo == 5) {
					contCone++;
				}
			}

			// Pergunta se deseja realizar outro cálculo
			System.out.println("Deseja calcular um volume? S/N");
			calcular = s.next();
		}

		// Calcula a média dos volumes válidos
		double media = calculaMedia(cont, soma);

		// Exibe os resultados finais
		System.out.println("Média geral dos volumes: " + media);

		System.out.println("Quantidade de cubos: " + contCubo);
		System.out.println("Quantidade de paralelepipedos: " + contParalelepipedo);
		System.out.println("Quantidade de cilindros: " + contCilindro);
		System.out.println("Quantidade de esferas: " + contEsfera);
		System.out.println("Quantidade de cones: " + contCone);

		System.out.println("Quantidade de cálculos inválidos: " + contInvalido);

		s.close();
	}

	// Método que calcula a média dos volumes válidos
	public static double calculaMedia(int cont, double soma) {

		// Evita divisão por zero
		if (cont == 0) {
			return 0;
		}

		return soma / cont;
	}

	// Método responsável por identificar a figura
	// e chamar o cálculo correspondente
	public static double calcula(int tipo, Scanner s) {

		// Cálculo do cubo
		if (tipo == 1) {

			System.out.println("Informe o comprimento do lado:");
			double lado = s.nextDouble();

			// Validação dos dados
			if (lado <= 0) {
				contInvalido++;
				return -1;
			}

			return calculaCubo(lado);

		}

		// Cálculo do paralelepípedo
		else if (tipo == 2) {

			System.out.println("Informe o comprimento:");
			double comp = s.nextDouble();

			System.out.println("Informe a largura:");
			double larg = s.nextDouble();

			System.out.println("Informe a altura:");
			double alt = s.nextDouble();

			// Validação dos dados
			if (comp <= 0 || larg <= 0 || alt <= 0) {
				contInvalido++;
				return -1;
			}

			return calculaParalelepipedo(comp, larg, alt);

		}

		// Cálculo do cilindro
		else if (tipo == 3) {

			System.out.println("Informe o raio:");
			double raio = s.nextDouble();

			System.out.println("Informe a altura:");
			double alt = s.nextDouble();

			// Validação dos dados
			if (raio <= 0 || alt <= 0) {
				contInvalido++;
				return -1;
			}

			return calculaCilindro(raio, alt);

		}

		// Cálculo da esfera
		else if (tipo == 4) {

			System.out.println("Informe o raio:");
			double raio = s.nextDouble();

			// Validação dos dados
			if (raio <= 0) {
				contInvalido++;
				return -1;
			}

			return calculaEsfera(raio);

		}

		// Cálculo do cone
		else if (tipo == 5) {

			System.out.println("Informe o raio:");
			double raio = s.nextDouble();

			System.out.println("Informe a altura:");
			double alt = s.nextDouble();

			// Validação dos dados
			if (raio <= 0 || alt <= 0) {
				contInvalido++;
				return -1;
			}

			return calculaCone(raio, alt);

		}

		// Caso a opção informada seja inválida
		else {

			contInvalido++;
			return -1;
		}
	}

	// Método que calcula o volume do cubo
	// Fórmula: lado³
	private static double calculaCubo(double lado) {

		return lado * lado * lado;
	}

	// Método que calcula o volume do paralelepípedo
	// Fórmula: comprimento * largura * altura
	private static double calculaParalelepipedo(double comp, double larg, double alt) {

		return comp * larg * alt;
	}

	// Método que calcula o volume do cilindro
	// Fórmula: π * r² * h
	private static double calculaCilindro(double raio, double alt) {

		return Math.PI * (raio * raio) * alt;
	}

	// Método que calcula o volume da esfera
	// Fórmula: (4/3) * π * r³
	private static double calculaEsfera(double raio) {

		return (4.0 / 3.0) * Math.PI * (raio * raio * raio);
	}

	// Método que calcula o volume do cone
	// Fórmula: (1/3) * π * r² * h
	private static double calculaCone(double raio, double alt) {

		return (1.0 / 3.0) * Math.PI * (raio * raio) * alt;
	}
}