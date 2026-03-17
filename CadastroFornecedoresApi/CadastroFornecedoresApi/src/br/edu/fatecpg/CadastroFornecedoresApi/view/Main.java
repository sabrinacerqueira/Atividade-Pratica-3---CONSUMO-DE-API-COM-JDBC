package br.edu.fatecpg.CadastroFornecedoresApi.view;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import br.edu.fatecpg.CadastroFornecedoresApi.bd.EmpresaDAO;
import br.edu.fatecpg.CadastroFornecedoresApi.bd.SocioDAO;
import br.edu.fatecpg.CadastroFornecedoresApi.model.Empresa;
import br.edu.fatecpg.CadastroFornecedoresApi.model.Socio;
import br.edu.fatecpg.CadastroFornecedoresApi.service.ConsomeApi;
import com.google.gson.Gson;

import static br.edu.fatecpg.CadastroFornecedoresApi.service.ConsomeApi.buscaCnpj;

public class Main {
    public static void main(String[] args) throws IOException,
            InterruptedException {
        Scanner scan = new Scanner(System.in);
        String cnpjDigitado;
        String op;
        do {
            System.out.println("Escolha Opção: \n" +
                    "1 - Busca por CNPJ.\n" +
                    "2 - Sair.");
            op = scan.nextLine();
            switch (op) {
                case "1":
                    System.out.println("Digite o CNPJ: ");
                    cnpjDigitado = scan.nextLine().replaceAll("\\D", "");
                    if (cnpjDigitado.length() == 14) {
                        cnpjBusca(cnpjDigitado);
                        break;
                    }else{
                        System.out.println("CNPJ inválido.\n");
                    }
                    break;

                case "2":
                    op = "2";
                    System.out.println("Programa Encerrado!");
                    System.out.println("\n");
                    break;
            }
        } while (!op.equals("2"));
        scan.close();
    }
        public static void cnpjBusca (String cnpj){
            Gson gson = new Gson();
            try {
                String json = ConsomeApi.buscaCnpj(cnpj);
                Empresa emp = gson.fromJson(json, Empresa.class);

                SocioDAO socio = new SocioDAO();
                EmpresaDAO empresa = new EmpresaDAO();

                if(!empresa.existeEmpresa(emp.getCnpj())){
                    empresa.salvarEmpresa(emp);
                    for(Socio s : emp.getQsa()){
                        socio.salvarSocio(s, emp.getCnpj());
                    }
                    empresa.listarEmpresas(emp.getCnpj());
                    socio.listarSocio(emp.getCnpj());
                }
                else{
                    empresa.listarEmpresas(emp.getCnpj());
                    socio.listarSocio(emp.getCnpj());
                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }



