
package ec.edu.espoch.calculadoramvc.controller.model;

import ec.edu.espoch.calculadoramvc.model.access.InterCalculadora;


public class ControllerModel {
    
     private InterCalculadora calculadora;


    public ControllerModel(){

        calculadora = new InterCalculadora();

    }



    public double sumar(double numero1, double numero2){

        return calculadora.sumar(numero1, numero2);

    }



    public double restar(double numero1, double numero2){

        return calculadora.restar(numero1, numero2);

    }



    public double multiplicar(double numero1, double numero2){

        return calculadora.multiplicar(numero1, numero2);

    }



    public double dividir(double numero1, double numero2){

        return calculadora.dividir(numero1, numero2);

    }
    
}
