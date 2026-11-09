package br.com.fiap.calorias.model;

public enum UsuarioRole {
    ADMIN("admin"),
    USER("usuario");

    private String role;

    UsuarioRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return this.role;
    }

}


