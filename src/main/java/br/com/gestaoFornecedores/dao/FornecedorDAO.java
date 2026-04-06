package br.com.gestaoFornecedores.dao;

import br.com.gestaoFornecedores.model.Fornecedor;
import br.com.gestaoFornecedores.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    public void cadastrarFornecedor(Fornecedor fornecedor) {
        String sql = "INSERT INTO Fornecedor (nome, cnpj) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getCnpj());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar fornecedor: " + e.getMessage(), e);
        }
    }

    public Fornecedor buscarPorId(int id) {
        String sql = "SELECT * FROM Fornecedor WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Fornecedor(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cnpj")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar fornecedor: " + e.getMessage(), e);
        }
        throw new RuntimeException("Id do Fornecedor não encontrado!");
    }

    public List<Fornecedor> listarTodos() {
        String sql = "SELECT * FROM Fornecedor";
        List<Fornecedor> fornecedores = new ArrayList<>();
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                fornecedores.add(new Fornecedor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cnpj")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar fornecedores: " + e.getMessage(), e);
        }
        return fornecedores;
    }

    public void atualizar(Fornecedor fornecedor) {
        // Validar se existe
        buscarPorId(fornecedor.getId());

        String sql = "UPDATE Fornecedor SET nome = ?, cnpj = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getCnpj());
            stmt.setInt(3, fornecedor.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar fornecedor: " + e.getMessage(), e);
        }
    }

    public void deletar(int id) {
        // Validar se existe
        buscarPorId(id);

        String sql = "DELETE FROM Fornecedor WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar fornecedor: " + e.getMessage(), e);
        }
    }
}
