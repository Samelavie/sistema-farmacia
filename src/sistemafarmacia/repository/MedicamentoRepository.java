package sistemafarmacia.repository;

import sistemafarmacia.connection.ConnectionFactory;
import sistemafarmacia.domain.Medicamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicamentoRepository {

    public void salvarMedicamento(Medicamento medicamento){
        String sql = "INSERT INTO medicamentos " +
                "(nome, fabricante, categoria, preco, quantidade, disponivel) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, medicamento.getNome());
            stmt.setString(2, medicamento.getFabricante());
            stmt.setString(3, medicamento.getCategoria());
            stmt.setDouble(4, medicamento.getPreco());
            stmt.setInt(5, medicamento.getQuantidade());
            stmt.setBoolean(6, medicamento.isDisponivel());

            stmt.executeUpdate();

            System.out.println("Medicamento cadastrado com sucesso! ");

            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public List<Medicamento> listarMedicamentos(){
        List<Medicamento> medicamentos = new ArrayList<>();

        String sql = "SELECT * FROM medicamentos";

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                Medicamento medicamento = new Medicamento(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("fabricante"),
                        rs.getString("categoria"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        rs.getBoolean("disponivel")
                );

                medicamentos.add(medicamento);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return medicamentos;
    }

    public Medicamento buscarMedicamento (int id){

        String sql = "SELECT * FROM medicamentos WHERE id = ?";

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                Medicamento medicamento = new Medicamento(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("fabricante"),
                        rs.getString("categoria"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        rs.getBoolean("disponivel")

                );

                rs.close();
                stmt.close();
                conn.close();

                return medicamento;
            }

            rs.close();
            stmt.close();
            conn.close();

            return null;

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void atualizarEstoque (int id, int quantidade){

        String sql = "UPDATE medicamentos SET quantidade = quantidade + ? WHERE id = ?";

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, quantidade);
            stmt.setInt(2, id);

            stmt.executeUpdate();
            System.out.println("Estoque atualizado com sucesso!");

            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void saidaEstoque (int id, int quantidade){

        Medicamento medicamento = buscarMedicamento(id);

        if (medicamento == null){
            System.out.println("Medicamento não encontrado.");

            return;
        }

        if (medicamento.getQuantidade() < quantidade){
            System.out.println("Estoque insuficiente.");

            return;
        }

        String sql = "UPTADE medicamentos" + "SET quantidade = quantidade - ?" + "WHERE id = ?";

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, quantidade);
            stmt.setInt(2, id);

            stmt.executeUpdate();
            System.out.println("Saída de estoque realizada!");

            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void removerMedicamento(int id){

        Medicamento medicamento = buscarMedicamento(id);

        if (medicamento == null){
            System.out.println("Medicamento não encontrada.");

            return;
        }

        String sql = "DELETE FROM medicamentos WHERE id = ?";

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Medicamento removido com sucesso!");

            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void registrarVenda (int id, int quantidadeVendida){

        Medicamento medicamento = buscarMedicamento(id);

        if (medicamento == null){
            System.out.println("Medicamento não encontrado.");

            return;
        }

        if (medicamento.getQuantidade() < quantidadeVendida){
            System.out.println("Estoque insuficiente.");

            return;
        }

        double valorTotal = medicamento.getPreco() * quantidadeVendida;

        String sql = """
                UPDATE medicamentos
                SET quantidade = quantidade - ?
                WHERE id = ?
                """;

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, quantidadeVendida);
            stmt.setInt(2, id);
            stmt.executeUpdate();

            salvarVenda(id, quantidadeVendida, valorTotal);

            System.out.println();
            System.out.println("Venda registrada!");
            System.out.println();
            System.out.println("Medicamento: " + medicamento.getNome());
            System.out.println("Quantidade vendida: " + quantidadeVendida);
            System.out.println("Valor total: R$ " + valorTotal);

            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void salvarVenda(int medicamentoId, int quantidade, double valorTotal){

        String sql = """
                INSERT INTO vendas (
                medicamento_id,
                quantidade,
                valor_total
                )
                VALUES (?,?,?)
                """;

        try {
            Connection conn = ConnectionFactory.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, medicamentoId);
            stmt.setInt(2, quantidade);
            stmt.setDouble(3, valorTotal);
            stmt.executeUpdate();

            stmt.close();
            conn.close();

        }
        catch (SQLException e){
            throw new RuntimeException(e);

        }

    }

}
