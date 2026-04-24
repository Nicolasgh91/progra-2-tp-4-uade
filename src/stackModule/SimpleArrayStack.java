package stackModule;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.NoSuchElementException;

public class SimpleArrayStack <E> implements SimpleStack<E>{
    private static final int DEFAULT_CAPACITY = 4;
    private E[] array;
    private int size;

    public SimpleArrayStack(){
        array = (E[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    //Idéntico al de SimpleArrayList.
    private void resize(){
        int capacidad = array.length;
        E[] arrayNew = (E[]) new Object[capacidad * 2];

        for (int i=0; i < capacidad; i++){
            arrayNew[i] = array[i];
        }
        this.array = arrayNew;
    }

    //Idéntico al de SimpleArrayList.
    private void validateSize(int newSize){
        if (newSize > array.length){
            resize();
        }
    }


    /**-------  Metodos contratados de la interfaz -------*/

    //LIFO. el ultimo que entra es el que está "arriba" y sale primero.
    @Override
    public void push(E element) {
        validateSize(size +1);//Valido si hay lugar para el nuevo elemento.
        array[size] = element;
        size++;
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    //Devuelve y elimina el último elemento
    @Override
    public E pop() {
        E removed = null;
        if (!isEmpty()){
            removed = array[size-1];//Accedo al ultimo elemento y lo guardo
            array[size-1] = null;
            System.out.println("Elemento removido");
            size--;
        } else {
            System.out.println("La lista esta vacia");
        }
        return removed;
    }

    //Devuelve el ultimo elemento agregado arriba (al final) sin eliminarlo.
    @Override
    public E peek() {
        E result = null;
        if (!isEmpty()){
            result =  array[size-1];
            System.out.println("El ultimo elemento agregado a la lista fue: "+ result);
        } else {
            System.out.println("El array esta vacio, no hay elementos a mostrar.");
        }
        return result;
    }

    @Override
    public void clear() {
        if (!isEmpty()){
            for (int i=0; i < size; i++){
                array[i] = null;
            }
            size = 0;
            System.out.println("Lista vaciada exitosamente");
        } else {
            System.out.println("La lista ya se encontraba vacia");
        }
    }

    @Override
    public int size() {
        return this.size;
    }

}
