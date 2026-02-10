package dao;

import connectMySql.ConnectFactory;
import java.sql.*;
import java.time.LocalDateTime;


public class HorarioDAO {
    
    private Connection con;

    public HorarioDAO() {
        this.con = new ConnectFactory().getConnection();
    }

    
    public void registrarInicioJogo(int idUsuario) {
      String verificaSql = "SELECT id_horario FROM horario WHERE usuario_id_usuario = ?";
    String insertSql = "INSERT INTO horario (horario_login, usuario_id_usuario) VALUES (?, ?)";
    String updateSql = "UPDATE horario SET horario_login = ?, horario_fim_de_jogo = NULL WHERE usuario_id_usuario = ?";

    try (PreparedStatement checkStmt = con.prepareStatement(verificaSql)) {
        checkStmt.setInt(1, idUsuario);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
           
            try (PreparedStatement updateStmt = con.prepareStatement(updateSql)) {
                updateStmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
                updateStmt.setInt(2, idUsuario);
                updateStmt.executeUpdate();
            }
        } else {
            
            try (PreparedStatement insertStmt = con.prepareStatement(insertSql)) {
                insertStmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
                insertStmt.setInt(2, idUsuario);
                insertStmt.executeUpdate();
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
  
    public void registrarFimJogo(int idUsuario) {
        String sql = "UPDATE horario SET horario_fim_de_jogo = ? WHERE usuario_id_usuario = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(2, idUsuario);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

    

