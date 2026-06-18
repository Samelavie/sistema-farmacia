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



}
