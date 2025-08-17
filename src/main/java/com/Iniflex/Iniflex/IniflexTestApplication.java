package com.Iniflex.Iniflex;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IniflexTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(IniflexTestApplication.class, args);
		Scanner sc = new Scanner(System.in);
		CLICommands cli = new CLICommands();
		int command = -1;
		int salarioMinimo = 1212;

		System.out.println("Teste Prático: Abaixo estão todas as ações solicitadas, insira o número solicitado para executar.");
		System.out.println("0 - Sair");
		System.out.println("1 - Inserir todos os funcionários");
		System.out.println("2 - Remover o funcionário “João” da lista");
		System.out.println("3 - Imprimir todos os funcionários com todas suas informações");
		System.out.println("4 - atualizar a lista de funcionários com novo valor");
		System.out.println("5 - Agrupar os funcionários por função");
		System.out.println("6 - Imprimir os funcionários, agrupados por função");
		System.out.println("7 - Imprimir os funcionários que fazem aniversário no mês 10 e 12");
		System.out.println("8 - Imprimir o funcionário com a maior idade");
		System.out.println("9 - Imprimir os funcionários que fazem aniversário no mês 10 e 12");
		System.out.println("10 - Imprimir a lista de funcionários por ordem alfabética");
		System.out.println("11 - Imprimir o total dos salários dos funcionários");
		System.out.println("12 - Imprimir quantos salários mínimos ganha cada funcionário. Salário mínimo: R$" + salarioMinimo);
		

		while(command != 0){
			command = sc.nextInt();
			if(command == 0){
				break;
			}

			switch (command) {
				case 1:
					
					break;
				case 2:
					
					break;
			
				default:
					System.out.println("Comando inválido");
					break;
			}

		}
		sc.close();
	}
}

class CLICommands {
	List<Funcionario> funcionarios = new ArrayList<>();

	public void run() {
		funcionarios.add(new Funcionario("", 20, "Administrador", 1290.00));
		funcionarios.add(new Funcionario("Maria", 30, "Gerente", 4500.00));
		funcionarios.add(new Funcionario("Ana", 19, "Gerente", 4500.00));
		funcionarios.add(new Funcionario("Maria", 30, "Gerente", 4500.00));
		funcionarios.add(new Funcionario("Maria", 30, "Gerente", 4500.00));
		
		funcionarios.forEach(System.out::println);
	}

	public void updateAllSalaries(){

	}
	
}
