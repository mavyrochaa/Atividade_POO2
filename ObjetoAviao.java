package Estrutura_POO2;

public class ObjetoAviao {

	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		aviao1.setCompanhia("Azul");
		aviao1.setCapacidade("853 passageiros");
		aviao1.setTamanho("73m de comprimento, 80m de envergadura");
		aviao1.setNome("Superjumbo");
		
		aviao2.setCompanhia("Gol Linhas Aéreas");
		aviao2.setCapacidade("189 passageiros");
		aviao2.setTamanho("39,9m de comprimento, 35,9m de envergadura");
		aviao2.setNome("Sky Express");
		
		aviao3.setCompanhia("AeroBrasil");
		aviao3.setCapacidade("420 passageiros");
		aviao3.setTamanho("62m de comprimento, 65m de envergadura");
		aviao3.setNome("Aurora");
		
		aviao4.setCompanhia("NeoWings Airlines");
		aviao4.setCapacidade("120 passageiros");
		aviao4.setTamanho("32m de comprimento, 31m de envergadura");
		aviao4.setNome("Falcão Prateado");
		
		System.out.println("----- AVIAO 1 -----");
		System.out.println(aviao1.getCompanhia());
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.getTamanho());
		System.out.println(aviao1.getNome());
		System.out.println(aviao1.decolar());
		System.out.println(aviao1.voar());
		System.out.println(aviao1.pousar());
		System.out.println(aviao1.comunicção());
		
		System.out.println("----- AVIAO 2 -----");
		System.out.println(aviao2.getCompanhia());
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.getTamanho());
		System.out.println(aviao2.getNome());
		System.out.println(aviao2.decolar());
		System.out.println(aviao2.voar());
		System.out.println(aviao2.pousar());
		System.out.println(aviao2.comunicção());
		
		System.out.println("----- AVIAO 3 -----");
		System.out.println(aviao3.getCompanhia());
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.getTamanho());
		System.out.println(aviao3.getNome());
		System.out.println(aviao3.decolar());
		System.out.println(aviao3.voar());
		System.out.println(aviao3.pousar());
		System.out.println(aviao3.comunicção());
		
		System.out.println("----- AVIAO 4 -----");
		System.out.println(aviao4.getCompanhia());
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.getTamanho());
		System.out.println(aviao4.getNome());
		System.out.println(aviao4.decolar());
		System.out.println(aviao4.voar());
		System.out.println(aviao4.pousar());
		System.out.println(aviao4.comunicção());
	}

}
