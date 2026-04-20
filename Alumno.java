package Lab_lenguaje3;
import java.util.Scanner; 

/*Hacer un programa que implemente una clase Alumno que contenga los atributos: nombre, 
apellidos y calificación. Dichos datos deben ser capturados por teclado. Al capturar la 
calificación de un alumno en un curso universitario, escriba "Aprobado" en caso de que el 
promedio sea satisfactorio, es decir mayor o igual a 70, "Reprobado" si es menor o igual a 69 
y mayor o igual a 31 y en caso de que sea menor de 31, entonces debe decir "Retirado".  
Luego crear una clase PruebaAlumno que instancie cada uno de los atributos y los muestre por 
pantalla.  */

public class Alumno {

    public String nombre;
    public String apellido;
    public double calificacion; 

    public Alumno(String nombre, String apellido, double calificacion){
        
        this.nombre = nombre;
        this.apellido = apellido; 
        this.calificacion = calificacion; 

    }

     public void mostrar(){

        System.out.println("--- Informacion del Alumno ---");
        System.out.println("Nombre:     " + nombre);
        System.out.println("Apellidos:    " + apellido);
        System.out.println("Calificacion:       " + calificacion);
        System.out.println("-----------------------------");
        System.out.println();
    }

    public void estado(){

        if(calificacion >= 70 ){

            System.out.println("---- Estado -----");
            System.out.println(" APROBADO!");
            System.out.println("-----------------");

        }else if(calificacion >= 31  && calificacion < 70 ){

            System.out.println("---- Estado -----");
            System.out.println(" REPROBADO!");
            System.out.println("-----------------");

        }else{
            
            System.out.println("---- Estado -----");
            System.out.println(" RETIRADO!");
            System.out.println("-----------------");

        }

        
    }




    
}

//Joel VM
