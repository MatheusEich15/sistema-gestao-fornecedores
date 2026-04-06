package br.com.gestaoFornecedores.dao;

import br.com.gestaoFornecedores.model.Equipamento;
import br.com.gestaoFornecedores.model.Fornecedor;
import br.com.gestaoFornecedores.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAO {
    private FornecedorDAO fornecedorDAO = new FornecedorDAO();

    public void cadastrarEquipamento(Equipamento equipamento) {
        // Validar fornecedor
        try {
            fornecedorDAO.buscarPorId(equipamento.getFornecedorId());
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Id do Fornecedor não encontrado!")) {
                throw new RuntimeException("Fornecedor inválido ou inexistente!");
            }
            throw e;
        }

        String sql = "INSERT INTO Equipamento (nome, numero_serie, fornecedor_id) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroSerie());
            stmt.setInt(3, equipamento.getFornecedorId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar equipamento: " + e.getMessage(), e);
        }
    }

    public Equipamento buscarPorId(int id) {
        String sql = "SELECT * FROM Equipamento WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Equipamento(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("numero_serie"),
                            rs.getInt("fornecedor_id")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar equipamento: " + e.getMessage(), e);
        }
        throw new RuntimeException("Id do Equipamento não encontrado!");
    }

    public List<Equipamento> listarPorFornecedor(int fornecedorId) {
        String sql = "SELECT * FROM Equipamento WHERE fornecedor_id = ?";
        List<Equipamento> equipamentos = new ArrayList<>();
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, fornecedorId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    equipamentos.add(new Equipamento(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("numero_serie"),
                            rs.getInt("fornecedor_id")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar equipamentos: " + e.getMessage(), e);
        }
        return equipamentos;
    }

    public void atualizar(Equipamento equipamento) {
        try {
            buscarPorId(equipamento.getId());
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Id do Equipamento não encontrado!")) {
                throw new RuntimeException("Equipamento não encontrado para atualização!");
            }
            throw e;
        }

        String sql = "UPDATE Equipamento SET nome = ?, numero_serie = ?, fornecedor_id = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroSerie());
            stmt.setInt(3, equipamento.getFornecedorId());
            stmt.setInt(4, equipamento.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar equipamento: " + e.getMessage(), e);
        }
    }

    public void deletar(int id) {
        try {
            buscarPorId(id);
        } catch (RuntimeException e) {
            if (e.getMessage().equals("Id do Equipamento não encontrado!")) {
                throw new RuntimeException("Equipamento não encontrado para exclusão!");
            }
            throw e;
        }

        String sql = "DELETE FROM Equipamento WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar equipamento: " + e.getMessage(), e);
        }
    }
}
