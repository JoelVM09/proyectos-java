package Lab_lenguaje3;
import java.util.Scanner; 

/*Hacer un programa que contenga una clase “Contraseña”, que al recibir por pantalla como datos el 
atributo contraseña, determine si la misma es fuerte o débil. Debe determinar si tiene mínimo dos 
letras mayúsculas, más de cuatro minúsculas y más de tres números para validar que la contraseña 
es fuerte, de lo contrario, entonces es débil y debe pedirle que la ingrese nuevamente.  */

public class Contraseña {


    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        String contraseña; 
        

        while(true){

        int mayusculas = 0, minusculas = 0, numeros = 0;

        System.out.println("Ingrese su nueva contraseña: ");
        contraseña = sc.nextLine(); 


        //Para convertir en tipo char. 
        for (int i = 0; i < contraseña.length(); i++) {
        char c = contraseña.charAt(i);

         if (Character.isUpperCase(c)) {
        mayusculas++;

    } else if (Character.isLowerCase(c)) {
        minusculas++;
        
    } else if (Character.isDigit(c)) {
        numeros++;

    }

        }//fin del for.

            //verificacion. 
        if (mayusculas >= 2 && minusculas > 4 && numeros > 3) {
            System.out.println("Contraseña fuerte");

            break;
        } else {

            System.out.println("Contraseña debil ");

        }


    }//fin del while

}

    
}

//Joel VM
