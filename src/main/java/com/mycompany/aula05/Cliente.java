
package com.mycompany.aula05;


public class Cliente {
    private String nome;
    private String senha;
    
    public Cliente (String nome, String senha) {
        this.nome = nome;
        this.senha = senha;
    }
    
    public boolean validarSenha(String senhaDigitada) {
        return this.senha.equals(senhaDigitada);
    }
    
    public String getNome(){
        return nome;
    }
}
