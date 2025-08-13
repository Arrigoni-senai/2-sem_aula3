package aula03_2semestre;

import java.util.Scanner;

public class Objeto_Pessoa {

	public static void main(String[] args) {

		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		Scanner ler = new Scanner(System.in);
		
		// Pessoa 1
		pessoa1.setNome("Leonardo");
		pessoa1.setIdade(16);
		pessoa1.setEndereco("Lago dos Ipes");
		pessoa1.setProfissão("Mecanico");
		pessoa1.setCpf("456 654 564 89");
		pessoa1.setRg("4723562752-X");
		// pessoa2
		pessoa2.setNome("Arrigoni");
		pessoa2.setIdade(17);
		pessoa2.setEndereco("Vila Mazzei");
		pessoa2.setProfissão("Desenvolvedor FS");
		pessoa2.setCpf("543 786 678 98");
		pessoa2.setRg("53785634756-X");
		// getPessoa1
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissão());
		System.out.println(pessoa1.getCpf());
		System.out.println(pessoa1.getRg());

		System.out.println("");
		// getPessoa2
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissão());
		System.out.println(pessoa2.getCpf());
		System.out.println(pessoa2.getRg());
		
		ler.close();
	}
}
