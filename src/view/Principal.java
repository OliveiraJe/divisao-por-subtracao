package view;

import java.util.Scanner;

import controller.DivisaoPorSubtracaoController;

public class Principal {

	public static void main(String[] args) {
		DivisaoPorSubtracaoController divSub = new DivisaoPorSubtracaoController();
		Scanner leia = new Scanner(System.in);

		int dividendo = EntradaInteiro(leia, "Dividendo");
		int divisor = EntradaInteiro(leia, "Divisor");

		int res = divSub.resto(dividendo, divisor);

		System.out.println("O resto de " + dividendo + " / " + divisor + " é " + res);
		
		leia.close();
	}

	public static int EntradaInteiro(Scanner leia, String nomeVar) {
		
		System.out.println("Digite o valor de " + nomeVar + ": ");
		
		while (!leia.hasNextInt()) {
			System.out.println("'"+ leia.next() + "' não é um número inteiro. Digite novamente!");
			System.out.println("Digite o valor de " + nomeVar + ": ");
		}

		return leia.nextInt();
	}

}
