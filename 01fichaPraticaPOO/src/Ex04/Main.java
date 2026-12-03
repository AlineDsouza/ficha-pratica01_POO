package Ex04;

public class Main {
    public static void main(String[] args) {
    Circulo circulo1 = new Circulo("Azul",10);
    Circulo circulo2 = new Circulo("Verde", 40);

        System.out.println("");

        //infos C1
        System.out.println("Área C1: " + circulo1.calcularArea());
        System.out.println("Perímetro C1: " + circulo1.calcularPerimetro());
        System.out.println("");

        //infos C2
        System.out.println("Área C2: " +circulo2.calcularArea());
        System.out.println("Perímetro C2: " + circulo2.calcularPerimetro());

        System.out.println("");
        System.out.println("IMPRESSÃO RESPOSTA");
        System.out.println("");

        // maior perimetro
        if (circulo1.calcularPerimetro() > circulo2.calcularPerimetro()){
            System.out.println("Maior perímetro " + circulo1.calcularPerimetro());
        }else if (circulo1.calcularPerimetro() < circulo2.calcularPerimetro()) {
            System.out.println("Maior perímetro " + circulo2.calcularPerimetro());
        } else{
            System.out.println("ERRADO!");
        }

        // maior area
        if (circulo1.calcularArea() > circulo2.calcularArea()) {
            System.out.println("A maior área: " + circulo1.calcularArea());
        } else if (circulo1.calcularArea() < circulo2.calcularArea()) {
            System.out.println("A maior área: " + circulo2.calcularArea());
        } else {
            System.out.println("ERRADO!");
        }


    }
}
