package entities;

import java.util.Scanner;

/**
 * Classe utilitária para facilitar a leitura de dados do terminal.
 * Resolve o problema do buffer do Scanner e trata erros de digitação.
 *
 * @author Lucas Bueno
 */
public class Leitor {
    private final Scanner scanner;
    private final Escritor escritor;

    public Leitor() {
        this.scanner = new Scanner(System.in);
        this.escritor = new Escritor();
    }

    /**
     * Tenta ler uma linha do scanner.
     * Centraliza o tratamento de erro de entrada interrompida.
     */
    private String lerLinha() {
        try {
            return scanner.nextLine();
        } catch (Exception e) {
            escritor.exibirErro("Entrada do terminal fechada ou vazia.");
            throw e;
        }
    }


    public String lerString() {
        return lerLinha();
    }


    public int lerAno() {
        while (true) {
            String entrada = lerString().trim();
            if (entrada.isEmpty()){
                escritor.exibirAviso("Inválido! O campo precisa ser preenchido para cadastro! \n Digite o ano correto ->");
                continue;}
            try {
                int ano = Integer.parseInt(entrada);
                if (ano <1980){
                  escritor.exibirAviso("Você está de brincadeira? Aqui não vendemos carroça! \n Digite o ano correto ->");
                }
                else if(ano > 2027){
                    escritor.exibirAviso("Creio que você não veio do 'De volta para o futuro'! \n Digite o ano correto ->");
                }
                else{
                    return ano;
                }

            } catch (NumberFormatException e) {
                escritor.exibirAviso("Por favor, digite um ano válido (ex: 1995).");
            }
        }
    }
    public int lerKm() {
        while (true) {
            String entrada = lerString().trim();
            if (entrada.isEmpty()){
                escritor.exibirAviso("Inválido! O campo precisa ser preenchido para cadastro! \n Digite a km correta ->");
                continue;}
            try {
                int km = Integer.parseInt(entrada);
                if (km > 200000){
                    escritor.exibirAviso("Você está de brincadeira? Aqui não vendemos sucata! \n Digite a km correta ->");
                }
                else{
                    return km;
                }

            } catch (NumberFormatException e) {
                escritor.exibirAviso("Por favor, digite uma quilometragem válida (ex: 150000).");
            }
        }
    }
    public int lerEscolha() {
        while (true) {
            String entrada = lerString().trim();
            if (entrada.isEmpty()){
                escritor.exibirAviso("Inválido! O campo precisa ser preenchido! \n Digite a opção correto ->");
                continue;}
            try { 
                int resposta = Integer.parseInt(entrada);
                if (resposta >=6) {
                	escritor.exibirAviso("Por favor ensira um número disponível no menu! \n-> ");
                }
                else {
                	return resposta;
                }

            } catch (NumberFormatException e) {
                escritor.exibirAviso("Por favor, digite um número inteiro válido (ex: 42).");
            }
        }
    }
    
    public int lerInteiro() {
        while (true) {
            String entrada = lerString().trim();
            if (entrada.isEmpty()) continue;
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                escritor.exibirAviso("Por favor, digite um número inteiro válido (ex: 42).");
            }
        }
    }

    public double lerDouble() {
        while (true) {
            String entrada = lerString().trim();
            if (entrada.isEmpty()) continue;
            try {
                entrada = entrada.replace(',', '.');
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                escritor.exibirAviso("Por favor, digite um número decimal válido (ex: 3.14 ou 3,14).");
            }
        }
    }

    /**
     * Lê um caractere (char). Pega apenas a primeira letra do que foi digitado.
     * Se o usuário digitar algo inválido, o método continuará pedindo até que
     * um valor válido seja inserido.
     *
     * @return O caractere digitado.
     */
    public char lerCaractere() {
        while (true) {
            String entrada = lerString().trim();
            if (!entrada.isEmpty()) {
                return entrada.charAt(0);
            }
            escritor.exibirAviso("Por favor, digite pelo menos um caractere.");
        }
    }

    /**
     * Lê um valor booleano (sim/s ou nao/n). Se o usuário digitar algo inválido,
     * o método continuará pedindo até que um valor válido seja inserido.
     *
     * @return true se o usuário digitar 'sim' ou 's', false se o usuário digitar 'não' ou 'n'.
     */
    public boolean lerBooleano() {
        while (true) {
            String entrada = lerString().trim().toLowerCase();
            if (entrada.equals("sim") || entrada.equals("s")) return true;
            else if (entrada.equals("nao") || entrada.equals("não") || entrada.equals("n")) return false;
            else escritor.exibirAviso("Por favor, digite sim/nao ou s/n");
        }
    }
}