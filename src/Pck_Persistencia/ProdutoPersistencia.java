package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ProdutoModel;

/**
 * Classe de Persistência para Produto
 * Responsável por executar as operações de banco de dados
 */
public class ProdutoPersistencia {
    
    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    PreparedStatement oPrepared;
    ResultSet oResultSet;
    
    private static final String login = "root";
    private static final String senha = "root";
    
    /**
     * Insere um novo produto no banco de dados
     * @param oProdutoModel Objeto com os dados do produto
     */
    public void inserirProduto(ProdutoModel oProdutoModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_INS_PRODUTO(?, ?, ?)");
                oCall.setString(1, oProdutoModel.getA03_descricao());
                oCall.setDouble(2, oProdutoModel.getA03_valor_unitario());
                oCall.setInt(3, oProdutoModel.getA03_estoque());
                
                oCall.execute();
                System.out.println("Produto inserido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Altera os dados de um produto existente
     * @param oProdutoModel Objeto com os dados do produto
     */
    public void alterarProduto(ProdutoModel oProdutoModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_ALT_PRODUTO(?, ?, ?, ?)");
                oCall.setInt(1, oProdutoModel.getA03_codigo());
                oCall.setString(2, oProdutoModel.getA03_descricao());
                oCall.setDouble(3, oProdutoModel.getA03_valor_unitario());
                oCall.setInt(4, oProdutoModel.getA03_estoque());
                
                oCall.execute();
                System.out.println("Produto alterado com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Remove um produto do banco de dados
     * @param oProdutoModel Objeto com o código do produto
     */
    public void removerProduto(ProdutoModel oProdutoModel) {
        try {
            try {
                oCall = oConectar.getConexao(login, senha).prepareCall("CALL PROC_REM_PRODUTO(?)");
                oCall.setInt(1, oProdutoModel.getA03_codigo());
                
                oCall.execute();
                System.out.println("Produto removido com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
    }
    
    /**
     * Consulta todos os produtos
     * @return Lista de produtos
     */
    public List<ProdutoModel> consultarProdutos() {
        List<ProdutoModel> listaProdutos = new ArrayList<>();
        try {
            try {
                oPrepared = oConectar.getConexao(login, senha).prepareStatement("SELECT * FROM PRODUTO_03");
                oResultSet = oPrepared.executeQuery();
                
                while (oResultSet.next()) {
                    ProdutoModel produto = new ProdutoModel();
                    produto.setA03_codigo(oResultSet.getInt("A03_codigo"));
                    produto.setA03_descricao(oResultSet.getString("A03_descricao"));
                    produto.setA03_valor_unitario(oResultSet.getDouble("A03_valor_unitario"));
                    produto.setA03_estoque(oResultSet.getInt("A03_estoque"));
                    
                    listaProdutos.add(produto);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            oConectar.desconectar();
        }
        return listaProdutos;
    }
}
