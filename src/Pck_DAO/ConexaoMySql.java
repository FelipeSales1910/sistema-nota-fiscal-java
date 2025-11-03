package Pck_DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável pela conexão com o banco de dados MySQL
 */
public class ConexaoMySql {
    
    private String sDriver;
    private String sServidor;
    private String connStr;
    
    static Connection conn;
    
    private static final String login = "root";
    private static final String senha = "root";
    
    /**
     * Construtor que inicializa os parâmetros de conexão
     */
    public ConexaoMySql() {
        this.sDriver = "com.mysql.cj.jdbc.Driver";
        this.sServidor = "localhost";
        this.connStr = "jdbc:mysql://localhost:3306/bd_notafiscal";
    }
    
    /**
     * Estabelece conexão com o banco de dados
     * @param login Login do usuário
     * @param senha Senha do usuário
     * @return Objeto Connection
     * @throws SQLException
     */
    public Connection getConexao(String login, String senha) throws SQLException {
        conn = null;
        try {
            Class.forName(sDriver);
            conn = DriverManager.getConnection(connStr, login, senha);
            System.out.println("Conectado ao banco de dados bd_notafiscal");
            return conn;
        } catch (ClassNotFoundException e) {
            String errorMsg = "Driver MySQL não encontrado";
            throw new SQLException(errorMsg, e);
        } catch (SQLException e) {
            String errorMsg = "Erro ao obter a conexão com o banco de dados";
            throw new SQLException(errorMsg, e);
        }
    }
    
    /**
     * Encerra a conexão com o banco de dados
     */
    public void desconectar() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Desconectado do banco de dados");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
