package Estrutura_POO2;

public class ObjetoAnimal {

	public static void main(String[] args) {
		Animal animal1 = new Animal();
		Animal animal2 = new Animal();
		Animal animal3 = new Animal();
		Animal animal4 = new Animal();
		Animal animal5 = new Animal();
		Animal animal6 = new Animal();
		
		animal1.setEspecime("Vaca");
		animal1.setNome("Mimosa");
		animal1.setIdade("12 anos");
		animal1.setSexo("Femia");
		
		animal2.setEspecime("Bezerro");
		animal2.setNome("Fofinha");
		animal2.setIdade("1 ano");
		animal2.setSexo("Femia");
		
		animal3.setEspecime("Cabra");
		animal3.setNome("Bernadete");
		animal3.setIdade("2 anos");
		animal3.setSexo("Femia");
		
		animal4.setEspecime("Cachorro");
		animal4.setNome("Maximus");
		animal4.setIdade("2 anos");
		animal4.setSexo("Macho");
		
		animal5.setEspecime("Coelho");
		animal5.setNome("Dona Coelha");
		animal5.setIdade("6 anos");
		animal5.setSexo("Femia");
		
		animal6.setEspecime("Galinha");
		animal6.setNome("Luna");
		animal6.setIdade("4 meses");
		animal6.setSexo("Femia");
		
		System.out.println("----- ANIMAL 1 -----");
		System.out.println(animal1.getEspecime());
		System.out.println(animal1.getNome());
		System.out.println(animal1.getIdade());
		System.out.println(animal1.getSexo());
		System.out.println(animal1.comer());
		System.out.println(animal1.andar());
		System.out.println(animal1.dormir());
		
		System.out.println("----- ANIMAL 2 -----");
		System.out.println(animal2.getEspecime());
		System.out.println(animal2.getNome());
		System.out.println(animal2.getIdade());
		System.out.println(animal2.getSexo());
		System.out.println(animal2.comer());
		System.out.println(animal2.andar());
		System.out.println(animal2.dormir());
		
		System.out.println("----- ANIMAL 3 -----");
		System.out.println(animal3.getEspecime());
		System.out.println(animal3.getNome());
		System.out.println(animal3.getIdade());
		System.out.println(animal3.getSexo());
		System.out.println(animal3.comer());
		System.out.println(animal3.andar());
		System.out.println(animal3.dormir());
		
		System.out.println("----- ANIMAL 4 -----");
		System.out.println(animal4.getEspecime());
		System.out.println(animal4.getNome());
		System.out.println(animal4.getIdade());
		System.out.println(animal4.getSexo());
		System.out.println(animal4.comer());
		System.out.println(animal4.andar());
		System.out.println(animal4.dormir());
		
		System.out.println("----- ANIMAL 5 -----");
		System.out.println(animal5.getEspecime());
		System.out.println(animal5.getNome());
		System.out.println(animal5.getIdade());
		System.out.println(animal5.getSexo());
		System.out.println(animal5.comer());
		System.out.println(animal5.andar());
		System.out.println(animal5.dormir());
		
		System.out.println("----- ANIMAL 6 -----");
		System.out.println(animal6.getEspecime());
		System.out.println(animal6.getNome());
		System.out.println(animal6.getIdade());
		System.out.println(animal6.getSexo());
		System.out.println(animal6.comer());
		System.out.println(animal6.andar());
		System.out.println(animal6.dormir());
	}

}
