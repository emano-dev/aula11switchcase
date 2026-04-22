package aula11Switchcase;

import java.util.Scanner;

public class exercicio3 {

	public static void main(String[] args) {
	
	double a;
	
	Scanner ler = new Scanner(System.in);
	
	System.out.print("Informe um valor: ");
	a = ler.nextDouble();
	
	String mensagem = a % 5 == 0 ? ("O número " + a + " é multiplo de 5") : ("O número " + a + " não é multiplo de 5");	System.out.println(mensagem);
	
	
	}

}
