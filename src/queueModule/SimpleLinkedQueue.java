package queueModule;

import listModule.LinkedNode;

import java.util.NoSuchElementException;

/*
FIFO el primero que ingreso es el primero en salir.
 */
public class SimpleLinkedQueue <E> implements SimpleQueue<E>{
    LinkedNode<E> firstNode;
    LinkedNode<E> lastNode;
    private int size;

    public SimpleLinkedQueue(){
        this.firstNode = null;
        this.lastNode = null;
        this.size = 0;
    }

    //Agrego al final
    @Override
    public void enqueue(E element) {
        LinkedNode<E> newNode = new LinkedNode<>(element);
        if (isEmpty()){
            firstNode = newNode;
            lastNode = newNode;
            size++;
        } else {
            newNode.prev = lastNode;//Al nuevo nodo que agrego, le asigno como previo el penultimo nodo
            lastNode.next = newNode;//El campo next de lastNode ahora es el objeto newNode completo. Es una referencia al nodo entero,
            lastNode = newNode;//
            size++;
        }
    }

    //remuevo del principio. Primero en entrar, primero en salir.
    @Override
    public E dequeue() {
        LinkedNode<E> nodeOut;

        if (isEmpty()){
            System.out.println("No hay elementos en la lista.");
            throw new NoSuchElementException();
        } else {
            nodeOut = firstNode;
            if (size == 1){
                firstNode = null;
                lastNode = null;
            } else {
                firstNode = firstNode.next;
                firstNode.prev = null;
            }
            size--;
        }
        return nodeOut.value;
    }

    @Override
    public E peek() {
        if (isEmpty()){
            System.out.println("La lista esta vacia");
            throw new NoSuchElementException();
        } else {
            return firstNode.value;
        }
    }

    @Override
    public void clear() {
        lastNode = null;
        firstNode = null;
        size = 0;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
