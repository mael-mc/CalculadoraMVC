
package ec.edu.espoch.calculadoramvc.controller.interfaces;

import ec.edu.espoch.calculadoramvc.model.access.InterCalculadora;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class InterCalculadoraController {
    
@FXML
private TextField txtNumero1;


@FXML
private TextField txtNumero2;


@FXML
private Label lblResultado;



InterCalculadora calculadora =
new InterCalculadora();



@FXML
public void sumar(){

double a =
Double.parseDouble(txtNumero1.getText());

double b =
Double.parseDouble(txtNumero2.getText());


lblResultado.setText(
String.valueOf(
calculadora.sumar(a,b)
));

}



@FXML
public void restar(){

double a =
Double.parseDouble(txtNumero1.getText());

double b =
Double.parseDouble(txtNumero2.getText());


lblResultado.setText(
String.valueOf(
calculadora.restar(a,b)
));

}



@FXML
public void multiplicar(){

double a =
Double.parseDouble(txtNumero1.getText());

double b =
Double.parseDouble(txtNumero2.getText());


lblResultado.setText(
String.valueOf(
calculadora.multiplicar(a,b)
));

}



@FXML
public void dividir(){

double a =
Double.parseDouble(txtNumero1.getText());

double b =
Double.parseDouble(txtNumero2.getText());


lblResultado.setText(
String.valueOf(
calculadora.dividir(a,b)
));

}

    
}
