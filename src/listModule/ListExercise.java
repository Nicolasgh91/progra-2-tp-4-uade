package listModule;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import application.Exercise;


public class ListExercise extends Exercise {
    private int currentPhase = 0;
    private boolean firstTime = true;
    //private List<String> list;
    //private SimpleList<String> list;
    private SimpleLinkedList<String> list;

    public ListExercise(Scanner scanner){
        super(scanner);
        //list = new ArrayList<>();// <> Java infiere que es <String> por el tipo de list
        //list = new SimpleArrayList<>();
        list = new SimpleLinkedList<>();

    }

    private void menuLogic(){
        if (this.firstTime){
            firstTime = false;
            System.out.println("\n-----Comenzando el programa de List Exercise! Bienvenido. ----------\n");
        } else {
                System.out.println("\n----- El estado actual de la lista es: ----------\n");

                if (list.isEmpty()){
                    System.out.println("La lista esta vacia");
                } else {
                    System.out.println("La listan no esta vacia");
                }

                System.out.println("El tamaño de la lista es de: " + list.size());
                System.out.println("Los elementos de la lista son: " + iterarLista(this.list) + "\n");
        }

        System.out.println("Menu de opciones: Seleccione a continuacion una opcion mediante su numero");
        System.out.println("0. Volver al menu principal ");
        System.out.println("1. Agregar elemento ");
        System.out.println("2. Remover por indice ");
        System.out.println("3. Remover por referencia ");
        System.out.println("4. Limpiar lista \n");

        try {
            int opcionUsuario = Integer.parseInt(scanner.nextLine());
            if (opcionUsuario >= 0 && opcionUsuario <= 4){
                currentPhase = opcionUsuario;
                if (currentPhase == 0){
                    running = false;//Vuelvo al menu principal
                }
            } else {
                System.out.println("Por favor indique un numero entre las opciones disponibles");
            }

        } catch (Exception e) {
            System.out.println("Por favor indique un numero para elegir entre las opciones disponibles.");
        }
    }

    private String iterarLista(SimpleList<String> lista){
        String acumulador = "";
        for (int i = 0; i < lista.size(); i++){
            acumulador += lista.get(i);

            if (i < lista.size() -1){//Omito agregar una coma al final del ultimo elemento.
                acumulador += ", ";
            }
        }
        return acumulador;
    }


    @Override
    protected void exerciseLogic() {
        switch (currentPhase){
            case 0:
                menuLogic();
                break;
            case 1:
                addLogic();
                break;
            case 2:
                removeByIndexLogic();
                break;
            case 3:
                removeByReferenceLogic();
                break;
            case 4:
                clearLogic();
                break;
        }
    }


    private void addLogic(){
        while (true){
            System.out.println("Ingrese el dato a agregar: ");
            String elementoUsuario = scanner.nextLine();
            this.list.add(elementoUsuario);

            System.out.println("Elemento {"+ elementoUsuario + "} agregado exitosamente.");
            System.out.println("La lista ahora tiene los siguientes elementos: "+ iterarLista(list));
            System.out.println("Queres cargar otro elemento? si/no : \n");

            String deseaContinuar = scanner.nextLine();
            if (deseaContinuar.equalsIgnoreCase("si")){
                currentPhase = 1;
            } else if (deseaContinuar.equalsIgnoreCase("no")){
                currentPhase = 0;
                break;
            } else{
                System.out.println("Indique si o no.\n");
            }
        }
    }

    private void removeByIndexLogic(){
        while (true){
            System.out.println("\n Indique el indice del elemento a remover: ");

            try {
                int opcionUsuario = Integer.parseInt(scanner.nextLine());

                if (opcionUsuario >= 0 && opcionUsuario < this.list.size()){
                    System.out.println("Elemento {" + list.get(opcionUsuario) + "} en la posicion " + opcionUsuario + " removido. \n ");
                    list.remove(opcionUsuario);
                    System.out.println("La lista actual queda: "+ iterarLista(list));
                    System.out.println("Queres eliminar otro elemento? si/no");

                    String deseaContinuar = scanner.nextLine();

                    if (deseaContinuar.equalsIgnoreCase("no")){
                        currentPhase = 0;
                        break;
                    }

                } else {
                    System.out.println("No hay elementos en el indice indicado. La cantidad de elementos actuales son: " + list.size() + "\n ");
                }

            } catch (NumberFormatException e){
                System.out.println("Por favor indique un numero.");
            }
        }
    }

    private void removeByReferenceLogic(){
        while (true){
            System.out.println("Indique la referencia del elemento a eliminar: ");
            String opcionUsuario = scanner.nextLine();

            if (list.contains(opcionUsuario)){
                System.out.println("Elemento encontrado y eliminado.");
                list.remove(opcionUsuario);
                System.out.println("La lista actualizada es: " +iterarLista(list));

                System.out.println("Queres eliminar otro elemento por referencia? si/no: ");
                String deseaContinuar = scanner.nextLine();

                if (deseaContinuar.equalsIgnoreCase("no")){
                    currentPhase = 0;
                    break;
                } else if (!deseaContinuar.equalsIgnoreCase("si") && !deseaContinuar.equalsIgnoreCase("no")) {
                    System.out.println("Por favor indique una opcion mediante si o no. ");
                }
            } else {
                System.out.println("No se encontró la referencia. Intente nuevamente.");
            }
        }
    }

    private void clearLogic(){
        if (list.isEmpty()){
            System.out.println("La lista ya está vacia.");
        } else {
            list.clear();
            System.out.println("Lista vaciada exitosamente.");
            System.out.println("El tamaño de la lista es de: "+ list.size());
        }
        currentPhase = 0;
    }

}
