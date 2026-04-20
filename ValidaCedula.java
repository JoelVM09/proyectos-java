package Lab_lenguaje3;
import java.util.Scanner;

/*⦁	Elabora un programa que contenga una clase “ValidaCedula” con los atributos: 
“digitoVerificador”, “cedula”.  Debe contener una rutina que devuelva como resultado si la cedula 
ingresada es verdadera o falsa y cuál es el digito verificador calculado para ambos casos, 
a partir de la cédula pedida al usuario por pantalla.  */


public class ValidaCedula {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int digitoVerificador; 
        String cedula; 

        System.out.println("Ingrese su cedula: ");
        cedula = sc.nextLine();

        //verificar que la cedula ingresada tenga exactamente 11 digitos.
        if (cedula.length() != 11) {
        System.out.println("Cedula invalida, debe tener 11 digitos.");
        return;

        }


        int suma = 0;

    //Convertir los digitos de la cedula en tipo entero.
    for (int i = 0; i < 10; i++) {
    int digito = Character.getNumericValue(cedula.charAt(i));
    
    /*para conseguir el patron de multiplicacion del algoritmo de Luhn, alternando 1 y 2 para los 
    10 primeros digitos.*/
    if (i % 2 == 0) {
        digito *= 1;
    } else {
        digito *= 2;
    }
    
    if (digito > 9) {
        digito -= 9;
    }
    
    suma += digito;
    }

    digitoVerificador = (10 - (suma % 10)) % 10;
    int digitoCedula = Character.getNumericValue(cedula.charAt(10));

    if (digitoVerificador == digitoCedula) {
        System.out.println("Cedula valida");
    } else {
        System.out.println("Cedula invalida ");
    }
    System.out.println("Digito verificador calculado: " + digitoVerificador);
        }


    
}
