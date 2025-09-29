package entities;

public class Cliente {
	static private Integer idcounter = 0;
	private Integer id;
	private String nome;
	private Integer numero;
	public Cliente(String nome, Integer numero) {
		this.id = idcounter++;
		this.nome = nome;
		this.numero = numero;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public Integer getId() {
		return id;
	}
	
	
	
}
