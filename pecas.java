package atividades;

import java.util.Locale;
import java.util.Scanner;

public class pecas {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int cd1, cd2, qtde1, qtde2;
		double preco1, preco2, total;
		
		cd1 = sc.nextInt();
		qtde1 = sc.nextInt();
		preco1 = sc.nextDouble();
		
		cd2 = sc.nextInt();
		qtde2 = sc.nextInt();
		preco2 = sc.nextDouble();
		
		total = (qtde1 * preco1) + (qtde2 * preco2);
		
		System.out.printf("VALOR A PAGAR: R$%.2f%n", total);
		
		sc.close();
		
	}

}
