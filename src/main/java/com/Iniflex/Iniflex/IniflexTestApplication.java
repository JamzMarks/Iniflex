package com.Iniflex.Iniflex;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.Iniflex.Iniflex.model.Funcao;

@SpringBootApplication
public class IniflexTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(IniflexTestApplication.class, args);
		Scanner sc = new Scanner(System.in);
		CLICommands cli = new CLICommands();
		int command = -1;
		double salarioMinimo = 1212.00;

		System.out.println("Teste Prático: Abaixo estão todas as ações solicitadas, insira o número solicitado para executar.");
		System.out.println("0 - Sair");
		System.out.println("1 - Inserir todos os funcionários");
		System.out.println("2 - Remover o funcionário 'João' da lista");
		System.out.println("3 - Imprimir todos os funcionários com todas suas informações");
		System.out.println("4 - atualizar a lista de funcionários com novo valor de aumento de salário");

		System.out.println("5 - Imprimir os funcionários, agrupados por função");
		System.out.println("6 - Imprimir os funcionários que fazem aniversário no mês 10 e 12");
		System.out.println("7 - Imprimir o funcionário com a maior idade");
		System.out.println("8 - Imprimir a lista de funcionários por ordem alfabética");

		System.out.println("9 - Imprimir o total dos salários dos funcionários");
		System.out.println("10 - Imprimir quantos salários mínimos ganha cada funcionário. Salário mínimo: R$" + salarioMinimo);
		
		// String local = LocalDateTime.().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		while(command != 0){
			command = sc.nextInt();
			if(command == 0){
				break;
			}

			switch (command) {
				case 1:
					cli.insertFuncionarios();
					break;
				case 2:
					cli.removeFuncionario("João");
					break;
				case 3:
					cli.printFuncionarios();
					break;
				case 4:
					cli.updateAllSalaries(0.10);
					break;
				case 5:
					cli.printFuncionarios();
					break;
				case 6:
					cli.printPorMes(10);
					break;
				case 7:
					cli.printFuncionarios();
					break;
				case 8:
					cli.printFuncionariosOrdemAlfabetica();
					break;
				case 9:
					cli.printTotalSalarioFuncionarios();
					break;
				case 10:
					cli.printQtdSalariosMinimos(salarioMinimo);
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

	private void printFuncionario(Funcionario funcionario){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.printf("%-15s %-25s %-20s R$ %-10.2f%n",
                    funcionario.getNome(),
                    funcionario.getDataNascimento().format(formatter),
                    funcionario.getFuncao(),
                    funcionario.getSalario());
	}
	private void printCabecalho(){
		System.out.printf("%-15s %-25s %-20s %-10s%n", "Nome", "Data de Nascimento", "Função", "Salário");
        System.out.println("-".repeat(70));
	}

	/**
    	* Insere uma séria de funcionários na Lista **funcionários** declarada internamente na classe
	*/
	public void insertFuncionarios() {
		List<Funcionario> novosFuncionarios = List.of(
			new Funcionario("Maria", 18, 10, 2000, Funcao.OPERADOR, 2009.44),
			new Funcionario("João", 12, 5, 1990, Funcao.OPERADOR, 2284.38),
			new Funcionario("Caio", 2, 5, 1961, Funcao.COORDENADOR, 9836.14),
			new Funcionario("Miguel", 14, 10, 1988, Funcao.DIRETOR, 19119.88),
			new Funcionario("Alice", 5, 1, 1995, Funcao.RECEPCIONISTA, 2234.68),
			new Funcionario("Heitor", 19, 11, 1999, Funcao.OPERADOR, 1582.72),
			new Funcionario("Arthur", 31, 3, 1993, Funcao.CONTADOR, 4071.84),
			new Funcionario("Laura", 8, 7, 1994, Funcao.GERENTE, 3017.45),
			new Funcionario("Heloísa", 24, 5, 2003, Funcao.ELETRICISTA, 1606.85),
			new Funcionario("Helena", 2, 9, 1996, Funcao.GERENTE, 2799.93)
		);
		funcionarios.addAll(novosFuncionarios);
		System.out.println("Funcionários inseridos");
	}

	/**
    	* Imprime uma lista com os funcionários.
	*/
	public void printFuncionarios(){
		printCabecalho();
		funcionarios.forEach(func -> printFuncionario(func));
	}

	/**
    	* Remoção de um usuário pelo nome em sua primeira ocorrência.
		@param nome Nome do funcionário a ser removido.
	*/
	public void removeFuncionario(String nome){
		funcionarios.removeIf(func -> func.getNome().equals(nome));
		System.out.printf("Funcionario: %s removido", nome);
	}

	/**
	 * Atualiza o salário de todos os funcionários e imprime a lista dos funcionários.
    	* @param porcentagem Porcentagem em double para atualização.
	*/
	public void updateAllSalaries(double porcentagem){
		funcionarios.forEach(funcionario -> funcionario.setSalario(porcentagem));
		System.out.println("Salários atualizados");
		printFuncionarios();
	}

	/**
    	* Imprime em uma nova Lista os funcionários por ordem alfabética. Não alterando a Lista original.
	*/
	public void printFuncionariosOrdemAlfabetica(){
		List<Funcionario> funcionariosOrdenados = new ArrayList<>(funcionarios);
		funcionariosOrdenados.sort(Comparator.comparing(Funcionario::getNome)); 
		System.out.println("Lista ordenada");
		printCabecalho();
		funcionariosOrdenados.forEach(func -> printFuncionario(func));
	}

	/**
    	* @param args Modifica a lista para ordenação em ordem alfabetica o atributo **Nome** 
	*/
	public void printFuncionariosPorFuncao(){
		Map<Funcao, List<Funcionario>> funcionariosPorFuncao = new HashMap<>();
		for(Funcionario funcionario: funcionarios){
			if(!funcionariosPorFuncao.containsKey(funcionario.getFuncao())){
				funcionariosPorFuncao.put(null, new ArrayList<Funcionario>());
			}
			// funcionariosPorFuncao.computeIfAbsent(func.getFuncao(), f -> new ArrayList<>().add(func))
		}


	}

	/**
	 * Imprime o valor total de salários de todos os funcionários somados.
	*/
	public void printTotalSalarioFuncionarios(){
		BigDecimal salarios = BigDecimal.ZERO;
		for(Funcionario funcionario: funcionarios){
			salarios = salarios.add(funcionario.getSalario());
		}
		System.out.println("Valor total dos salários dos funcionários: R$" + salarios);
	}

	/**
	 * Imprime a quantidade de salários mínimos de cada funcionário.
	 *
	 * @param salarioMinimo Salário mínimo em double.
	*/
	public void printQtdSalariosMinimos(double salarioMinimo){
		System.out.printf("%-15s %-30s", "Nome", "Quantidade Salários Minimos");
		System.out.println();
		System.out.println("-".repeat(45));

		for(Funcionario funcionario: funcionarios){
			double qtd = funcionario.getSalario().doubleValue() / salarioMinimo;
			System.out.printf("%-15s %-30.2f%n", funcionario.getNome(), qtd );
		}
		
	}

	/**
	 * Imprime funcionários que fazem aniversário no meses passados por parametro. 
	 *
	 * @param mes Salário mínimo em double.
	*/
	public void printPorMes(int mes){
		System.out.printf("funcionários que fazem aniversário no mês %d e 12.", mes);
		printCabecalho();
		for(Funcionario funcionario: funcionarios){
			Month mesFuncionario = funcionario.getDataNascimento().getMonth();
			if(mesFuncionario.getValue() == mes){
				printFuncionario(funcionario);
			}
		}
	}
}
