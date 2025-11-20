package atividades;

import java.util.Locale;
import java.util.Scanner;

public class atividade_1 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double x, y, area, preco_m, preco_t;
		//x = largura, y = comprimento
		
		 x = sc.nextDouble();
		 y = sc.nextDouble();
		 preco_m = sc.nextDouble();
		 
		 area = x * y;
		 preco_t = area * preco_m;
		 
		 System.out.printf("A area do terreno e: %.2f%n", area);
		 System.out.printf("O preco do terreno e: %.2f%n", preco_t);
		
		sc.close();
		
	}

}
