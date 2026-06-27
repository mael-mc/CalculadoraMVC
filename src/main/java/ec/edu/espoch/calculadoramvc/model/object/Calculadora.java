
package ec.edu.espoch.calculadoramvc.model.object;


public class Calculadora {
    
    private double numero1;
    private double numero2;

    
    public Calculadora(double numero1, double numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public double getNumero1() {
        return numero1;
    }

    public double getNumero2() {
        return numero2;
    }
    
}

