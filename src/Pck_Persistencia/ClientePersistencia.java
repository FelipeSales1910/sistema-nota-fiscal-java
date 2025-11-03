package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ClienteModel;

/**
 * Classe de Persistência para Cliente
 * Responsável por executar as operações de banco de dados
 */
public class    ClientePersistencia {
    
    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    PreparedStatement oPrepared;
    ResultSet oResultSet;
    
    private static final String login = "root";
    private static final String senha = "root";
    
    /**
     * Insere um novo cliente no banco de dados
     * @param oClienteModel Objeto com os dados do cliente
     */
    public void inserirCliente(ClienteModel oClienteModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_INS_CLIENTE(?, ?, ?, ?, ?)");
                oCall.setString(1, oClienteModel.getA01_nome());
                oCall.setString(2, oClienteModel.getA01_endereco());
                oCall.setString(3, oClienteModel.getA01_telefone());
                oCall.setString(4, oClienteModel.getA01_cpf());
                oCall.setDouble(5, oClienteModel.getA01_credito());
                
                oCall.execute();
                System.out.println("Cliente inserido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Altera os dados de um cliente existente
     * @param oClienteModel Objeto com os dados do cliente
     */
    public void alterarCliente(ClienteModel oClienteModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_ALT_CLIENTE(?, ?, ?, ?, ?, ?)");
                oCall.setInt(1, oClienteModel.getA01_codigo());
                oCall.setString(2, oClienteModel.getA01_nome());
                oCall.setString(3, oClienteModel.getA01_endereco());
                oCall.setString(4, oClienteModel.getA01_telefone());
                oCall.setString(5, oClienteModel.getA01_cpf());
                oCall.setDouble(6, oClienteModel.getA01_credito());
                
                oCall.execute();
                System.out.println("Cliente alterado com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Remove um cliente do banco de dados
     * @param oClienteModel Objeto com o código do cliente
     */
    public void removerCliente(ClienteModel oClienteModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_REM_CLIENTE(?)");
                oCall.setInt(1, oClienteModel.getA01_codigo());
                
                oCall.execute();
                System.out.println("Cliente removido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Consulta todos os clientes
     * @return Lista de clientes
     */
    public List<ClienteModel> consultarClientes() {
        List<ClienteModel> listaClientes = new ArrayList<>();
        try {
            try {
                oPrepared = oConectar.getConexao(login, senha).prepareStatement("SELECT * FROM CLIENTE_01");
                oResultSet = oPrepared.executeQuery();
                
                while (oResultSet.next()) {
                    ClienteModel cliente = new ClienteModel();
                    cliente.setA01_codigo(oResultSet.getInt("A01_codigo"));
                    cliente.setA01_nome(oResultSet.getString("A01_nome"));
                    cliente.setA01_endereco(oResultSet.getString("A01_endereco"));
                    cliente.setA01_telefone(oResultSet.getString("A01_telefone"));
                    cliente.setA01_cpf(oResultSet.getString("A01_cpf"));
                    cliente.setA01_credito(oResultSet.getDouble("A01_credito"));
                    
                    listaClientes.add(cliente);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
        return listaClientes;
    }
}
