package sistemafarmacia.domain;

import java.text.NumberFormat;
import java.util.Locale;

public class Medicamento {
    private int id;
    private String nome;
    private String fabricante;
    private String categoria;
    private double preco;
    private int quantidade;
    private boolean disponivel;

    public Medicamento(String nome, String fabricante, String categoria, double preco, int quantidade, boolean disponivel) {
        this.nome = nome;
        this.fabricante = fabricante;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidade = quantidade;
        this.disponivel = disponivel;
    }

    public Medicamento(int id, String nome, String fabricante, String categoria, double preco, int quantidade, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.fabricante = fabricante;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidade = quantidade;
        this.disponivel = disponivel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {

        NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        return """
                ====================
                
                ID: %d
                Nome: %s
                Fabricante: %s
                Categoria: %s
                Preço: %s
                Quantidade: %d
                Disponível: %s
                
                ====================
                """
                .formatted(id, nome, fabricante, categoria, formato.format(preco), quantidade, disponivel);
    }
}
