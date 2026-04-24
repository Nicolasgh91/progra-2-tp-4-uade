package queueModule;
import application.Exercise;
import java.util.Scanner;

public class QueueExercise extends Exercise {
    private int currentPhase = 0;
    private boolean firstTime = true;
    private SimpleQueue<String> queue;

    public QueueExercise(Scanner scanner) {
        super(scanner);
        queue = new SimpleArrayQueue<>();
        //queue = new SimpleLinkedQueue<>();
    }

    @Override
    protected void exerciseLogic() {
        switch (currentPhase) {
            case 0:
                menu();
                break;
            case 1:
                enqueue();
                break;
            case 2:
                dequeue();
                break;
            case 3:
                peek();
                break;
            case 4:
                clear();
                break;
        }
    }


    private void menu(){
        if (firstTime){
            System.out.println("Bienvenido al ejercicio de QUeue");
            firstTime = false;
        } else {
            if (queue.isEmpty()){
                System.out.println("No hay elementos");
            } else {
                System.out.println("Estado actual: "+ queue.size() + " elementos.");
            }
        }

        System.out.println("Menú de opciones:");
        System.out.println("0. Volver al menú principal");
        System.out.println("1. Agregar elemento al final)");
        System.out.println("2. Remover primer elemento)");
        System.out.println("3. Ver primer elemento)");
        System.out.println("4. Vaciar la cola");

        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            if (opcion >= 0 && opcion <= 4) {
                currentPhase = opcion;
                if (currentPhase == 0) {
                    running = false; // Vuelve al menú principal del progrmaa
                }
            } else {
                System.out.println("Por favor indique un número entre las opciones disponibles.");
            }

        }catch(NumberFormatException e){
            System.out.println("Por favor indique un número válido.");
        }
    }

    private void enqueue(){
        while (true) {
            System.out.println("Ingresa el dato a agregar: ");
            String dato = scanner.nextLine();
            System.out.println("Elemento: "+ dato + " agregado");
            System.out.println("Tamaño actual: "+ queue.size());
            System.out.println("Queres continuar? si/no");
            String respuesta = scanner.nextLine();
            if (respuesta.equalsIgnoreCase("no")) {
                currentPhase = 0;
                break;
            } else if (!respuesta.equalsIgnoreCase("si")) {
                System.out.println("Indica si o no para avanzar");
            }

        }
    }

    public void dequeue(){
        while (true){
            if (queue.isEmpty()){
                System.out.println("La lista esta vacia, nada para eliminar.");
                currentPhase = 0;
                break;
            } else {

            String elemento = queue.dequeue();
            System.out.println("Removido el elemento: "+ elemento);
            System.out.println("Tamaño: "+queue.size());
            System.out.println("Queres continuar? si/no");
            String respuesta = scanner.nextLine();
                if (respuesta.equalsIgnoreCase("no")) {
                    currentPhase = 0;
                    break;
                } else if (!respuesta.equalsIgnoreCase("si")) {
                    System.out.println("Indica si o no para avanzar");
                }
            }
        }
    }

    private void peek(){
        if (queue.isEmpty()){
            System.out.println("No hay elementos en la lista.");
        } else {
            String elemento = queue.peek();
            System.out.println("El primer elemento de la lista es: " +elemento);
        }
        currentPhase = 0;
    }

    private void clear(){
        if (queue.isEmpty()){
            System.out.println("No habia nada para eliminar");
        } else {
            queue.clear();
            System.out.println("Lista vaciada exitosamente.");
            System.out.println("Tamaño actual: "+ queue.size());
        }
        currentPhase = 0;
    }

}


