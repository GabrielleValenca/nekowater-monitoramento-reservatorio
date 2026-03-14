package dao;

import model.Reservatorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



public class ReservatorioDAO {

   
    public void inserir(Reservatorio r){
        String sql = "INSERT INTO reservatorio (nome, capacidade, nivel_atual) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, r.getNome());
            stmt.setInt(2, r.getCapacidade());
            stmt.setInt(3, r.getNivelAtual());

            stmt.executeUpdate();
            System.out.println("Reservatório inserido com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

   
    public List<Reservatorio> listarTodos() {
        List<Reservatorio> lista = new ArrayList<>();
        String sql = "SELECT * FROM reservatorio";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Reservatorio r = new Reservatorio();
                r.setIdReservatorio(rs.getInt("id_reservatorio"));
                r.setNome(rs.getString("nome"));
                r.setCapacidade(rs.getInt("capacidade"));
                r.setNivelAtual(rs.getInt("nivel_atual"));

                lista.add(r);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    
    public void atualizarNivel(int id, int novoNivel) {
        String sql = "UPDATE reservatorio SET nivel_atual = ? WHERE id_reservatorio = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novoNivel);
            stmt.setInt(2, id);
            stmt.executeUpdate();

            System.out.println("Nível atualizado!");

        } catch (Exception e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

   
    public void excluir(int id) {
        String sql = "DELETE FROM reservatorio WHERE id_reservatorio = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Reservatório excluído!");

        } catch (Exception e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        }
    }

    public void inserirLeitura(int idReservatorio, int nivel) {
    String sql = "INSERT INTO historico_nivel (id_reservatorio, nivel) VALUES (?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, idReservatorio);
        stmt.setInt(2, nivel);

        stmt.executeUpdate();
        System.out.println("Leitura registrada: " + nivel);

    } catch (Exception e) {
        System.out.println("Erro ao inserir leitura: " + e.getMessage());
    }
}


    

}
