package Ex05;

public class Main {
    public static void main(String[] args) {

        //cria cada objeto recebendo as informações da classe
        Pessoa clara = new Pessoa("Clara", 22, "Porto", "clara@email.com", 12345678);
        Pessoa bia = new Pessoa("Beatriz", 30, "Porto", "bia@email.com", 98745632);
        Pessoa ines = new Pessoa("Inês", 28, "Gaia", "ines@email.com", 45665844);
        Pessoa aline = new Pessoa("Aline", 27, "Valongo", "aline@email.com",9987895);

        //exibir detalhes do objetos pessoa
        clara.exibirDetalhes();
        bia.exibirDetalhes();
        ines.exibirDetalhes();
        aline.exibirDetalhes();

        //instanciar agendacvom informações da classe
        Agenda contactosAgenda1 = new Agenda(2020, 9856231);
        Agenda contactosAgenda2 = new Agenda(2026, 8495461);
        Agenda contactosAngenda3 = new Agenda(2023, 9546515);
        Agenda contactosAgenda4 = new Agenda(2019, 554655);

        //adicionar pessoa a agenda
        contactosAgenda1.adicionarPessoa(clara);
        contactosAgenda2.adicionarPessoa(bia);
        contactosAngenda3.adicionarPessoa(ines);
        contactosAgenda4.adicionarPessoa(aline);

        //impressão agenda
        contactosAgenda1.imprmirListarContactos();
    }
}
