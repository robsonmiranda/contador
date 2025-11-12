package br.com.alura.contador;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ContadorApplication implements CommandLineRunner {
	/*
	Crie um novo projeto com Spring Boot, usando o site start.spring.io. Esse projeto será o contador, e funcionará na linha de comando.
	Você deve pedir para um usuário digitar um número e depois imprimir na tela uma contagem de 1 até o número digitado pelo usuário.

	Por exemplo, se o usuário digitar 5, deve aparecer no terminal 1 2 3 4 5 .
	 */
	public static void main(String[] args) {
		SpringApplication.run(ContadorApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Bem vindo ao contador!");
		System.out.println("----------------------");
		System.out.println("Digite um número para contagem: ");
		Scanner entrada = new Scanner(System.in);
		var numero = entrada.nextInt();
		for(int i = 1; i <= numero; i++){
			System.out.print(i + " ");
		}
	}
}
