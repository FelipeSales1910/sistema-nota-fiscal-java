package Pck_Control;

import java.util.List;

import Pck_Model.ClienteModel;
import Pck_Persistencia.ClientePersistencia;

/**
 * Classe Control para Cliente
 * Responsável por intermediar a comunicação entre View e Persistência
 */
public class ClienteControl {
    
    ClienteModel oClienteModel = new ClienteModel();
    ClientePersistencia oClientePersistencia = new ClientePersistencia();
    
    /**
     * Insere um novo cliente
     */
    public void inserirCliente(String nome, String endereco, String telefone, String cpf, double credito) {
        oClienteModel.setA01_nome(nome);
        oClienteModel.setA01_endereco(endereco);
        oClienteModel.setA01_telefone(telefone);
        oClienteModel.setA01_cpf(cpf);
        oClienteModel.setA01_credito(credito);
        oClientePersistencia.inserirCliente(oClienteModel);
    }
    
    /**
     * Altera os dados de um cliente
     */
    public void alterarCliente(int codigo, String nome, String endereco, String telefone, String cpf, double credito) {
        oClienteModel.setA01_codigo(codigo);
        oClienteModel.setA01_nome(nome);
        oClienteModel.setA01_endereco(endereco);
        oClienteModel.setA01_telefone(telefone);
        oClienteModel.setA01_cpf(cpf);
        oClienteModel.setA01_credito(credito);
        oClientePersistencia.alterarCliente(oClienteModel);
    }
    
    /**
     * Remove um cliente
     */
    public void removerCliente(int codigo) {
        oClienteModel.setA01_codigo(codigo);
        oClientePersistencia.removerCliente(oClienteModel);
    }
    
    /**
     * Consulta todos os clientes
     */
    public List<ClienteModel> consultarClientes() {
        return oClientePersistencia.consultarClientes();
    }
}
