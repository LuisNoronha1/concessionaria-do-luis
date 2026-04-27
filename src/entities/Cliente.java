package entities;

public class Cliente extends Pessoa {

	private String endereco;
	
	public Cliente(String nome, String cpf, String endereco) {
		super(nome, cpf);
		this.endereco = endereco;
	}
	
	

}
