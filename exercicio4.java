package aula11Switchcase;

import java.util.Scanner;

public class exercicio4 {

	public static void main(String[] args) {
	
		Scanner ler = new Scanner(System.in);
		double funcionario;
		
		System.out.println("Informe a quantidade de anos de empresa do funcionário: ");
		funcionario = ler.nextDouble();
		
		String mensagem = funcionario >= 3 ? ("O funcionário deve receber 7% de bônus ") : ("O funcionário deve receber apenas 5% de bônus");
		System.out.println(mensagem);

	}

}
