package model;

import java.time.LocalDateTime;


public class Horario {
    
     private int id;
    private LocalDateTime horarioLogin;
    private LocalDateTime horarioFimDeJogo;
    private int usuarioId;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getHorarioLogin() {
        return horarioLogin;
    }
    public void setHorarioLogin(LocalDateTime horarioLogin) {
        this.horarioLogin = horarioLogin;
    }

    public LocalDateTime getHorarioFimDeJogo() {
        return horarioFimDeJogo;
    }
    public void setHorarioFimDeJogo(LocalDateTime horarioFimDeJogo) {
        this.horarioFimDeJogo = horarioFimDeJogo;
    }

    public int getUsuarioId() {
        return usuarioId;
    }
    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }
}

    

