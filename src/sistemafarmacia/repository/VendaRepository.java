package sistemafarmacia.repository;

import sistemafarmacia.connection.ConnectionFactory;
import sistemafarmacia.domain.Venda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VendaRepository {

    public void salvarVenda (Venda venda){

        String sql = """
                INSERT INTO vendas(
                medicamento_id,
                quantidade,
                valor_total
                )
                VALUES (?,?,?)
                """;

        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, venda.getMedicamentoId());
            stmt.setInt(2, venda.getQuantidade());
            stmt.setDouble(3, venda.getValorTotal());
            stmt.executeUpdate();
            System.out.println("Venda registrada com sucesso!");

            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public List<Venda> listarVendas(){

        List<Venda> vendas = new ArrayList<>();

        String sql = "SELECT * FROM vendas";

        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()){

                Venda venda = new Venda(
                        rs.getInt("id"),
                        rs.getInt("medicamento_id"),
                        rs.getInt("quantidade"),
                        rs.getDouble("valor_total"),
                        rs.getString("data_venda")
                );

                vendas.add(venda);

            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

        return vendas;
    }

}
