package Estrutura_POO2;

public class Animal {
	String especime;
	String nome;
	String idade;
	String sexo;
	public String getEspecime() {
		return especime;
	}
	public void setEspecime(String especime) {
		this.especime = especime;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getIdade() {
		return idade;
	}
	public void setIdade(String idade) {
		this.idade = idade;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public String comer() {
		return "deve se alimentar 3 vezes ao dia";
	}
	public String andar() {
		return "deve caminhar ao decorrer do dia";
	}
	public String dormir() {
		return "deve dormir ao decorrer do anoitecer";
	}
}
