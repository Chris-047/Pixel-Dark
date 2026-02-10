package menumostra;
import dao.UsuarioDAO;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.time.LocalDateTime;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import model.Usuario;


public class JFrameConta extends javax.swing.JFrame {    

    
public class GradientPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(173, 216, 230);
        Color color2 = new Color(150, 150, 150);
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);
    }
}
    
private Usuario usuario;
public static String nickname;
public static String nasceu;
public static String homo;

   
    public JFrameConta() {
        initComponents();
        
       homem.setIcon(new ImageIcon(getClass().getResource("/imagem_image/funcmenu.png")));
       mulher.setIcon(new ImageIcon(getClass().getResource("/imagem_image/clientemenu.png")));
       voltar.setIcon(new ImageIcon(getClass().getResource("/menumostra/botaoVoltar.png"))); 
        
     this.setLocationRelativeTo(null);     
     
    }

   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fundo = new GradientPanel();
        Comboano = new javax.swing.JComboBox<>();
        Combomes = new javax.swing.JComboBox<>();
        Combodia = new javax.swing.JComboBox<>();
        titulo = new javax.swing.JLabel();
        masculino = new javax.swing.JRadioButton();
        feminino = new javax.swing.JRadioButton();
        voltar = new javax.swing.JButton();
        proximo = new javax.swing.JButton();
        homem = new javax.swing.JLabel();
        mulher = new javax.swing.JLabel();
        sexo = new javax.swing.JLabel();
        EscreverNome = new javax.swing.JTextField();
        nick = new javax.swing.JLabel();
        senha = new javax.swing.JLabel();
        cofir = new javax.swing.JLabel();
        Outro = new javax.swing.JRadioButton();
        EscreverSenha = new javax.swing.JPasswordField();
        ConfirmarPassword = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Criando Conta");
        setIconImage(new ImageIcon(getClass().getResource("/br/com/image/logo.png")).getImage());
        setResizable(false);

        fundo.setBackground(new java.awt.Color(153, 153, 153));

        Comboano.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        Comboano.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2024", "2023", "2022", "2021", "2020", "2019", "2018", "2017", "2016", "2015", "2014", "2013", "2012", "2011", "2010", "2009", "2008", "2007", "2006", "2005", "2004", "2003", "2002", "2001", "2000", "1999", "1998", "1997", "1996", "1995", "1994", "1993", "1992", "1991", "1990", "1989", "1988", "1987", "1986", "1985", "1984", "1983", "1982", "1981", "1980", "1979", "1978", "1977", "1976", "1975", "1974", "1973", "1972", "1971", "1970", "1969", "1968", "1967", "1966", "1965", "1964", "1963", "1962", "1961", "1960", "1959", "1958", "1957", "1956", "1955", "1954", "1953", "1952", "1951", "1950", "1949", "1948", "1947", "1946", "1945", "1944", "1943", "1942", "1941", "1940", "1939", "1938", "1937", "1936", "1935", "1934", "1933", "1932", "1931", "1930", "1929", "1928", "1927", "1926", "1925", "1924", "1923", "1922", "1921", "1920", "1919", "1918", "1917", "1916", "1915", "1914", "1913", "1912", "1911", "1910", "1909", "1908", "1907", "1906", "1905", "1904", "1903", "1902", "1901", "1900" }));
        Comboano.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Combomes.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        Combomes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto ", "Setembro ", "Outubro ", "Novembro", "Dezembro" }));
        Combomes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Combomes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CombomesActionPerformed(evt);
            }
        });

        Combodia.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        Combodia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));
        Combodia.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        titulo.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        titulo.setText("Data de nascimento :");

        masculino.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        masculino.setText("Masculino");
        masculino.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        masculino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                masculinoActionPerformed(evt);
            }
        });

        feminino.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        feminino.setText("Feminino");
        feminino.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        feminino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femininoActionPerformed(evt);
            }
        });

        voltar.setFont(new java.awt.Font("Dialog", 0, 8)); // NOI18N
        voltar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        voltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                voltarActionPerformed(evt);
            }
        });

        proximo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        proximo.setText("Criar conta");
        proximo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        proximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                proximoActionPerformed(evt);
            }
        });

        sexo.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        sexo.setText("Gênero");

        EscreverNome.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        EscreverNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EscreverNomeActionPerformed(evt);
            }
        });

        nick.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        nick.setText("Nickname :");

        senha.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        senha.setText("Senha :");

        cofir.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        cofir.setText("Confirmar senha :");

        Outro.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        Outro.setText("Outro");
        Outro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        EscreverSenha.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        EscreverSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EscreverSenhaActionPerformed(evt);
            }
        });

        ConfirmarPassword.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        javax.swing.GroupLayout fundoLayout = new javax.swing.GroupLayout(fundo);
        fundo.setLayout(fundoLayout);
        fundoLayout.setHorizontalGroup(
            fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fundoLayout.createSequentialGroup()
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(voltar)
                    .addGroup(fundoLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sexo)
                            .addGroup(fundoLayout.createSequentialGroup()
                                .addComponent(homem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(Outro)
                                    .addGroup(fundoLayout.createSequentialGroup()
                                        .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(masculino)
                                            .addGroup(fundoLayout.createSequentialGroup()
                                                .addGap(7, 7, 7)
                                                .addComponent(Combodia, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(fundoLayout.createSequentialGroup()
                                                .addGap(9, 9, 9)
                                                .addComponent(Combomes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(26, 26, 26)
                                                .addComponent(Comboano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(fundoLayout.createSequentialGroup()
                                                .addGap(27, 27, 27)
                                                .addComponent(mulher)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(feminino, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addGroup(fundoLayout.createSequentialGroup()
                                        .addGap(26, 26, 26)
                                        .addComponent(titulo))
                                    .addGroup(fundoLayout.createSequentialGroup()
                                        .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(senha)
                                            .addComponent(nick))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(EscreverNome, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(fundoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cofir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(EscreverSenha, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                            .addComponent(ConfirmarPassword, javax.swing.GroupLayout.Alignment.LEADING)))
                    .addGroup(fundoLayout.createSequentialGroup()
                        .addGap(113, 113, 113)
                        .addComponent(proximo, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        fundoLayout.setVerticalGroup(
            fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fundoLayout.createSequentialGroup()
                .addComponent(voltar)
                .addGap(4, 4, 4)
                .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Combodia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Combomes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Comboano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(sexo)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fundoLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(homem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(masculino, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mulher, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fundoLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(feminino, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(Outro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(nick)
                    .addComponent(EscreverNome, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(senha)
                    .addComponent(EscreverSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(fundoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cofir)
                    .addComponent(ConfirmarPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(48, 48, 48)
                .addComponent(proximo)
                .addGap(33, 33, 33))
        );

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

    private void proximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_proximoActionPerformed
String pass = String.valueOf(EscreverSenha.getPassword()).trim();
String confirmarPass = String.valueOf(ConfirmarPassword.getPassword()).trim();
String name = (EscreverNome.getText()).trim();

try {
    if (name.isEmpty() && pass.isEmpty() && confirmarPass.isEmpty()) {
        JOptionPane.showMessageDialog(null,"Preencha os dados para criar uma conta!","ERRO", JOptionPane.QUESTION_MESSAGE);
        return;
    }    
    if (!name.isEmpty() && (pass.isEmpty() || confirmarPass.isEmpty())) {
         JOptionPane.showMessageDialog(null, "Preencha os campos de Senha e Confirmar senha!","ERRO", JOptionPane.QUESTION_MESSAGE);
         return;
    }

    if (name.isEmpty()) {
        JOptionPane.showMessageDialog(null,"O campo Nome não pode estar vázio!","ERRO", JOptionPane.QUESTION_MESSAGE);
        return;
    }           
       
}catch (Exception e) {} 

nickname = EscreverNome.getText();        

String nome = EscreverNome.getText();
String senha = new String(EscreverSenha.getPassword());
String confirmar = new String(ConfirmarPassword.getPassword());
String genero = "";

if (senha.equals(confirmar)) {
    new jogo().setVisible(true);
   this.dispose();


if (masculino.isSelected()) {
    genero = "Masculino";
} else if (feminino.isSelected()) {
    genero  = "Feminino";
} else if (Outro.isSelected()) {
    genero  = "Outro";
} else {
    genero  = "Não informado";
}

String diaStr = Combodia.getSelectedItem().toString();
String mesStr = Combomes.getSelectedItem().toString();
String anoStr = Comboano.getSelectedItem().toString();

int mes = 1;
switch (mesStr) {
    case "Janeiro": mes = 1; break;
    case "Fevereiro": mes = 2; break;
    case "Março": mes = 3; break;
    case "Abril": mes = 4; break;
    case "Maio": mes = 5; break;
    case "Junho": mes = 6; break;
    case "Julho": mes = 7; break;
    case "Agosto": mes = 8; break;
    case "Setembro": mes = 9; break;
    case "Outubro": mes = 10; break;
    case "Novembro": mes = 11; break;
    case "Dezembro": mes = 12; break;
}

int dia = Integer.parseInt(diaStr);
int ano = Integer.parseInt(anoStr);

LocalDateTime nascimento = LocalDateTime.of(ano, mes, dia, 0, 0);


UsuarioDAO dao = new UsuarioDAO();
usuario = new Usuario(nome, senha, nascimento, genero);
dao.cadastrarUsuario(usuario);
UsuarioDAO.usuarioLogado = usuario;   
   
} else {
   JOptionPane.showMessageDialog(null,"Os campos senha e confirmar senha devem ser compatíveis","ERRO", JOptionPane.WARNING_MESSAGE);
        
        
String dia = Combodia.getSelectedItem().toString();
String mes = Combomes.getSelectedItem().toString();
String ano = Comboano.getSelectedItem().toString();

nasceu = dia + " de " + mes + " de " + ano;

if (masculino.isSelected()) {
   homo = "Masculino";
            }
else if (feminino.isSelected()) {
    homo = "Feminino";
}

else if (Outro.isSelected()) {
    homo = "Não definido ";
}
}     
    }//GEN-LAST:event_proximoActionPerformed

    private void voltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarActionPerformed
        new PrimeiraTela().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_voltarActionPerformed

    private void masculinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_masculinoActionPerformed
      
    }//GEN-LAST:event_masculinoActionPerformed

    private void femininoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_femininoActionPerformed
        
    }//GEN-LAST:event_femininoActionPerformed

    private void EscreverNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EscreverNomeActionPerformed
       
    }//GEN-LAST:event_EscreverNomeActionPerformed

    private void EscreverSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EscreverSenhaActionPerformed
        
    }//GEN-LAST:event_EscreverSenhaActionPerformed

    private void CombomesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CombomesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CombomesActionPerformed

   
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
            java.util.logging.Logger.getLogger(JFrameConta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFrameConta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFrameConta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrameConta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFrameConta().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Comboano;
    private javax.swing.JComboBox<String> Combodia;
    private javax.swing.JComboBox<String> Combomes;
    private javax.swing.JPasswordField ConfirmarPassword;
    private javax.swing.JTextField EscreverNome;
    private javax.swing.JPasswordField EscreverSenha;
    private javax.swing.JRadioButton Outro;
    private javax.swing.JLabel cofir;
    private javax.swing.JRadioButton feminino;
    private javax.swing.JPanel fundo;
    private javax.swing.JLabel homem;
    private javax.swing.JRadioButton masculino;
    private javax.swing.JLabel mulher;
    private javax.swing.JLabel nick;
    private javax.swing.JButton proximo;
    private javax.swing.JLabel senha;
    private javax.swing.JLabel sexo;
    private javax.swing.JLabel titulo;
    private javax.swing.JButton voltar;
    // End of variables declaration//GEN-END:variables
}
