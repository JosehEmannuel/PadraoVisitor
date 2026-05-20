package padroescomportamentais.visitor.model;

import padroescomportamentais.visitor.visitor.Visitor;

public abstract class Pessoa {

    protected String nome;
    protected int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public abstract String accept(Visitor visitor);

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}