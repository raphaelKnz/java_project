package entities;

public class Peca {
	static private Integer idcounter = 0;
	private Integer id;
	private String descricao;
	private Estoque estoque;
	
	public Peca(String descricao) {
		this.id = idcounter++;
		this.descricao = descricao;
		this.estoque = new Estoque(this);
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Integer getId() {
		return id;
	}
	
	public void setEstoqueQuantidade(Integer quantidade) {
		this.estoque.setQuantidade(quantidade);
	}
	
	public void printPeca() {
		System.out.println("Peca: " + this.getDescricao() + "\nEstoque: " + this.estoque.getQuantidade());
	}
}
