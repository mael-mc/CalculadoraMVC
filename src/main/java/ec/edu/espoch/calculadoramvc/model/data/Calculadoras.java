
package ec.edu.espoch.calculadoramvc.model.data;

import ec.edu.espoch.calculadoramvc.model.object.Calculadora;


public class Calculadoras {
    
public double sumar(Calculadora c){

    return c.getNumero1()+c.getNumero2();

}

public double restar(Calculadora c){

    return c.getNumero1()-c.getNumero2();

}

public double multiplicar(Calculadora c){

    return c.getNumero1()*c.getNumero2();

}

public double dividir(Calculadora c){

    if(c.getNumero2()==0){

        return 0;

    }


    return c.getNumero1()/c.getNumero2();

}

}
