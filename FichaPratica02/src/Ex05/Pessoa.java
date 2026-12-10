package Ex05;

public class Pessoa {
    private String nome;
    private int idade;
    private String cidade;
    private String email;
    private  int telefone;

    public  Pessoa(String nome, int idade, String cidade, String email, int telefone){
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telefone = telefone;
    }

    public void exibirDetalhes(){
        System.out.println(
                "Olá! Aqui estão os dados da pessoa:\n" +
                        "--------------------------------\n" +
                        "Nome: " + this.nome + "\n" +
                        "Idade: " + this.idade + " anos\n" +
                        "Cidade: " + this.cidade + "\n" +
                        "Telefone: " + this.telefone + "\n" +
                        "--------------------------------\n"
        );
    }

}
