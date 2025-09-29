package entities;

import java.time.LocalDateTime;

public class Mensagem {
	static private Integer idcounter = 0;
	private Integer id;
	private String conteudoDaMensagem;
	private LocalDateTime dataDeEnvio;
	private String statusDeEnvio;
	private Cliente cliente;
	
	public Mensagem(String conteudoDaMensagem, Cliente cliente) {
		this.id = idcounter++;
		this.conteudoDaMensagem = conteudoDaMensagem;
		this.dataDeEnvio = LocalDateTime.now();
		this.statusDeEnvio = "Enviado";
		this.cliente = cliente;
	}

	public Cliente getCliente() {
		return cliente;
	}



	public String getConteudoDaMensagem() {
		return conteudoDaMensagem;
	}

	public void setConteudoDaMensagem(String conteudoDaMensagem) {
		this.conteudoDaMensagem = conteudoDaMensagem;
	}

	public String getStatusDeEnvio() {
		return statusDeEnvio;
	}

	public void setStatusDeEnvio(String statusDeEnvio) {
		this.statusDeEnvio = statusDeEnvio;
	}

	public Integer getId() {
		return id;
	}

	public LocalDateTime getDataDeEnvio() {
		return dataDeEnvio;
	}
	
	
	
	
	
}
