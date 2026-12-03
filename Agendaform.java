/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package agenda;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Aluno
 */


public class Agendaform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Agendaform.class.getName());

    private final File arquivo = new File("banco.txt");
    private int indiceSelecionado = -1;

    public Agendaform() {
        initComponents();
        setLocationRelativeTo(null);

        btnSalvar.setEnabled(false);

        try {
            if (arquivo.createNewFile()) {
                System.out.println("Arquivo banco.txt criado.");
            }
        } catch (IOException erro) {
            mostrarErro(erro);
        }

        // Ações dos botões
        jButton2.addActionListener(e -> novo());
        btnSalvar.addActionListener(e -> salvar());
        jButton4.addActionListener(e -> alterar());
        jButton5.addActionListener(e -> excluir());
        jButton1.addActionListener(e -> pesquisar());
        limpar.addActionListener(e -> limparCampos());
    }

    private void mostrarErro(Exception erro) {
        JOptionPane.showMessageDialog(this,
                "Erro: " + erro.getMessage());
    }

    private void limparCampos() {
        txtNome.setText("");
        txtTelefone.setText("");
        txtEndereco.setText("");
        txtPesquisa.setText("");

        indiceSelecionado = -1;

        lblSelecionado.setText("Selecionado: nenhum");

        btnSalvar.setEnabled(false);

        txtNome.requestFocus();
    }

    private boolean validarCampos() {

        if (txtNome.getText().trim().isEmpty()
                || txtTelefone.getText().trim().isEmpty()
                || txtEndereco.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Preencha nome, telefone e endereço.");

            return false;
        }

        if (txtNome.getText().contains("|")
                || txtTelefone.getText().contains("|")
                || txtEndereco.getText().contains("|")) {

            JOptionPane.showMessageDialog(this,
                    "Não use o caractere | nos campos.");

            return false;
        }

        if (txtNome.getText().contains("\n")
                || txtEndereco.getText().contains("\n")
                || txtTelefone.getText().contains("\n")) {

            JOptionPane.showMessageDialog(this,
                    "Não use quebras de linha nos campos.");

            return false;
        }

        return true;
    }

    private String montarRegistro() {

        return txtNome.getText().trim() + "|"
                + txtTelefone.getText().trim() + "|"
                + txtEndereco.getText().trim();
    }

    private List<String> lerRegistros() throws IOException {

        List<String> linhas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                if (!linha.trim().isEmpty()) {
                    linhas.add(linha);
                }
            }
        }

        return linhas;
    }

    private void regravarRegistros(List<String> linhas)
            throws IOException {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(arquivo))) {

            for (String linha : linhas) {

                bw.write(linha);
                bw.newLine();
            }
        }
    }

    private void novo() {

        limparCampos();
        btnSalvar.setEnabled(true);
    }

    private void salvar() {

        if (!validarCampos()) {
            return;
        }

        try {

            List<String> linhas = lerRegistros();

            linhas.add(montarRegistro());

            regravarRegistros(linhas);

            JOptionPane.showMessageDialog(this,
                    "Contato cadastrado com sucesso!");

            limparCampos();

        } catch (IOException erro) {
            mostrarErro(erro);
        }
    }

    private void pesquisar() {

        try {

            int numero = Integer.parseInt(
                    txtPesquisa.getText().trim());

               List<String> linhas = lerRegistros();

            if (numero < 1 || numero > linhas.size()) {

                JOptionPane.showMessageDialog(this,
                        "Registro não encontrado.");

                return;
            }

            indiceSelecionado = numero - 1;

            String[] dados = linhas.get(indiceSelecionado).split("\\|", -1);

            txtNome.setText(dados[0]);
            txtTelefone.setText(dados[1]);
            txtEndereco.setText(dados[2]);

            lblSelecionado.setText(
                    "Selecionado: " + numero);

            btnSalvar.setEnabled(false);

        } catch (NumberFormatException erro) {

            JOptionPane.showMessageDialog(this,
                    "Digite um número de registro válido.");

        } catch (IOException erro) {
            mostrarErro(erro);
        }
    }

    private void alterar() {

        if (!validarCampos()) {
            return;
        }

        if (indiceSelecionado == -1) {

            JOptionPane.showMessageDialog(this,
                    "Pesquise um contato antes de alterar.");

            return;
        }

        try {
            List<String> linhas = lerRegistros();
            if (indiceSelecionado >= linhas.size()) {
                return;
            }

            linhas.set(indiceSelecionado, montarRegistro());

            regravarRegistros(linhas);

            JOptionPane.showMessageDialog(this,
                    "Contato alterado com sucesso!");

            limparCampos();

        } catch (IOException erro) {
            mostrarErro(erro);
        }
    }

    private void excluir() {

        if (indiceSelecionado == -1) {

            JOptionPane.showMessageDialog(this,
                    "Pesquise um contato antes de excluir.");

            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir este contato?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            List<String> linhas = lerRegistros();

            if (indiceSelecionado >= linhas.size()) {
                return;
            }

            linhas.remove(indiceSelecionado);

            regravarRegistros(linhas);

            JOptionPane.showMessageDialog(this,
                    "Contato excluído com sucesso!");

            limparCampos();

        } catch (IOException erro) {
            mostrarErro(erro);
        }
    }
    
    private void excluir(){
        if(indiceSelecionado == -1){
            JOptionPane.showMessageDialog(this, "Pesquise um registro primeiro.");
            return;
        }               
        int resposta = JOptionPane.showConfirmDialog(this,
               "Deseja excluir o resitro"+ indiceSelecionado + "?",
               "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) return;
        try {
            List<String> linhas = lerRegistros();
            if (indiceSelecionado >= linhas.size()){
                JOptionPane.showMessageDialog(this, "Registro não existe mais.");
                limpar();
                return;
            }
            linhas.remove(indiceSelecionado);
            regravarRegistros(linhas);
            JOptionPane.showMessageDialog(this, "Cadastro excluido!");
            limpar();
        } catch (IOException erro) {
            mostrarErro(erro);
        }
    }
    private void mostrarErro(IOException erro){
        JOptionPane.showMessageDialog(this, "Erro ao acessar banco.txt: "+ erro.getMessage());
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblSelecionado = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtTelefone = new javax.swing.JTextField();
        txtEndereco = new javax.swing.JTextField();
        txtPesquisa = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        limpar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("Agenda de contatos");

        lblSelecionado.setText("Selecionado:");

        jLabel4.setText("Nome:");

        jLabel5.setText("Telefone");

        jLabel6.setText("Endereço");

        jLabel7.setText("Número do registro:");

        jButton1.setText("Pesquisar");

        jButton2.setText("Novo");

        btnSalvar.setText("Salvar");

        jButton4.setText("Alterar");

        jButton5.setText("Excluir");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        limpar.setText("Limpar");

        jLabel8.setText("Pesquisa por posição:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSelecionado)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton1))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(185, 185, 185)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(limpar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(jLabel8)))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addGap(8, 8, 8)
                .addComponent(lblSelecionado)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(btnSalvar)
                    .addComponent(jButton4)
                    .addComponent(jButton5)
                    .addComponent(limpar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Agendaform().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel lblSelecionado;
    private javax.swing.JButton limpar;
    private javax.swing.JTextField txtEndereco;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPesquisa;
    private javax.swing.JTextField txtTelefone;
    // End of variables declaration//GEN-END:variables

    private void limpar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
