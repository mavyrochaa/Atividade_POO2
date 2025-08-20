package Estrutura_POO2;

public class Aviao {
	String companhia;
	String capacidade;
	String tamanho;
	String nome;
	public String getCompanhia() {
		return companhia;
	}
	public void setCompanhia(String companhia) {
		this.companhia = companhia;
	}
	public String getCapacidade() {
		return capacidade;
	}
	public void setCapacidade(String capacidade) {
		this.capacidade = capacidade;
	}
	public String getTamanho() {
		return tamanho;
	}
	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String decolar() {
		return "o avião está decolando";
	}
	public String voar() {
		return "o avião está voando";
	}
	public String pousar() {
		return "o avião esta pousando";
	}
	public String comunicção() {
		return "o avião está se comunicando com a base";
	}
}
