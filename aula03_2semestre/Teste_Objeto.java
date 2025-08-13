package aula03_2semestre;

import java.util.ArrayList;
import java.util.Scanner;

public class Teste_Objeto {

	public static void main(String[] args) {

		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		Scanner ler = new Scanner(System.in);

		ArrayList<String> informacoes1 = new ArrayList<String>();

		for (int i = 0; i <= 2; i++) {
			System.out.println("Preencha as informações da Pessoa 1: Nome, Endereço e Profissão");
			String info = ler.nextLine();
			informacoes1.add(info);
		}
		System.out.println("Agora a idade da Pessoa 1");
		int idade1 = ler.nextInt();
		ArrayList<String> informacoes2 = new ArrayList<String>();

		for (int i = 0; i <= 2; i++) {
			System.out.println("Preencha as informações da Pessoa 2: Nome, Endereço e Profissão");
			String info = ler.nextLine();
			informacoes2.add(info);
		}
		System.out.println("Agora a idade da Pessoa 2");
		int idade2 = ler.nextInt();
		// Pessoa 1
		pessoa1.setNome(informacoes1.get(0));
		pessoa1.setIdade(idade1);
		pessoa1.setEndereco(informacoes1.get(1));
		pessoa1.setProfissão(informacoes1.get(2));
		// pessoa2
		pessoa2.setNome(informacoes2.get(0));
		pessoa2.setIdade(idade2);
		pessoa2.setEndereco(informacoes2.get(1));
		pessoa2.setProfissão(informacoes2.get(2));
		// getPessoa1
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissão());

		System.out.println("");
		// getPessoa2
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissão());

		ler.close();
	}
}
