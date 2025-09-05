package excessoesExercicio;

import java.util.ArrayList;
import java.util.Scanner;

import excessoesPerson.CodigoInvalidoException;
import excessoesPerson.NomeInvalidoException;
import excessoesPerson.QtdEstoqueInvalidoException;

public class Sistema {

	private ArrayList<Produto> produtos;

	public Sistema() {
		this.produtos = new ArrayList<Produto>();
	}

	// modularizar
	public void adicionarProduto(Scanner scanner)
			throws NomeInvalidoException, CodigoInvalidoException, QtdEstoqueInvalidoException {
		System.out.println("Digite o nome do produto");
		String nome = scanner.nextLine();

		if (nome == null || nome.isBlank()) {
			throw new NomeInvalidoException("Nome inválido!");
		}

		System.out.println("Digite o codigo do produto");
		String codigo = scanner.nextLine();

		if (codigo == null || codigo.isBlank()) {
			throw new CodigoInvalidoException("Código inválido!");
		}

		System.out.println("Digite a cor do produto");
		String cor = scanner.nextLine();

		System.out.println("Digite a quantidade em estoque do produto");
		int qntEstoque = scanner.nextInt();
		scanner.nextLine();

		if (qntEstoque <= 0) {
			throw new QtdEstoqueInvalidoException("Quantidade estoque deve ser maior que 0");
		}

		System.out.println("Qual o produto você quer adicionar:");
		System.out.println("1- Móvel");
		System.out.println("2- Eletro");

		int opcao = scanner.nextInt();
		scanner.nextLine();

		if (opcao == 1) {
			adicionarMovel(scanner, codigo, nome, qntEstoque, cor);
		} else if (opcao == 2) {
			adicionarEletro(scanner, codigo, nome, qntEstoque, cor);
		}
	}

	private void adicionarMovel(Scanner scanner, String codigo, String nome, int estoque, String cor) {
		System.out.println("Digite o material:");
		String material = scanner.nextLine();
		Movel movel = new Movel(codigo, nome, estoque, cor, material);
		produtos.add(movel);
	}

	private void adicionarEletro(Scanner scanner, String codigo, String nome, int estoque, String cor) {
		System.out.println("Digite a voltagem:");
		int voltagem = scanner.nextInt();
		Eletro eletro = new Eletro(codigo, nome, estoque, cor, voltagem);
		produtos.add(eletro);
	}

	public void listar() {
		if (produtos.size() == 0) {
			System.out.println("Não há produtos cadastrados");
		} else {
			for (Produto produto : produtos) {
				System.out.println(produto.exibirInfo());
				System.out.println("__________");
			}
		}
	}

	public void buscar(Scanner scanner) {
		System.out.println("Digite um código:");
		String codigoProcurado = scanner.nextLine();
		for (int i = 0; i <= produtos.size() - 1; i++) {
			if (produtos.get(i).getCod().equals(codigoProcurado)) {
				System.out.println("Produto encontrado");
				System.out.println("Posição: " + i);
				return;
			}
		}
		System.out.println("Produto não encontrado");
	}

	public void remover(Scanner scanner) {
		System.out.println("Digite um código:");
		String codigoProcurado = scanner.nextLine();
		for (int i = 0; i <= produtos.size() - 1; i++) {
			if (produtos.get(i).getCod().equals(codigoProcurado)) {
				produtos.remove(i);
				System.out.println("Produto removido!");
				return;
			}
		}
		System.out.println("Produto não encontrado");
	}
}
