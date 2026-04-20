package Oracle.rhyminggame;
import java.util.Scanner;


public class RhymeGame {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String animal;

        animal = getAnimal(in);

        if(rhymningAnimal(animal)){
            System.out.println("Este animal rima con cat!");
            } else {
                System.out.println("Este animal no rima!");
                    }


        in.close();

    }//end method main

    private static boolean rhymningAnimal(String animal){

        /*?i = hace la búsqueda case-insensitive, o sea ignora mayúsculas y minúsculas. 
        Así "BAT", "Bat" y "bat" todas funcionan. 
        
        .*at = significa "cualquier cantidad de cualquier carácter" y que debe terminar en "at"*/
        //return animal.matches("(?i).*at");
        return animal.matches("(?i).{1,2}at");

        }//end method rhymningAnimal

    private static String getAnimal(Scanner in){
        System.out.println("Please enter the name of the animal: ");

        return in.nextLine();
        }//end method getAnimal
    
}//fin clase rhymegame
