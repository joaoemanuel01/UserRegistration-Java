package br.com.joaoemanuel.UserRegistration.dao;


import br.com.joaoemanuel.UserRegistration.db.DatabaseConnection;
import br.com.joaoemanuel.UserRegistration.entitie.User;

import java.sql.*;

public class UserDAO {

    // INSERIR DADOS DO USUÁRIO

    public void inserir (User user) {
        String sql = "INSERT INTO userregistration.usuarios(cpf, nome, email, senha_hash , dt_nascimento) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, user.getCpf());
            stmt.setString(2, user.getNome());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getSenha());
            stmt.setDate(5, Date.valueOf(user.getDt_nascimento()));
            stmt.executeUpdate();
            System.out.println("✅ Usuário inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("❌ Erro ao inserir usuário: " + e.getMessage());
        }
    }


    public void delete (String cpf) {
        String sql = "DELETE FROM userregistration.usuarios WHERE cpf = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            int linhas =  stmt.executeUpdate();

            if (linhas > 0){
                System.out.println("✅ Usuário deletado com sucesso!");
            }else{
                System.out.println("⚠️ Nenhum usuário encontrado com esse CPF!");
            }

        } catch (SQLException e){
            System.out.println("❌ Erro ao deletar usuário: " + e.getMessage());
        }
    }

}
