package menumostra;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import model.Usuario;
import javax.swing.JOptionPane;

public class Perfil extends javax.swing.JFrame {
    
       
    public class GradientPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(75, 0, 130);
        Color color2 = new Color(138, 43, 226);
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);
    }
}
     private Usuario usuario;  
    
    public Perfil() {
        initComponents();
                
        this.setLocationRelativeTo(null);
        
         ImageIcon icon = new ImageIcon(
        ClassLoader.getSystemResource("menumostra/sobre.png")
         );
         ImageIcon icone = new ImageIcon(
        ClassLoader.getSystemResource("menumostra/voltar.png")
         );
           ImageIcon ico = new ImageIcon(
        ClassLoader.getSystemResource("imagem_image/usuariooo.png")
         );
            ImageIcon iconecio = new ImageIcon(
        ClassLoader.getSystemResource("imagem_image/masAzul.png")
         );
            ImageIcon icony = new ImageIcon(
        ClassLoader.getSystemResource("menumostra/femRosa.png")
         );    

        
jMenu2Ajuda.setIcon(new ImageIcon(ClassLoader.getSystemResource("menumostra/sobre.png")));
jMenuVoltar.setIcon(new ImageIcon(ClassLoader.getSystemResource("menumostra/voltar.png")));
iconePerfilLegal.setIcon(new ImageIcon(ClassLoader.getSystemResource("imagem_image/usuariooo.png")));
iconeMasculinoazull.setIcon(new ImageIcon(ClassLoader.getSystemResource("imagem_image/masAzul.png")));
iconeFemininoRosa.setIcon(new ImageIcon(ClassLoader.getSystemResource("menumostra/femRosa.png")));
iconeCalendario.setIcon(new ImageIcon(ClassLoader.getSystemResource("imagem_image/calendario.png")));
 
        
        name.setText(JFrameConta.nickname);
        
        jLabelNascimento.setText(JFrameConta.nasceu);
        jLabelGenero.setText(JFrameConta.homo);
        
    }   
    
    
public Perfil(Usuario usuario) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.usuario = usuario;
        preencherCampos();
    }

private void preencherCampos() {
        if (usuario != null) {
            name.setText(usuario.getNome());
            jLabelGenero.setText(usuario.getGenero());
            jLabelNascimento.setText(usuario.getNascimento().toLocalDate().toString());
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelFundo = new GradientPanel();
        jLabelNascimento = new javax.swing.JLabel();
        jLabelGenero = new javax.swing.JLabel();
        tituloGenero = new javax.swing.JLabel();
        tituloNascimento = new javax.swing.JLabel();
        NomeUSuario = new javax.swing.JLabel();
        name = new javax.swing.JLabel();
        iconeMasculinoazull = new javax.swing.JLabel();
        iconeFemininoRosa = new javax.swing.JLabel();
        iconePerfilLegal = new javax.swing.JLabel();
        iconeCalendario = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuVoltar = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu2Ajuda = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Perfil");
        setIconImage(new ImageIcon(getClass().getResource("/br/com/image/logo.png")).getImage());
        setResizable(false);

        jPanelFundo.setBackground(new java.awt.Color(204, 204, 255));

        jLabelNascimento.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabelNascimento.setForeground(new java.awt.Color(204, 204, 204));

        jLabelGenero.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabelGenero.setForeground(new java.awt.Color(204, 204, 204));

        tituloGenero.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        tituloGenero.setForeground(new java.awt.Color(255, 255, 255));
        tituloGenero.setText("Gênero");

        tituloNascimento.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        tituloNascimento.setForeground(new java.awt.Color(255, 255, 255));
        tituloNascimento.setText("Nascimento");

        NomeUSuario.setBackground(new java.awt.Color(255, 255, 255));
        NomeUSuario.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        NomeUSuario.setForeground(new java.awt.Color(255, 255, 255));
        NomeUSuario.setText("Nome de usuário ");

        name.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        name.setForeground(new java.awt.Color(204, 204, 204));

        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jButton1.setText("Comentário");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Deseja deixar seu comentário ?");

        javax.swing.GroupLayout jPanelFundoLayout = new javax.swing.GroupLayout(jPanelFundo);
        jPanelFundo.setLayout(jPanelFundoLayout);
        jPanelFundoLayout.setHorizontalGroup(
            jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFundoLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(name, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addComponent(NomeUSuario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(iconePerfilLegal)
                        .addContainerGap(335, Short.MAX_VALUE))))
            .addGroup(jPanelFundoLayout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jLabelNascimento, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanelFundoLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addComponent(tituloNascimento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(iconeCalendario)
                        .addContainerGap(424, Short.MAX_VALUE))
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addComponent(tituloGenero)
                        .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelFundoLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(iconeMasculinoazull)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(iconeFemininoRosa))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFundoLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1)
                                .addGap(23, 23, 23))))
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabelGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1)
                        .addGap(92, 92, 92))))
        );
        jPanelFundoLayout.setVerticalGroup(
            jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFundoLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NomeUSuario)
                    .addComponent(iconePerfilLegal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(name, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(tituloGenero)
                            .addComponent(iconeMasculinoazull)
                            .addComponent(iconeFemininoRosa))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanelFundoLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(31, 31, 31)
                        .addComponent(jButton1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addGroup(jPanelFundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tituloNascimento, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(iconeCalendario, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelNascimento, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(74, Short.MAX_VALUE))
        );

        jMenuVoltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/menumostra/voltar.png"))); // NOI18N
        jMenuVoltar.setText("Voltar");

        jMenuItem1.setText("Voltar");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenuVoltar.add(jMenuItem1);

        jMenuItem2.setText("Sair");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenuVoltar.add(jMenuItem2);

        jMenuBar1.add(jMenuVoltar);

        jMenu2Ajuda.setText("Ajuda");

        jMenuItem3.setText("Sobre");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu2Ajuda.add(jMenuItem3);

        jMenuBar1.add(jMenu2Ajuda);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelFundo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelFundo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
new jogo().setVisible(true);
this.dispose();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
new Sobre().setVisible(true);
this.dispose();
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
       if (JOptionPane.showConfirmDialog(null,"Deseja sair do programa?","CONFIRMAÇÃO",JOptionPane.YES_NO_CANCEL_OPTION)== JOptionPane.YES_OPTION){
        System.exit(0);}
    
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
new TelaFedeebeck().setVisible(true);
this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Perfil.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Perfil.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Perfil.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Perfil.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Perfil().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel NomeUSuario;
    private javax.swing.JLabel iconeCalendario;
    private javax.swing.JLabel iconeFemininoRosa;
    private javax.swing.JLabel iconeMasculinoazull;
    private javax.swing.JLabel iconePerfilLegal;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelGenero;
    private javax.swing.JLabel jLabelNascimento;
    private javax.swing.JMenu jMenu2Ajuda;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenu jMenuVoltar;
    private javax.swing.JPanel jPanelFundo;
    private javax.swing.JLabel name;
    private javax.swing.JLabel tituloGenero;
    private javax.swing.JLabel tituloNascimento;
    // End of variables declaration//GEN-END:variables
}
