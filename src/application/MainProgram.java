package application;

import listModule.ListExercise;
import queueModule.QueueExercise;
import stackModule.StackExercise;

import java.util.Scanner;

public class MainProgram {
    private boolean running = true;
    private Exercise exercise;

    public static void main(String[] args){
        MainProgram program = new MainProgram();
        program.run();
    }

    private void selectExercise(Scanner scanner){
        boolean validOption;

        do {
            validOption = true;

            System.out.println("\n----- MENÚ PRINCIPAL --------");
            System.out.println("0. Salir");
            System.out.println("1. Test Exercise");
            System.out.println("2. List Exercise");
            System.out.println("3. Stack Exercise");
            System.out.println("4. Queue Exercise");
            System.out.print("Seleccionar una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion){
                case "0":
                    running = false;
                    System.out.println("Finalizando programa.");
                    break;
                case "1":
                    exercise = new TestExercise(scanner);
                    break;
                case "2":
                    exercise = new ListExercise(scanner);
                    break;
                case "3":
                    exercise = new StackExercise(scanner);
                case "4":
                    exercise = new QueueExercise(scanner);
                default:
                    System.out.println("Opcion invalida, intente nuevamente.");
                    validOption = false;
            }

        } while (!validOption);
    }


    private void run(){
        Scanner scanner = new Scanner(System.in);

        while (running){
            selectExercise(scanner);

            if (exercise != null){//Cuando el usuario elige "0", exercise es null (nunca se asignó nada porque no eligió ningún ejercicio). Entonces exercise.run() va a explotar con un NullPointerException.
                exercise.run();
            }
        }

        scanner.close();
        System.out.println("Programa finalizado. ");
    }
}
