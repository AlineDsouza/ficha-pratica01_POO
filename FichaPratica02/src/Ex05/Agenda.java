package Ex05;

public class Agenda {
    private int anoCriacao = 2025;
    private Pessoa[] listaContactos;

    //construtor
    public Agenda(int anoCriacao, int contacto){
        this.anoCriacao = anoCriacao;
        this.listaContactos = new Pessoa[contacto];
    }

    public void  adicionarPessoa(Pessoa novoContacto){
        for (int i = 0; i < this.listaContactos.length; i++) {

            if (this.listaContactos[i] == null){
                this.listaContactos[i] = novoContacto;
                System.out.println("");
                return;
            }
        }
        System.out.println("Agenda já está completa ");
    }

    public void imprmirListarContactos(){
        System.out.println("------------------------");
        for (int i = 0; i < this.listaContactos.length; i++) {
            
        }
    }

    // public  pesquisarContactos( String cidade){
    // this.cidade = cidade;
    // }
}
