/*
2) Elabore um programa que receba diversos números inteiros
e verifique quais são números perfeitos.

O programa deverá:
- Exibir os divisores dos números perfeitos;
- Armazenar os números perfeitos e imperfeitos informados;
- Informar a quantidade de números perfeitos e imperfeitos;
- Exibir o maior número perfeito informado;
- Exibir o menor número imperfeito informado.
*/

package subprogramas;

import java.util.Scanner;

public class questao02 {

	public static void main(String[] args) {

		// Scanner para entrada de dados
		Scanner s = new Scanner(System.in);

		// Listas para armazenar os números informados
		String listaPerfeitos = "";
		String listaImperfeitos = "";

		// Contadores de números perfeitos e imperfeitos
		int qtdPerfeitos = 0;
		int qtdImperfeitos = 0;

		// Variáveis para armazenar o maior perfeito
		// e o menor imperfeito
		int maiorPerfeito = 0;
		int menorImperfeito = 0;

		// Pergunta inicial ao usuário
		System.out.print("Deseja informar um valor? S/N: ");
		String informar = s.next();

		// Enquanto o usuário desejar continuar
		while (informar.equalsIgnoreCase("S")) {

			// Recebe o valor informado
			System.out.print("Informe um valor: ");
			int valor = s.nextInt();

			// Verifica se o número é perfeito
			boolean perfeito = verifica(valor);

			// Caso seja perfeito
			if (perfeito) {

				listaPerfeitos += valor + " ";
				qtdPerfeitos++;

				// Atualiza o maior número perfeito
				if (valor > maiorPerfeito) {
					maiorPerfeito = valor;
				}

			}

			// Caso seja imperfeito
			else {

				listaImperfeitos += valor + " ";
				qtdImperfeitos++;

				// Atualiza o menor número imperfeito
				if (menorImperfeito == 0 || valor < menorImperfeito) {
					menorImperfeito = valor;
				}
			}

			// Pergunta se deseja informar outro valor
			System.out.print("Deseja informar um valor? S/N: ");
			informar = s.next();
		}

		// Exibe os resultados dos números perfeitos
		System.out.println("Quantidade de números perfeitos: " + qtdPerfeitos);
		System.out.println("Lista dos números perfeitos: " + listaPerfeitos);

		if (qtdPerfeitos > 0) {
			System.out.println("Maior número perfeito: " + maiorPerfeito);
		} else {
			System.out.println("Nenhum número perfeito informado.");
		}

		// Exibe os resultados dos números imperfeitos
		System.out.println("Quantidade de números imperfeitos: " + qtdImperfeitos);
		System.out.println("Lista dos números imperfeitos: " + listaImperfeitos);

		if (qtdImperfeitos > 0) {
			System.out.println("Menor número imperfeito: " + menorImperfeito);
		} else {
			System.out.println("Nenhum número imperfeito informado.");
		}

		s.close();
	}

	// Método que verifica se um número é perfeito
	public static boolean verifica(int valor) {

		// Armazena a soma dos divisores do número
		int soma = 0;

		// Armazena os divisores encontrados
		String divisores = "";

		// Procura todos os divisores próprios do número
		for (int i = 1; i < valor; i++) {

			if (valor % i == 0) {
				soma += i;
				divisores += i + " ";
			}
		}

		// Um número é perfeito quando a soma de seus divisores
		// próprios é igual ao próprio número
		if (soma == valor) {

			System.out.println("O valor " + valor + " é perfeito.");
			System.out.println("Divisores: " + divisores);

			return true;

		}

		// Caso contrário, é imperfeito
		else {

			System.out.println("O valor " + valor + " é imperfeito.");

			return false;
		}
	}
}