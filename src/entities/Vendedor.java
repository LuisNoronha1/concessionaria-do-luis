package entities;

public class Vendedor extends Funcionario {
	private double comissao;
	public Vendedor(String nome, String cpf, String cargo, int id) {

		super(nome, cpf, "Vendedor", id);

	}

}
