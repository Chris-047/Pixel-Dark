/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package menumostra;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
/**
 *
 * @author info2520
 */
public class Sobre extends javax.swing.JFrame {
    public class GradientPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(255, 240, 245);
        Color color2 = new Color(255, 182, 193);
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);
    }
}
public class JFrameConta extends javax.swing.JFrame {
    

 }

    public Sobre() {
        initComponents();
        jMenu1.setIcon(new ImageIcon(getClass().getResource("/menumostra/voltar.png")));
        pixel.setIcon(new ImageIcon(getClass().getResource("/menumostra/pixel_dark_palavras_menor.png")));
        
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fundo = new GradientPanel();
        pixel = new javax.swing.JLabel();
        jogo = new javax.swing.JLabel();
        jScrollPaneSobreOJogo = new javax.swing.JScrollPane();
        JogoSobre = new javax.swing.JList<>();
        TituloDesenvolvedores = new javax.swing.JLabel();
        Criadores = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();
        menu = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sobre");
        setIconImage(new ImageIcon(getClass().getResource("/br/com/image/logo.png")).getImage());
        setResizable(false);

        fundo.setBackground(new java.awt.Color(204, 204, 255));

        pixel.setIcon(new javax.swing.ImageIcon("C:\\Users\\info2520\\Documents\\NetBeansProjects\\MenuMostra\\src\\menumostra\\pixel_dark_palavras_menor.png")); // NOI18N

        jogo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jogo.setText("Sobre o Jogo");

        JogoSobre.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Este jogo foi desenvolvido com a proposta de transformar a experiência dos ", "alunos da UTRAMIG em algo divertido, interativo e cheio de desafios.", "Ambientando dentro da própria instituição, o jogador vivência aventuras e ", "missôes assustadoras, mas com um toque lúcido e envolvente.", " ", "Com foco nos alunos da UTRAMIG, o jogo busca unir aprendizado,", "criatividade e diversão em um só espaço. ", " ", "Aqui, os estudantes exploram ", "diferentes ambientes da UTRAMIG, interagem com personagens únicos e ", "enfrentam obstáculos que estimulam raciocínio e estratégia. " };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPaneSobreOJogo.setViewportView(JogoSobre);

        TituloDesenvolvedores.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        TituloDesenvolvedores.setText("Desenvolvedores");

        jList2.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Christiano Junior : Gerente", "Juan Carloss : Designer", "Breno André : Designer", "Amanda Helen : Designer", "Larissa Dias : Arquivista", "Hellen Mara : Arquivista", "Lucca Caldeira : Desenvolvedor", "Andreás Drummond : Designer ", "Lilia : Arquivista", "André Moreira : Designer" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        Criadores.setViewportView(jList2);

        javax.swing.GroupLayout fundoLayout = new javax.swing.GroupLayout(fundo);
        fundo.setLayout(fundoLayout);
        fundoLayout.setHorizontalGroup(
            fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fundoLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(pixel, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jogo)
                    .addComponent(jScrollPaneSobreOJogo, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TituloDesenvolvedores)
                    .addComponent(Criadores, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44))
        );
        fundoLayout.setVerticalGroup(
            fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fundoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jogo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(fundoLayout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(pixel, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25))
                    .addGroup(fundoLayout.createSequentialGroup()
                        .addComponent(jScrollPaneSobreOJogo, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(TituloDesenvolvedores)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(Criadores, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jMenu1.setIcon(new javax.swing.ImageIcon("C:\\Users\\info2520\\Documents\\NetBeansProjects\\Pixel_Dark_Aba\\Pixel_Dark_Aba\\src\\menumostra\\voltar.png")); // NOI18N
        jMenu1.setText("Voltar");

        jMenuItem1.setText("Voltar");
        jMenuItem1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem1);

        jMenuItem2.setText("Sair");
        jMenuItem2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem2);

        menu.add(jMenu1);
        menu.add(jMenu2);

        setJMenuBar(menu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fundo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fundo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
if (JOptionPane.showConfirmDialog(null,"Deseja sair do programa?","CONFIRMAÇÃO",JOptionPane.YES_NO_CANCEL_OPTION)== JOptionPane.YES_OPTION){
        System.exit(0);}
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
new jogo().setVisible(true);
this.dispose();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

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
            java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Sobre().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane Criadores;
    private javax.swing.JList<String> JogoSobre;
    private javax.swing.JLabel TituloDesenvolvedores;
    private javax.swing.JPanel fundo;
    private javax.swing.JList<String> jList2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JScrollPane jScrollPaneSobreOJogo;
    private javax.swing.JLabel jogo;
    private javax.swing.JMenuBar menu;
    private javax.swing.JLabel pixel;
    // End of variables declaration//GEN-END:variables
}
