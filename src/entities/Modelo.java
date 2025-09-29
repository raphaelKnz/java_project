package entities;

public class Modelo {
	static private Integer idcounter = 0;
	private Integer id;
	private String nomeModelo;
	public Modelo(String nomeModelo) {
		this.id = idcounter++;
		this.nomeModelo = nomeModelo;
	}
	public String getNomeModelo() {
		return nomeModelo;
	}
	public void setNomeModelo(String nomeModelo) {
		this.nomeModelo = nomeModelo;
	}
	public Integer getId() {
		return id;
	}
	
}
