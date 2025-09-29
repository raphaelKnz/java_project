package entities;

public class ItemOrdemServico {
	static private Integer idcounter = 0;
	private int id;
	private Peca peca;
	private OrdemServico ordemServico;
	private Integer quantidadePeca;
	private String status;
	
	

	public ItemOrdemServico(Peca peca, OrdemServico ordemServico, Integer quantidadePeca) {
		this.id = idcounter++;
		this.peca = peca;
		this.ordemServico = ordemServico;
		this.quantidadePeca = quantidadePeca;
		this.status = "aberto";
	}

	public Integer getQuantidadePeca() {
		return quantidadePeca;
	}

	public void setQuantidadePeca(Integer quantidadePeca) {
		this.quantidadePeca = quantidadePeca;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Peca getPeca() {
		return peca;
	}

	public OrdemServico getOrdemServico() {
		return ordemServico;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Item da Ordem De Serviço: ID: " + id;
	}
	
}
