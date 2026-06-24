package sistemafarmacia.domain;

public class Venda {

    private int id;
    private int medicamentoId;
    private int quantidade;
    private double valorTotal;
    private String dataVenda;

    public Venda(){

    }

    public Venda(int id, int medicamentoId, int quantidade, double valorTotal, String dataVenda) {
        this.id = id;
        this.medicamentoId = medicamentoId;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
        this.dataVenda = dataVenda;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMedicamentoId() {
        return medicamentoId;
    }

    public void setMedicamentoId(int medicamentoId) {
        this.medicamentoId = medicamentoId;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(String dataVenda) {
        this.dataVenda = dataVenda;
    }

    @Override
    public String toString() {
        return """
                ====================
                
                Venda: %d
                Medicamento ID: %d
                Quantidade: %d
                Valor Total: R$ %.2f
                Data: %s
                
                ====================
                """
                .formatted(id, medicamentoId, quantidade, valorTotal, dataVenda);
    }
}
