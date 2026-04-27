package entities;

import java.util.List;

public class Atendimento {
private String protocolo;
private String data;
private Leitor leitor = new Leitor();
private Escritor escritor = new Escritor();
private Concessionaria concessionaria;
private int senha = 1234;

public Atendimento(Concessionaria concessionaria) {
    this.concessionaria = concessionaria;
}
public void iniciarAtendimento() {
	 boolean operando = true;
	 while (operando) {
		 escritor.escrever("Selecione a opção desejada: \n1-Cadastrar novo cliente. \n2-Cadastrar Veiculo.\n3- Procurar veiculo por cpf do cliente. \n4 -Listar todos os carros cadastrados (para Admin)\n5-Sair \n->");
		 int opcao = leitor.lerEscolha();
		 switch (opcao) {
		 case 1:
			 concessionaria.adicionarCliente();
			 break;
		 case 2:
			 concessionaria.cadastrarVeiculo();
			 break;
		 
		 case 3:
			 escritor.escrever("Digite o CPF do dono para buscar: ");
			    String cpfParaBusca = leitor.lerString(); 
			    
			    List<Veiculo> encontrados = concessionaria.getBuscaPorCpf(cpfParaBusca);
			    
			    
			    if (encontrados.isEmpty()) {
			        escritor.exibirAviso("Nenhum veículo encontrado para este CPF!");
			    } else {
			        escritor.escrever("Veículos encontrados:");
			        
			        for (Veiculo v : encontrados) {
			            escritor.escrever(v.toString());
			        }
			    }
			    break;
		 case 4:
			 	escritor.escrever("Me diga a senha de administrador: \n->");
			 	int teste = leitor.lerInteiro();
			 if (concessionaria.getEstoque().isEmpty()){
	                escritor.exibirAviso("Ainda não há nenhum carro cadastrado \n");
	                }
			 else if(teste == senha) {
				 concessionaria.listarVeiculo();
			 }
			 else if (teste != senha){
				 escritor.escrever("Você não é administrador de verdade!");
				 
			 }
			 break;
			 
		 case 5:
			 escritor.escrever("Luis Gustavo: Ok, muito obrigado por escolher a Luis Vendas e Repasses, volte sempre!\nAtendimento finalizado!");
			 operando = false;
			 break;
	
		 }
	}}
}

