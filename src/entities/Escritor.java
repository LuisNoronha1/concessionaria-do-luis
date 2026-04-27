package entities;

public class Escritor {


    public void escreverLinha(String texto) {
        System.out.println(texto);
    }


    public void escrever(String texto) {
        System.out.print(texto);
    }

    public void pularLinhas(int quantidade) {
        for (int linha = 0; linha < quantidade; linha++) {
            System.out.println();
        }
    }

    public void exibirTitulo(String texto) {
        String divisoria = "========================================";
        System.out.println("\n" + divisoria);
        System.out.println("  " + texto.toUpperCase());
        System.out.println(divisoria);
    }

    public void exibirErro(String mensagem) {
        System.err.println("❌ [ERRO]: " + mensagem);
    }

    public void exibirSucesso(String mensagem) {
        System.out.println("✅ [SUCESSO]: " + mensagem);
    }

    public void exibirAviso(String mensagem) {
        System.out.print("⚠️ [AVISO]: " + mensagem);
    }

    public void limparTela() {
        pularLinhas(50);
    }
}
