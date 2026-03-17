package br.edu.fatecpg.CadastroFornecedoresApi.bd;

import br.edu.fatecpg.CadastroFornecedoresApi.model.Empresa;
import br.edu.fatecpg.CadastroFornecedoresApi.model.Socio;

import java.sql.SQLException;
import java.sql.PreparedStatement;

public class SocioDAO {
    public void salvarSocio(Socio socio, String cnpj) throws SQLException{
        String sql = "INSERT INTO socio(nome_socio, cnpj_cpf_do_socio, qualificacao_socio, cnpj_empresa) VALUES (?,?,?,?)";

        try (var conn = Conexao.connection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, socio.getNomeSocio());
                stmt.setString(2, socio.getCnpjSocio());
                stmt.setString(3, socio.getQualificacaoSocio());
                stmt.setString(4, cnpj);

                stmt.executeUpdate();

        } catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void listarSocio(String cnpj) throws Exception {
        String sql = " SELECT * FROM socio WHERE cnpj_empresa = ?";

        try (var conn = Conexao.connection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, cnpj);

                var rs = stmt.executeQuery();

                while (rs.next()) {
                    System.out.println("Nome do Sócio: " + rs.getString("nome_socio"));
                    System.out.println("CPF/CNPJ: " + rs.getString("cnpj_cpf_do_socio"));
                    System.out.println("Qualificação: " + rs.getString("qualificacao_socio"));
                    System.out.println("");
                }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
