package aula03_2semestre;

public class Objeto_Aviao {

	public static void main(String[] args) {

		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();

		aviao1.setCor("branco");
		aviao1.setTipo("jatinho");
		aviao1.setCapacidade(8);
		aviao1.setCompanhia("bombardier");

		aviao2.setCor("branco");
		aviao2.setTipo("comercial");
		aviao2.setCapacidade(130);
		aviao2.setCompanhia("latan");

		aviao3.setCor("azul");
		aviao3.setTipo("jatinho");
		aviao3.setCapacidade(6);
		aviao3.setCompanhia("bombardier");

		aviao4.setCor("laranja");
		aviao4.setTipo("comercial");
		aviao4.setCapacidade(122);
		aviao4.setCompanhia("latan");

		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getTipo());
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.getCompanhia());
		System.out.println();
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getTipo());
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.getCompanhia());
		System.out.println();
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getTipo());
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.getCompanhia());
		System.out.println();
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getTipo());
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.getCompanhia());

	}

}
