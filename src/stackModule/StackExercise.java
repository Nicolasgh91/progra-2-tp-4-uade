package stackModule;
import application.Exercise;

import java.sql.SQLOutput;
import java.util.Scanner;

public class StackExercise extends Exercise {
    private int currentPhase = 0;
    private boolean firstTime = true;
    private SimpleStack<String> stack;

    public StackExercise(Scanner scanner) {
        super(scanner);
        stack = new SimpleArrayStack<>();
        //stack = new SimpleLinkedStack<>();
    }

    @Override
    protected void exerciseLogic() {
        switch (currentPhase) {
            case 0:
                menuLogic();
                break;
            case 1:
                push();
                break;
            case 2:
                pop();
                break;
            case 3:
                peek();
                break;
            case 4:
                clear();
                break;
        }
    }

    private void menuLogic(){
        if (firstTime){
            firstTime = false;
            System.out.println("Arrancando el ejercicio con Stack");
        } else {
            System.out.println("Estado actual:");

            if (stack.isEmpty()){
                System.out.println("La lista está vacia.");
            } else {
                System.out.println("Tamaño: "+ stack.size());
            }
        }

        System.out.println("Menú de opciones: ");
        System.out.println("0. Volver al menu principal");
        System.out.println("1. Agregar elemento");
        System.out.println("2. Remover ultimo elemento)");
        System.out.println("3. Ver cual es el ultimo elemento)");
        System.out.println("4. Vaciar la lista)");

        try {
            int opcion = Integer.parseInt(scanner.nextLine());

            if (opcion >= 0 && opcion <= 4){
                currentPhase = opcion;
                if (currentPhase == 0){
                    running = false; //Vuelvo al menu principal de la aplicacion (no el de este ejercicio)
                }
            } else {
                System.out.println("La opcion indicada no es valida. Ingrese un numero entre 0 y 4.");
            }
        } catch (NumberFormatException e){
            System.out.println("Ingrese un numero para poder elegir entre las opciones disponibles.");
        }
    }

    private void push(){
        while (true){
            System.out.println("Ingrese un nuevo dato: ");
            String dato = scanner.nextLine();
            stack.push(dato);

            System.out.println("Elemento {"+ dato + "} agregado!");
            System.out.println("El tamaño actual es: "+ stack.size());

            System.out.println("Queres agregar otro elemento? si/no");
            String continuar = scanner.nextLine();
            if (continuar.equalsIgnoreCase("no")){
                currentPhase = 0;
                break;
            } else if (!continuar.equalsIgnoreCase("si")){
                System.out.println("Por favor indique si o no para avanzar.");
            }
        }
    }

    private void pop(){
        while (true){
            if (stack.isEmpty()){
                System.out.println("La lista está vacia. Nada para remover!");
                currentPhase = 0;
                break;
            } else {
                String dato = stack.pop();
                System.out.println("Elemento removido: "+ dato);
                System.out.println("Tamaño actual: "+ stack.size());
                System.out.println("Queres remover otro elemento? si/no");
                String continuar = scanner.nextLine();
                if (continuar.equalsIgnoreCase("no")){
                    currentPhase = 0;
                    break;
                } else if (!continuar.equalsIgnoreCase("si")){
                    System.out.println("Por favor indique si o no para avanzar.");
                }
            }
        }
    }

    private void peek(){
        if (stack.isEmpty()){
            System.out.println("La lista esta vacia");
        } else {
            String dato = stack.peek();
            System.out.println("El elemento proximo es: "+ dato);
        }
        currentPhase = 0; //Automaticamente vuelvo al menu. Siempre peek va a devolver el mismo elemento.
    }

    private void clear(){
        if (stack.isEmpty()){
            System.out.println("La lista ya estaba vacia! Nada para remover. Vuelva prontos");
        } else {
            stack.clear();
            System.out.println("Lista vaciada exitosamente.");
            System.out.println("Tamaño actuañ: "+ stack.size());
        }
        currentPhase = 0;//Idem, al limpiar, vuelvo automaticamente al menu.
    }






}
