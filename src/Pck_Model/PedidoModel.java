package Pck_Model;

import java.sql.Date;

/**
 * Classe Model para a entidade Pedido
 * Representa a tabela PEDIDO_02 do banco de dados
 */
public class PedidoModel {
    private int a02_codigo;
    private Date a02_data;
    private double a02_valor_total;
    private int a01_codigo; // Código do cliente (FK)
    
    // Construtor vazio
    public PedidoModel() {
    }
    
    // Construtor com parâmetros
    public PedidoModel(int codigo, Date data, double valor_total, int codigo_cliente) {
        this.a02_codigo = codigo;
        this.a02_data = data;
        this.a02_valor_total = valor_total;
        this.a01_codigo = codigo_cliente;
    }
    
    // Getters e Setters
    public int getA02_codigo() {
        return a02_codigo;
    }
    
    public void setA02_codigo(int a02_codigo) {
        this.a02_codigo = a02_codigo;
    }
    
    public Date getA02_data() {
        return a02_data;
    }
    
    public void setA02_data(Date a02_data) {
        this.a02_data = a02_data;
    }
    
    public double getA02_valor_total() {
        return a02_valor_total;
    }
    
    public void setA02_valor_total(double a02_valor_total) {
        this.a02_valor_total = a02_valor_total;
    }
    
    public int getA01_codigo() {
        return a01_codigo;
    }
    
    public void setA01_codigo(int a01_codigo) {
        this.a01_codigo = a01_codigo;
    }
}
