package Pck_View;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import Pck_Control.ClienteControl;
import Pck_Model.ClienteModel;


public class ClienteView extends JFrame implements ActionListener {
    
    private static final long serialVersionUID = 1L;
    
    // Componentes da interface
    JLabel jl_nome, jl_endereco, jl_telefone, jl_cpf, jl_credito, jl_codigo;
    JTextField jt_nome, jt_endereco, jt_telefone, jt_cpf, jt_credito, jt_codigo;
    JButton jb_inserir, jb_alterar, jb_remover, jb_consultar;
    JTextArea jta_resultado;
    JScrollPane jsp_resultado;
    
    ClienteControl oClienteControl = new ClienteControl();
    
    public ClienteView() {
        setTitle("Gerenciamento de Clientes - Sistema Nota Fiscal");
        setBounds(100, 100, 600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Labels
        jl_codigo = new JLabel("Código:");
        jl_codigo.setBounds(20, 20, 100, 20);
        
        jl_nome = new JLabel("Nome:");
        jl_nome.setBounds(20, 50, 100, 20);
        
        jl_endereco = new JLabel("Endereço:");
        jl_endereco.setBounds(20, 80, 100, 20);
        
        jl_telefone = new JLabel("Telefone:");
        jl_telefone.setBounds(20, 110, 100, 20);
        
        jl_cpf = new JLabel("CPF:");
        jl_cpf.setBounds(20, 140, 100, 20);
        
        jl_credito = new JLabel("Crédito:");
        jl_credito.setBounds(20, 170, 100, 20);
        
        // TextFields
        jt_codigo = new JTextField("");
        jt_codigo.setBounds(130, 20, 200, 20);
        
        jt_nome = new JTextField("");
        jt_nome.setBounds(130, 50, 200, 20);
        
        jt_endereco = new JTextField("");
        jt_endereco.setBounds(130, 80, 200, 20);
        
        jt_telefone = new JTextField("");
        jt_telefone.setBounds(130, 110, 200, 20);
        
        jt_cpf = new JTextField("");
        jt_cpf.setBounds(130, 140, 200, 20);
        
        jt_credito = new JTextField("");
        jt_credito.setBounds(130, 170, 200, 20);
        
        // Buttons
        jb_inserir = new JButton("Inserir");
        jb_inserir.setBounds(20, 210, 100, 30);
        
        jb_alterar = new JButton("Alterar");
        jb_alterar.setBounds(130, 210, 100, 30);
        
        jb_remover = new JButton("Remover");
        jb_remover.setBounds(240, 210, 100, 30);
        
        jb_consultar = new JButton("Consultar");
        jb_consultar.setBounds(350, 210, 100, 30);
        
        // TextArea para resultados
        jta_resultado = new JTextArea();
        jta_resultado.setEditable(false);
        jsp_resultado = new JScrollPane(jta_resultado);
        jsp_resultado.setBounds(20, 260, 550, 180);
        
        // Adicionar componentes ao frame
        getContentPane().setLayout(null);
        getContentPane().add(jl_codigo);
        getContentPane().add(jt_codigo);
        getContentPane().add(jl_nome);
        getContentPane().add(jt_nome);
        getContentPane().add(jl_endereco);
        getContentPane().add(jt_endereco);
        getContentPane().add(jl_telefone);
        getContentPane().add(jt_telefone);
        getContentPane().add(jl_cpf);
        getContentPane().add(jt_cpf);
        getContentPane().add(jl_credito);
        getContentPane().add(jt_credito);
        getContentPane().add(jb_inserir);
        getContentPane().add(jb_alterar);
        getContentPane().add(jb_remover);
        getContentPane().add(jb_consultar);
        getContentPane().add(jsp_resultado);
        
        // Adicionar listeners
        jb_inserir.addActionListener(this);
        jb_alterar.addActionListener(this);
        jb_remover.addActionListener(this);
        jb_consultar.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jb_inserir) {
            try {
                String nome = jt_nome.getText();
                String endereco = jt_endereco.getText();
                String telefone = jt_telefone.getText();
                String cpf = jt_cpf.getText();
                double credito = Double.parseDouble(jt_credito.getText());
                
                oClienteControl.inserirCliente(nome, endereco, telefone, cpf, credito);
                JOptionPane.showMessageDialog(this, "Cliente inserido com sucesso!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao inserir cliente: " + ex.getMessage());
            }
        }
        
        if (e.getSource() == jb_alterar) {
            try {
                int codigo = Integer.parseInt(jt_codigo.getText());
                String nome = jt_nome.getText();
                String endereco = jt_endereco.getText();
                String telefone = jt_telefone.getText();
                String cpf = jt_cpf.getText();
                double credito = Double.parseDouble(jt_credito.getText());
                
                oClienteControl.alterarCliente(codigo, nome, endereco, telefone, cpf, credito);
                JOptionPane.showMessageDialog(this, "Cliente alterado com sucesso!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao alterar cliente: " + ex.getMessage());
            }
        }
        
        if (e.getSource() == jb_remover) {
            try {
                int codigo = Integer.parseInt(jt_codigo.getText());
                oClienteControl.removerCliente(codigo);
                JOptionPane.showMessageDialog(this, "Cliente removido com sucesso!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao remover cliente: " + ex.getMessage());
            }
        }
        
        if (e.getSource() == jb_consultar) {
            try {
                List<ClienteModel> listaClientes = oClienteControl.consultarClientes();
                jta_resultado.setText("");
                
                for (ClienteModel cliente : listaClientes) {
                    jta_resultado.append("Código: " + cliente.getA01_codigo() + "\n");
                    jta_resultado.append("Nome: " + cliente.getA01_nome() + "\n");
                    jta_resultado.append("Endereço: " + cliente.getA01_endereco() + "\n");
                    jta_resultado.append("Telefone: " + cliente.getA01_telefone() + "\n");
                    jta_resultado.append("CPF: " + cliente.getA01_cpf() + "\n");
                    jta_resultado.append("Crédito: R$ " + cliente.getA01_credito() + "\n");
                    jta_resultado.append("----------------------------------------\n");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao consultar clientes: " + ex.getMessage());
            }
        }
    }
    
    private void limparCampos() {
        jt_codigo.setText("");
        jt_nome.setText("");
        jt_endereco.setText("");
        jt_telefone.setText("");
        jt_cpf.setText("");
        jt_credito.setText("");
    }
    
    public static void main(String[] args) {
        ClienteView obj_interface = new ClienteView();
        obj_interface.setVisible(true);
    }
}
