package entities;

import java.time.LocalDateTime;

public class OrdemServico {
	static private Integer idcounter = 0;
	private Integer id;
	private String defeito;
	private Aparelho aparelho;
	private String servico;
	private LocalDateTime dataEntrada;
	private LocalDateTime dataSaida;
	private String status;
	
	public OrdemServico(String defeito, Aparelho aparelho, String servico) {
		this.id = idcounter++;
		this.defeito = defeito;
		this.aparelho = aparelho;
		this.servico = servico;
		this.dataEntrada = LocalDateTime.now();
		this.status = "aberto";
	}

	public String getDefeito() {
		return defeito;
	}

	public void setDefeito(String defeito) {
		this.defeito = defeito;
	}

	public String getServico() {
		return servico;
	}

	public void setServico(String servico) {
		this.servico = servico;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getId() {
		return id;
	}

	public Aparelho getAparelho() {
		return aparelho;
	}

	public LocalDateTime getDataEntrada() {
		return dataEntrada;
	}

	public LocalDateTime getDataSaida() {
		return dataSaida;
	}
	
	
	
}
