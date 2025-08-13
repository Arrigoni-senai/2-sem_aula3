package aula03_2semestre;

public class Objeto_Cliente {

	public static void main(String[] args) {

 Cliente cliente1 = new Cliente();		
 Cliente cliente2 = new Cliente();	
 
 cliente1.setId(120);
 cliente1.setNome("Leo");
 cliente1.setTelefone("15 986427325425");
 cliente1.setCpf("467 846 374 78");
 cliente1.setRg("725653725289-X");

 cliente2.setId(120);
 cliente2.setNome("Leo");
 cliente2.setTelefone("15 986427325425");
 cliente2.setCpf("467 846 374 78");
 cliente2.setRg("725653725289-X");
 
 System.out.println(cliente1.getId());
 System.out.println(cliente1.getNome());
 System.out.println(cliente1.getTelefone());
 System.out.println(cliente1.getCpf());
 System.out.println(cliente1.getRg());
 System.out.println();
 System.out.println(cliente1.getId());
 System.out.println(cliente1.getNome());
 System.out.println(cliente1.getTelefone());
 System.out.println(cliente1.getCpf());
 System.out.println(cliente1.getRg());
		
		
	}

}
