package Ex04;

public class Circulo {
    private String cor;
    private double raio;

    //contrutor
    public Circulo(String cor, double raio){
        this.cor = cor;
        this.raio = raio;
    }

    //método acesso

    public String getCor(){
        return this.cor;
    }

    public double getRaio() {
        return raio;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    //métodos (calculo)
    public  double calcularArea(){
       return  3.14*(this.raio*this.raio);
    }

    public  double calcularPerimetro(){
       return 3.14*3.14*this.raio;
    }

}
