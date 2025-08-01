package desafiofluxo;

import java.util.Scanner;

public class Contador {
	public static void main(String[] args) {

		Scanner terminal = new Scanner(System.in);
		int parametroUm;
		int parametroDois;
		System.out.println("Digite o primeiro parâmetro");
		parametroUm = terminal.nextInt();
		System.out.println("Digite o segundo parâmetro");
		parametroDois = terminal.nextInt();
		
		try {
			//chamando o método contendo a lógica de contagem
			Contar.contar(parametroUm, parametroDois);
		
		}catch (ParametrosInvalidosException e) {
			System.out.println(e.getMessage());
		}
		
	}

}