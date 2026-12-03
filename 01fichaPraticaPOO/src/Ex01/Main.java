package Ex01;

public class Main {
    public static void main(String[] args) {
     Pessoa pessoa1 = new Pessoa("Clara", 22, 1.53);
     Pessoa pessoa2 = new Pessoa("Bia", 30, 1.70);

        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());

        System.out.println("*******************************");

        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());

    }
}