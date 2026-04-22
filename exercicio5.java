package aula11Switchcase;

import java.util.Scanner;

public class exercicio5 {

	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	
	System.out.println("Digite o ano: ");
	int ano = ler.nextInt();

    String resultado = ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
    		? "O ano " + ano + " é bissexto."
            : "O ano " + ano + " não é bissexto.";
   
    System.out.println(resultado);

	}
}

