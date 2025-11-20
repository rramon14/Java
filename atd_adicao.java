package atividades;

import java.util.Scanner;
// exercício de adição

public class atd_adicao {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int x, y, soma;
		
		x = sc.nextInt();
		y = sc.nextInt();
		
		soma = x + y;
		
		System.out.println("Soma = "+soma);
		
		sc.close();
		
	}

}
