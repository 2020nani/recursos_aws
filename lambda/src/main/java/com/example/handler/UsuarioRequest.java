package com.example.handler;

public class UsuarioRequest {
    private String nome;
    private String email;
    private String cep;

    public Usuario toEntity(String logradouro, String s3Url) {
        Usuario u = new Usuario();
        u.nome = nome;
        u.email = email;
        u.logradouro = logradouro;
        u.urlS3 = s3Url;
        return u;
    }

    public boolean isValido() {
        return cep != null && !cep.isBlank();
    }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
}
