package aula03_2semestre;

public class Objeto_Animal {

	public static void main(String[] args) {

		Animal bezerro = new Animal();
		Animal vaca = new Animal();
		Animal cachorro = new Animal();
		Animal coelho = new Animal();
		Animal galinha = new Animal();
		Animal cabrito = new Animal();
		Animal coelhinho1 = new Animal();
		Animal coelhinho2 = new Animal();
		Animal pintinho = new Animal();

		vaca.setNome("mimosa");
		vaca.setSexo("feminino");
		vaca.setKilogramas(600);
		vaca.setRaca("nelore");

		bezerro.setNome("Lohan");
		bezerro.setSexo("macho");
		bezerro.setKilogramas(80);
		bezerro.setRaca("nelore");
		
		cachorro.setNome("Rex");
		cachorro.setSexo("Macho");
		cachorro.setKilogramas(40);
		cachorro.setRaca("Pastor Alemão");

		cabrito.setNome("Leonardo");
		cabrito.setSexo("Macho");
		cabrito.setKilogramas(30);
		cabrito.setRaca("Moxotó");
		
		coelho.setNome("Mai");
		coelho.setSexo("Femea");
		coelho.setKilogramas(4);
		coelho.setRaca("Holandes");

		coelhinho1.setNome("San");
		coelhinho1.setSexo("Femea");
		coelhinho1.setKilogramas(2);
		coelhinho1.setRaca("Holandes");
		
		coelhinho2.setNome("Sakuta");
		coelhinho2.setSexo("Femea");
		coelhinho2.setKilogramas(1.5);
		coelhinho2.setRaca("Holandes");
		
		galinha.setNome("Frangolina");
		galinha.setSexo("Femea");
		galinha.setKilogramas(1);
		galinha.setRaca("Chocadeira");
	
		pintinho.setNome("Frangolina");
		pintinho.setSexo("Femea");
		pintinho.setKilogramas(1);
		pintinho.setRaca("Chocadeira");

		System.out.println(vaca.getNome());
		System.out.println(vaca.getSexo());
		System.out.println(vaca.getKilogramas());
		System.out.println(vaca.getRaca());
		System.out.println();
		System.out.println(bezerro.getNome());
		System.out.println(bezerro.getSexo());
		System.out.println(bezerro.getKilogramas());
		System.out.println(bezerro.getRaca());
		System.out.println();
		System.out.println(cachorro.getNome());
		System.out.println(cachorro.getSexo());
		System.out.println(cachorro.getKilogramas());
		System.out.println(cachorro.getRaca());
		System.out.println();
		System.out.println(cabrito.getNome());
		System.out.println(cabrito.getSexo());
		System.out.println(cabrito.getKilogramas());
		System.out.println(cabrito.getRaca());
		System.out.println();
		System.out.println(coelho.getNome());
		System.out.println(coelho.getSexo());
		System.out.println(coelho.getKilogramas());
		System.out.println(coelho.getRaca());
		System.out.println();
		System.out.println(coelhinho1.getNome());
		System.out.println(coelhinho1.getSexo());
		System.out.println(coelhinho1.getKilogramas());
		System.out.println(coelhinho1.getRaca());
		System.out.println();
		System.out.println(coelhinho2.getNome());
		System.out.println(coelhinho2.getSexo());
		System.out.println(coelhinho2.getKilogramas());
		System.out.println(coelhinho2.getRaca());
		System.out.println();
		System.out.println(galinha.getNome());
		System.out.println(galinha.getSexo());
		System.out.println(galinha.getKilogramas());
		System.out.println(galinha.getRaca());
		System.out.println();
		System.out.println(pintinho.getNome());
		System.out.println(pintinho.getSexo());
		System.out.println(pintinho.getKilogramas());
		System.out.println(pintinho.getRaca());
		System.out.println();
	}

}
