package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ItemModel;

/**
 * Classe de Persistência para Item
 * Responsável por executar as operações de banco de dados
 */
public class ItemPersistencia {
    
    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    PreparedStatement oPrepared;
    ResultSet oResultSet;
    
    private static final String login = "root";
    private static final String senha = "sua_senha_aqui";
    
    /**
     * Insere um novo item no banco de dados
     * @param oItemModel Objeto com os dados do item
     */
    public void inserirItem(ItemModel oItemModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_INS_ITEM(?, ?, ?, ?)");
                oCall.setInt(1, oItemModel.getA02_codigo());
                oCall.setInt(2, oItemModel.getA03_codigo());
                oCall.setInt(3, oItemModel.getA04_quantidade());
                oCall.setDouble(4, oItemModel.getA04_valor_item());
                
                oCall.execute();
                System.out.println("Item inserido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Altera os dados de um item existente
     * @param oItemModel Objeto com os dados do item
     */
    public void alterarItem(ItemModel oItemModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_ALT_ITEM(?, ?, ?, ?, ?)");
                oCall.setInt(1, oItemModel.getA04_codigo());
                oCall.setInt(2, oItemModel.getA02_codigo());
                oCall.setInt(3, oItemModel.getA03_codigo());
                oCall.setInt(4, oItemModel.getA04_quantidade());
                oCall.setDouble(5, oItemModel.getA04_valor_item());
                
                oCall.execute();
                System.out.println("Item alterado com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Remove um item do banco de dados
     * @param oItemModel Objeto com o código do item
     */
    public void removerItem(ItemModel oItemModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_REM_ITEM(?)");
                oCall.setInt(1, oItemModel.getA04_codigo());
                
                oCall.execute();
                System.out.println("Item removido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Consulta todos os itens
     * @return Lista de itens
     */
    public List<ItemModel> consultarItens() {
        List<ItemModel> listaItens = new ArrayList<>();
        try {
            try {
                oPrepared = oConectar.getConexao(login, senha).prepareStatement("SELECT * FROM ITEM_04");
                oResultSet = oPrepared.executeQuery();
                
                while (oResultSet.next()) {
                    ItemModel item = new ItemModel();
                    item.setA04_codigo(oResultSet.getInt("A04_codigo"));
                    item.setA02_codigo(oResultSet.getInt("A02_codigo"));
                    item.setA03_codigo(oResultSet.getInt("A03_codigo"));
                    item.setA04_quantidade(oResultSet.getInt("A04_quantidade"));
                    item.setA04_valor_item(oResultSet.getDouble("A04_valor_item"));
                    
                    listaItens.add(item);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
        return listaItens;
    }
    
    /**
     * Consulta itens de um pedido específico
     * @param codigoPedido Código do pedido
     * @return Lista de itens do pedido
     */
    public List<ItemModel> consultarItensPorPedido(int codigoPedido) {
        List<ItemModel> listaItens = new ArrayList<>();
        try {
            try {
                oPrepared = oConectar.getConexao(login, senha).prepareStatement(
                    "SELECT * FROM ITEM_04 WHERE A02_codigo = ?");
                oPrepared.setInt(1, codigoPedido);
                oResultSet = oPrepared.executeQuery();
                
                while (oResultSet.next()) {
                    ItemModel item = new ItemModel();
                    item.setA04_codigo(oResultSet.getInt("A04_codigo"));
                    item.setA02_codigo(oResultSet.getInt("A02_codigo"));
                    item.setA03_codigo(oResultSet.getInt("A03_codigo"));
                    item.setA04_quantidade(oResultSet.getInt("A04_quantidade"));
                    item.setA04_valor_item(oResultSet.getDouble("A04_valor_item"));
                    
                    listaItens.add(item);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
        return listaItens;
    }
}
