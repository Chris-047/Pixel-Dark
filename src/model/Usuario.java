
package model;


import java.time.LocalDateTime;


public class Usuario {
    
    
    //tela de usuario Banco de dados
    private int id;
    private String nome;
    private String senha;
    private LocalDateTime nascimento;
    private String genero;
    
     public void setNickname(String nome) {
       this.nome = nome;
    }

    public Usuario(String nome, String senha, LocalDateTime nascimento, String genero) {
    
        this.nome = nome;
        this.senha = senha;
        this.nascimento = nascimento;
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public LocalDateTime getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDateTime nascimento) {
        this.nascimento = nascimento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

  
    
    
    
    
}
