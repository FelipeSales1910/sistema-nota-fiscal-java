package Pck_Control;

import java.util.List;

import Pck_Model.ProdutoModel;
import Pck_Persistencia.ProdutoPersistencia;

/**
 * Classe Control para Produto
 * Responsável por intermediar a comunicação entre View e Persistência
 */
public class ProdutoControl {
    
    ProdutoModel oProdutoModel = new ProdutoModel();
    ProdutoPersistencia oProdutoPersistencia = new ProdutoPersistencia();
    
    /**
     * Insere um novo produto
     */
    public void inserirProduto(String descricao, double valorUnitario, int estoque) {
        oProdutoModel.setA03_descricao(descricao);
        oProdutoModel.setA03_valor_unitario(valorUnitario);
        oProdutoModel.setA03_estoque(estoque);
        oProdutoPersistencia.inserirProduto(oProdutoModel);
    }
    
    /**
     * Altera os dados de um produto
     */
    public void alterarProduto(int codigo, String descricao, double valorUnitario, int estoque) {
        oProdutoModel.setA03_codigo(codigo);
        oProdutoModel.setA03_descricao(descricao);
        oProdutoModel.setA03_valor_unitario(valorUnitario);
        oProdutoModel.setA03_estoque(estoque);
        oProdutoPersistencia.alterarProduto(oProdutoModel);
    }
    
    /**
     * Remove um produto
     */
    public void removerProduto(int codigo) {
        oProdutoModel.setA03_codigo(codigo);
        oProdutoPersistencia.removerProduto(oProdutoModel);
    }
    
    /**
     * Consulta todos os produtos
     */
    public List<ProdutoModel> consultarProdutos() {
        return oProdutoPersistencia.consultarProdutos();
    }
}
