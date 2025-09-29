package entities;

public class Aparelho {
	static private Integer idcounter = 0;
	private Integer id;
	private Cliente cliente;
	private Modelo modelo;
	public Aparelho(Cliente cliente, Modelo modelo) {
		this.id = idcounter++;
		this.cliente = cliente;
		this.modelo = modelo;
	}

	public Modelo getModelo() {
		return modelo;
	}

	public Integer getId() {
		return id;
	}
	public Cliente getCliente() {
		return cliente;
	}
	
	
	
}
