package stackModule;
import listModule.LinkedNode;
import java.util.NoSuchElementException;

/**
 * Un Stack dinámico podría construirse usando una lista simplemente enlazada,
 * guardando únicamente la referencia al nodo anterior, ya que la lógica LIFO solo requiere desapilar hacia atrás.
 */

public class SimpleLinkedStack <E> implements SimpleStack<E>{
    public int count;
    public LinkedNode<E> lastNode; //Solo necesito la referencia del ultimo nodo. Ultimo en entrar, primero en salir.

    public SimpleLinkedStack(){
        this.count = 0;
        this.lastNode = null;
    }


    /**-------  Metodos contratados de la interfaz -------*/
    @Override
    public void push(E element) {
        LinkedNode<E> newNode = new LinkedNode<>(element);
        newNode.prev = lastNode; //El nuevo nodo en su ref de previo, apunta al ultimo nodo anterior, osea anteultimo ahora.
        newNode.next = null;
        lastNode = newNode; //Ahora el nodo que antes era ultimo, apunta al recien agregado nuevo ultimo nodo.
        count++;
    }

    @Override
    public E pop() {
        LinkedNode<E> removed = null;
        if (!isEmpty()){
            removed = lastNode;//Copio el ultimo elemento, para devolverlo.
            lastNode = lastNode.prev; // El nodo que era penultimo, ahora es el ultimo.
            count--;
        } else {
            System.out.println("La lista esta vacia");
            throw new NoSuchElementException();
        }
        return removed.value;
    }

    @Override
    public E peek() {
        if (!isEmpty()){
            return lastNode.value;
        } else {
            System.out.println("No hay elementos!");
            throw new NoSuchElementException();
        }
    }

    @Override
    public void clear() {
        lastNode = null;
        count = 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }
}
