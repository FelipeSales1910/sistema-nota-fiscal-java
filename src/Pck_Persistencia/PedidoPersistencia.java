package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Pck_DAO.ConexaoMySql;
import Pck_Model.PedidoModel;

/**
 * Classe de Persistência para Pedido
 * Responsável por executar as operações de banco de dados
 */
public class PedidoPersistencia {
    
    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    PreparedStatement oPrepared;
    ResultSet oResultSet;
    
    private static final String login = "root";
    private static final String senha = "root";
    
    /**
     * Insere um novo pedido no banco de dados
     * @param oPedidoModel Objeto com os dados do pedido
     */
    public void inserirPedido(PedidoModel oPedidoModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_INS_PEDIDO(?, ?, ?)");
                oCall.setDate(1, oPedidoModel.getA02_data());
                oCall.setDouble(2, oPedidoModel.getA02_valor_total());
                oCall.setInt(3, oPedidoModel.getA01_codigo());
                
                oCall.execute();
                System.out.println("Pedido inserido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Altera os dados de um pedido existente
     * @param oPedidoModel Objeto com os dados do pedido
     */
    public void alterarPedido(PedidoModel oPedidoModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_ALT_PEDIDO(?, ?, ?, ?)");
                oCall.setInt(1, oPedidoModel.getA02_codigo());
                oCall.setDate(2, oPedidoModel.getA02_data());
                oCall.setDouble(3, oPedidoModel.getA02_valor_total());
                oCall.setInt(4, oPedidoModel.getA01_codigo());
                
                oCall.execute();
                System.out.println("Pedido alterado com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Remove um pedido do banco de dados
     * @param oPedidoModel Objeto com o código do pedido
     */
    public void removerPedido(PedidoModel oPedidoModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_REM_PEDIDO(?)");
                oCall.setInt(1, oPedidoModel.getA02_codigo());
                
                oCall.execute();
                System.out.println("Pedido removido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Consulta todos os pedidos
     * @return Lista de pedidos
     */
    public List<PedidoModel> consultarPedidos() {
        List<PedidoModel> listaPedidos = new ArrayList<>();
        try {
            try {
                oPrepared = oConectar.getConexao(login, senha).prepareStatement("SELECT * FROM PEDIDO_02");
                oResultSet = oPrepared.executeQuery();
                
                while (oResultSet.next()) {
                    PedidoModel pedido = new PedidoModel();
                    pedido.setA02_codigo(oResultSet.getInt("A02_codigo"));
                    pedido.setA02_data(oResultSet.getDate("A02_data"));
                    pedido.setA02_valor_total(oResultSet.getDouble("A02_valor_total"));
                    pedido.setA01_codigo(oResultSet.getInt("A01_codigo"));
                    
                    listaPedidos.add(pedido);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
        return listaPedidos;
    }
}
