package application;
import java.util.Scanner;

public class TestExercise extends Exercise{

    public TestExercise(Scanner scanner) {
        super(scanner);
    }

    @Override
    protected void exerciseLogic() {
        System.out.println("\n------- Bienvenido al test exersice -----------");
        System.out.println("Este es un ejercicio de prueba.");
        System.out.print("Presione Enter para volver al menú principal...");

        scanner.nextLine();//nextLine() lee toda la línea de texto hasta que encuentra un carácter de salto de línea (\n), el cual se genera cuando el usuario presiona la tecla Enter.
        running = false;
    }
}
