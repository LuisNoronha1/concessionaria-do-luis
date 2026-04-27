package entities;
import java.util.ArrayList;
import java.util.List;
public class Concessionaria {
	
	
	private Leitor leitor = new Leitor();
    private Escritor escritor = new Escritor();
    
	//Lista para guardar o veiculo no estoque + Cria uma função para buscar o veiculo no estoque através do CPF do cliente
	
    private List<Veiculo> estoque = new ArrayList<>();
	 
	public List<Veiculo> getEstoque() {
	        return estoque;
	    }
	
    public List <Veiculo> getBuscaPorCpf(String cpfProcurado){
    	List<Veiculo> carroEncontrados = new ArrayList<>();
    	
    	for (Veiculo v : estoque) {
    		if (v.getDono().getCpf().equalsIgnoreCase(cpfProcurado)) {
    		    carroEncontrados.add(v);
    		}
    	}
    	return carroEncontrados;
    }
    
    
//Função para cadastrar cliente novo
    public void adicionarCliente() {
    	escritor.escrever("Luis Gustavo: Poderia me informar seu nome? \n->");
    	String nome = leitor.lerString();
    	escritor.escrever("Luis Gustavo: Poderia me informar seu cpf? \n->");
    	String cpf = leitor.lerString();
    	escritor.escrever("Luis Gustavo: Poderia me informar seu endereço? \n->");
    	String endereco = leitor.lerString();
    	Cliente novo = new Cliente (nome, cpf, endereco);
    	salvarCliente(novo); 
        
        escritor.escrever("\n \n✅ Cliente " + nome + "cadastrado com sucesso! \n");
    	}
    	
 //Lista para guardar clientes + Função para buscar cliente por cpf
    
    private List<Cliente> cliente = new ArrayList<>();
   
    
    public void salvarCliente(Cliente c) {
        this.cliente.add(c);
        }
    
    public Cliente buscarCliente(String cpf) {
        for (Cliente c : cliente) {
            if (c.getCpf().equalsIgnoreCase(cpf)) {
                return c; 
            }
        }
        return null;
    }
		 
	//Função para cadastrar um veiculo
    
	public void cadastrarVeiculo(){
			escritor.escrever("Digite o CPF do proprietário: ");
			String cpf = leitor.lerString();
			Cliente dono = buscarCliente(cpf);
			if (dono == null) {
		        escritor.escrever("Luis Gustavo: Observando que esse cpf não tem cadastro! Poderia me informar o nome:\n-> ");
		        String nome = leitor.lerString();
		        escritor.escrever("Luis Gustavo: Agora o endereço:\n-> ");
		        String endereco = leitor.lerString();
		        
		        dono = new Cliente(nome, cpf, endereco);
		        salvarCliente(dono);
		        
		        escritor.escrever("Luis Gustavo: Cliente: " + nome + " Cadastrado com sucesso! \n");
		    }
            
            escritor.escrever("Luis Gustavo: Agora vamos começar a cadastrar o carro, me diga a marca? \n ->");
            String marca = leitor.lerString();
            escritor.escrever("Luis Gustavo: Agora me diga o modelo: \n->");
            String modelo = leitor.lerString();
            escritor.escrever("Luis Gustavo: Agora a placa: \n->");
            String placa = leitor.lerString();
            escritor.escrever("Luis Gustavo: O ano: \n->");
            int ano = leitor.lerAno();
            escritor.escrever("Luis Gustavo: A Quilometragem: \n->");
            int km = leitor.lerKm();
            escritor.escrever("Luis Gustavo: O preço: \n->");
            double preco = leitor.lerDouble();

            Veiculo veiculo = new Veiculo(marca, modelo, placa, ano, km, preco, true);
            veiculo.setDono(dono);
            estoque.add(veiculo);
            
	}
	
	//Função para listar veiculo
	public void listarVeiculo() {
		for (Veiculo p : estoque) {
			escritor.escrever(p.toString());
		}
	}
	
}
