package entities;

public class Veiculo {
	private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private int km;
    private double preco;
    private boolean disponivel;
    private Cliente dono;
    
    public void setDono(Cliente cliente) {
    	dono = cliente;
    }
    public Cliente getDono() {
    	return this.dono;
    }

    public Veiculo(String marca, String modelo, String placa, int ano, int km, double preco, boolean disponivel) {
        this.marca = marca;
    	this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.km = km;
        this.preco = preco;
        this.disponivel = disponivel;
    }
    
    public String getMarca() {return marca;}
    public String getModelo() { return modelo; }
    public String getPlaca() { return placa; }
    public double getPreco() { return preco; }
    public int getAno() {return ano; }
    public int getKm() {return km;}
    public boolean getDisponivel() {return disponivel; }

    @Override
    public String toString() {
        return " Dono do carro: " + this.dono.getNome() + " | MARCA: " + marca + " | MODELO: " + modelo + " | ANO: " + ano + " | PLACA: " + placa + " | PREÇO: R$" + preco + "\n";
    }
}