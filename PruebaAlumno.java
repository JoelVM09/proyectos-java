package Lab_lenguaje3;
import java.util.Scanner;

//Continuacion de la clase Alumno.

public class PruebaAlumno {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);


        System.out.println("Ingrese el nombre del alumno1: ");
        String nombre1 = sc.nextLine();

        System.out.println("Ingresa el apellido del alumno1: ");
        String apellido1 = sc.nextLine();

        System.out.println("Ingresa la calificacion del alumno1: ");
        double calificacion1 = sc.nextDouble();
        sc.nextLine(); // limpiar el buffer

        Alumno alumno1 = new Alumno(nombre1, apellido1, calificacion1);


        System.out.println("Ingrese el nombre del alumno2: ");
        String nombre2= sc.nextLine();

        System.out.println("Ingresa el apellido del alumno2: ");
        String apellido2 = sc.nextLine();

        System.out.println("Ingresa la calificacion del alumno2: ");
        double calificacion2 = sc.nextDouble();
        sc.nextLine(); // limpiar el buffer

        Alumno alumno2 = new Alumno(nombre2, apellido2, calificacion2);

         System.out.println("Ingrese el nombre del alumno3: ");
        String nombre3 = sc.nextLine();

        System.out.println("Ingresa el apellido del alumno3: ");
        String apellido3 = sc.nextLine();

        System.out.println("Ingresa la calificacion del alumno3: ");
        double calificacion3 = sc.nextDouble();
        sc.nextLine(); // limpiar el buffer

        Alumno alumno3 = new Alumno(nombre3, apellido3, calificacion3);


        alumno1.mostrar();
        alumno1.estado();
        alumno2.mostrar();
        alumno2.estado();
        alumno3.mostrar();
        alumno3.estado();




    }
    
}
