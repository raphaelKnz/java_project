package application;

import entities.Peca;

public class Program {

	public static void main(String[] args) {
		Peca peca = new Peca("Tela");
		peca.setEstoqueQuantidade(4);
		
		peca.printPeca();
	}

}
