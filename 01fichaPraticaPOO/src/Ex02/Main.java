package Ex02;

public class Main {
    public static void main(String[] args) {
        //String nome, String rua, String cidade, String corFachada, int numeroAndares, boolean temGaragem
    Edificio edificioParis = new Edificio("Edifício Paris", "Prof Urbano M. 70", "Vila nova de gaia", "Branco,", 16, false);

        // antes do set
        System.out.println(edificioParis.getNome());
        System.out.println(edificioParis.getRua());
        System.out.println(edificioParis.getCidade());
        System.out.println(edificioParis.getCorFachada());
        System.out.println(edificioParis.getNumeroAndares());
        System.out.println(edificioParis.getTemGaragem());

    edificioParis.setCorFachada("Azul");

        // depois do set
        System.out.println(edificioParis.getNome());
        System.out.println(edificioParis.getRua());
        System.out.println(edificioParis.getCidade());
        System.out.println(edificioParis.getCorFachada());
        System.out.println(edificioParis.getNumeroAndares());
        //System.out.println(edificioParis.getTemGaragem());
        if (edificioParis.getTemGaragem()){
            System.out.println("Tem garagem...");
        } else {
            System.out.println("Não tem garagem...");
        }
    }
}