package model;

public class Paciente extends Usuario {
    private String cpf;
    private int idade;

    public Paciente(String nome, String email, String cpf, int idade) {
        super(nome, email);
        this.cpf = cpf;
        this.idade = idade;
    }

    public String getCpf()  { return cpf; }
    public int getIdade()   { return idade; }

    @Override
    public String toString() {
        return nome + " | CPF: " + cpf + " | Idade: " + idade;
    }
}
