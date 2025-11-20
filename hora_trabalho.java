package atividades;

import java.util.Locale;
import java.util.Scanner;

public class hora_trabalho {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		int number, horas;
		double salary, salaryWorker;
		
		number = sc.nextInt();
		horas = sc.nextInt();
		salary = sc.nextDouble();
		
		salaryWorker = horas * salary;
		
		System.out.println("NUMBER = "+number);
		System.out.printf("SALARY = U$ %.2f%n", salaryWorker);
		
		
		sc.close();
	}

}
