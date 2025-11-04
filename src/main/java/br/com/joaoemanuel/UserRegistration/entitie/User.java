package br.com.joaoemanuel.UserRegistration.entitie;

import java.time.LocalDate;

public class User {

    private String cpf;
    private String nome;
    private String email;
    private String senha;
    private LocalDate dt_nascimento;

    public User(){}

    public User(String cpf, String nome, String email, String senha, LocalDate dt_nascimento) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.dt_nascimento = dt_nascimento;
    }

    // GET E SET

    // CPF
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // NOME
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    // EMAIL
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // SENHA
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    // DATA DE NASCIMENTO
    public LocalDate getDt_nascimento() {
        return dt_nascimento;
    }
    public void setDt_nascimento(LocalDate dt_nascimento) {
        this.dt_nascimento = dt_nascimento;
    }

}

