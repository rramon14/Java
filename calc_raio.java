package atividades;

import java.util.Locale;
import java.util.Scanner;

public class calc_raio {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double pi, raio, area;
		pi = 3.14159;
		
		raio = sc.nextDouble();
		raio = Math.pow(raio, 2);
		area = pi *raio;
		
		System.out.printf("A = %.4f%n", area);
		sc.close();
	}

}
