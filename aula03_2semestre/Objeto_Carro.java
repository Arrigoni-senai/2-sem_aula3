package aula03_2semestre;

public class Objeto_Carro {

	public static void main(String[] args) {

	Carro carro1 = new Carro();	
	Carro carro2 = new Carro();	
	Carro carro3 = new Carro();	
	Carro carro4 = new Carro();	
		
	carro1.setMarca("fiat");	
	carro1.setPotencia_cavalos(120);	
	carro1.setCor("azul");	
	carro1.setPortas(4);	
	
	carro2.setMarca("chevrolet");	
	carro2.setPotencia_cavalos(80);	
	carro2.setCor("vermelho");	
	carro2.setPortas(4);	
	
	carro3.setMarca("mercedes");	
	carro3.setPotencia_cavalos(220);	
	carro3.setCor("amarelo");	
	carro3.setPortas(4);	
	
	carro4.setMarca("fiat");	
	carro4.setPotencia_cavalos(110);	
	carro4.setCor("cinza");	
	carro4.setPortas(4);	
	
System.out.println(carro1.getMarca());
System.out.println(carro1.getPotencia_cavalos());
System.out.println(carro1.getCor());
System.out.println(carro1.getPortas());
			System.out.println();
System.out.println(carro2.getMarca());
System.out.println(carro2.getPotencia_cavalos());
System.out.println(carro2.getCor());
System.out.println(carro2.getPortas());
			System.out.println();
System.out.println(carro3.getMarca());
System.out.println(carro3.getPotencia_cavalos());
System.out.println(carro3.getCor());
System.out.println(carro3.getPortas());
			System.out.println();
System.out.println(carro4.getMarca());
System.out.println(carro4.getPotencia_cavalos());
System.out.println(carro4.getCor());
System.out.println(carro4.getPortas());


	}
}
