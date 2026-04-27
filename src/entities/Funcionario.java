package entities;

public class  Funcionario extends Pessoa {

	private int id;
	private String cargo;

	public Funcionario(String nome, String cpf, String cargo, int id) {
		super(nome, cpf);
		this.cargo = cargo ;
		this.id = id;

	}
}
