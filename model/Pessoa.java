package model;

public abstract class Pessoa {

    protected String nome;
    protected int idade;
    protected char sexo;

    public Pessoa(String nome, int idade, char sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    public abstract String apresentar();

    public String getNome() {
        return nome;
    }

    public char getSexo() {
        return sexo;
    }
}