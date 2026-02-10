package dao;

import connectMySql.ConnectFactory;
import java.sql.Connection;
import model.Usuario;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class UsuarioDAO {
    
    public void atualizarComentario(int idUsuario, String comentario) {
    String sql = "UPDATE usuario SET comentario = ? WHERE id_usuario = ?";

    try (Connection con = new ConnectFactory().getConnection();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, comentario);
        stmt.setInt(2, idUsuario);
        stmt.executeUpdate();

        System.out.println("Comentário atualizado com sucesso!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public static Usuario usuarioLogado;
    
    public Usuario autenticarUsuario(String nickname, String senha) {
    
        
    
    Usuario usuario = null;
    String sql = "SELECT * FROM usuario WHERE nome = ? AND senha = ?";

    try (Connection con = new ConnectFactory().getConnection();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, nickname);
        stmt.setString(2, senha);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            usuario = new Usuario(
                rs.getString("nome"),
                rs.getString("senha"),
                rs.getTimestamp("nascimento").toLocalDateTime(),
                rs.getString("genero")
                    
                
            );
            usuario.setNickname(rs.getString("nome")); 
            usuario.setId(rs.getInt("id_usuario")); 
            usuario.setNickname(rs.getString("nome"));
    
   
    UsuarioDAO.usuarioLogado = usuario;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    
    return usuario;
}
    
    private Connection con;
    
    public UsuarioDAO() {        
        this.con = new ConnectFactory().getConnection();
    }
    
    public void cadastrarUsuario(Usuario a) {
        String sql = "Insert into usuario(nome, senha, nascimento, genero) " + "values(?,?,?,?)";
        
        
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        ps.setString(1, a.getNome());
        ps.setString(2, a.getSenha());
        LocalDateTime data = a.getNascimento();
        ps.setTimestamp(3, java.sql.Timestamp.valueOf(data));
        ps.setString(4, a.getGenero());
        ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        if(rs.next()) {
            a.setId(rs.getInt(1)); 
        }
        ps.close();      
        
        
        } catch (Exception e) {     
            e.printStackTrace();    
}
    }
}

