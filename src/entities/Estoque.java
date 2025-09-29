package entities;

public class Estoque {
	static private Integer idcounter = 0;
	private Integer id;
	private Integer idPeca;
	private Integer quantidade;
	
	public Estoque(Peca peca) {
		this.id = idcounter++;
		this.idPeca = peca.getId();
		this.quantidade = 0;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public Integer getId() {
		return id;
	}

	public Integer getIdPeca() {
		return idPeca;
	}
	
	
	
}
