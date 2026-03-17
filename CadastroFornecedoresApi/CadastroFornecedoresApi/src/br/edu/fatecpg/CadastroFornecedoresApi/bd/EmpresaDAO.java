package br.edu.fatecpg.CadastroFornecedoresApi.bd;

import br.edu.fatecpg.CadastroFornecedoresApi.model.Empresa;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class EmpresaDAO {
    public void salvarEmpresa(Empresa empresa) throws SQLException {
        String sql = " INSERT INTO empresa (cnpj, razao_social, nome_fantasia, logradouro) VALUES (?,?,?,?)";
        try (var conn = Conexao.connection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            System.out.println("Conexão Realizada!\n");
            stmt.setString(1, empresa.getCnpj());
            stmt.setString(2, empresa.getRazaoSocial());
            stmt.setString(3, empresa.getNomeFantasia());
            stmt.setString(4, empresa.getLogradouro());

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void listarEmpresas(String cnpj) throws Exception {
        String sql = "SELECT * FROM empresa WHERE cnpj = ?";

        try (var conn = Conexao.connection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cnpj);

            var rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println("\nCNPJ: " + rs.getString("cnpj"));
                System.out.println("Razão Social: " + rs.getString("razao_social"));
                String nomeFantasia = rs.getString("nome_fantasia");
                if (nomeFantasia == null || nomeFantasia.isBlank()) {
                    System.out.println("Nome Fantasia não informado.");
                } else {
                    System.out.println("Nome fantasia: " + nomeFantasia);
                }
                System.out.println("Logradouro: " + rs.getString("logradouro"));
                System.out.println("");
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public boolean existeEmpresa(String cnpj) throws Exception {
        String sql = "SELECT 1 FROM empresa WHERE cnpj = ?";
        try (var conn = Conexao.connection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cnpj);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }return false;
    }
}
