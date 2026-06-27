
package ec.edu.espoch.calculadoramvc.model.access;

import ec.edu.espoch.calculadoramvc.model.data.Calculadoras;
import ec.edu.espoch.calculadoramvc.model.object.Calculadora;


public class InterCalculadora {

Calculadoras operaciones = new Calculadoras();



public double sumar(double a,double b){

    return operaciones.sumar(
    new Calculadora(a,b));

}



public double restar(double a,double b){

    return operaciones.restar(
    new Calculadora(a,b));

}



public double multiplicar(double a,double b){

    return operaciones.multiplicar(
    new Calculadora(a,b));

}



public double dividir(double a,double b){

    return operaciones.dividir(
    new Calculadora(a,b));

}

}
