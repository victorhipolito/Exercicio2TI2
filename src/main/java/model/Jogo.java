package model;

public class Jogo {
	private int codigo;
	private String nome;
	private String plataforma;
	private double nota;
	private double horas;
	
	public Jogo() {
		this.codigo = -1;
		this.nome = "";
		this.plataforma = "NONE";
		this.nota = 0;
		this.horas = 0;
	}
	
	public Jogo(int codigo, String nome, String plataforma, double nota, double horas) {
		this.codigo = codigo;
		this.nome = nome;
		this.plataforma = plataforma;
		this.nota = nota;
		this.horas = horas;
	}
	
	
	public void setNome(String nome) {this.nome = nome;}
	
	public void setPlat(String plataforma) {this.plataforma = plataforma;}
	
	public int getCodigo() {return codigo;}
	public String getNome() {return nome;}
	public String getPlat() {return plataforma;}
	public double getNota() {return nota;}
	public double getHoras() {return horas;}
	
	@Override
	public String toString() {
		return "Jogo [codigo=" + codigo + ", nome=" + nome + ", plataforma=" + plataforma + ", nota=" + nota + ", horas=" + horas + "]";
	}	
	
}
