package listModule;

public class SimpleLinkedList<E>  implements SimpleList<E>{
    private LinkedNode<E> first;
    private LinkedNode<E> last;
    private int size;

    //Constructor, creo lista vacia
    public SimpleLinkedList(){
        this.first = null;
        this.last = null;
        this.size = 0;
    }

    private void removeAndReconnect(LinkedNode<E> nodeToRemove){
        
        if (size == 1){
            first = null;
            last = null;
        } else if (nodeToRemove == first) {
            first = first.next;
            first.prev = null;
        } else if (nodeToRemove == last) {
            last = last.prev;//le asigno su anterior
            last.next = null;
        } else {
            LinkedNode<E> prevNode = nodeToRemove.prev;
            LinkedNode<E> nextNode = nodeToRemove.next;

            prevNode.next = nextNode;
            nextNode.prev = prevNode;
        }

        nodeToRemove.prev = null;
        nodeToRemove.next = null;
        size--;
    }

    public LinkedNode<E> getNodeByIndex(int index){
        LinkedNode<E> current;

        if (index < size / 2){
            current = first;
            for (int i = 0; i < index; i++){
                current = current.next;
            }
        } else {
            current = last;
            for (int i = size-1; i > index; i--){
                current = current.prev;
            }
        }
        return current;
    }

    private void validateIndex(int index){
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Indice fuera de rango.");
        }
    }

    private void validateIndexForAdd(int index){
        if (index < 0 || index > size){
            throw new IndexOutOfBoundsException("Indice fuera de rango.");
        }
    }

    /**-------  Metodos contratados de la interfaz -------*/

    //CU - Agregar al final de la lista
    @Override
    public boolean add(E element) {
        LinkedNode<E> newNode = new LinkedNode<>(element);

        if (isEmpty()){
            //CU Lista vacia
            this.first = newNode;//Si esta vacia, entonces este nuevo nodo es la referencia para el primero y ultimo
            this.last = newNode;
        } else {
            //CU Cargo nodo al final
            newNode.prev = this.last; // El nuevo nodo apunta ahora al actual ultimo
            this.last.next = newNode; // El actual ultimo apunto al nuevo
            this.last = newNode; // Actualizo la referencia del last para que sea el nuevo ultimo
        }

        size++;
        return true;
    }

    //CU - Agregar mediante indice, en el medio de la lista
    @Override
    public void add(int index, E element) {
        validateIndexForAdd(index);
        LinkedNode<E> newNode = new LinkedNode<>(element);

        if (index == 0){
            if (isEmpty()){
                first = newNode;
                last = newNode;
            } else {
                newNode.next = this.first; //Le paso la referencia de su anterior
                this.first.prev = newNode;
                this.first = newNode;
            }
        } else if (index == size) {//Agrego al final
            newNode.prev = last;//El nuevo nodo, en su previo va a tener la referencia del que anter era ultimo
            last.next = newNode;
            last = newNode;

        } else {//Agrego en el medio
            LinkedNode<E> current = getNodeByIndex(index);
            LinkedNode<E> prevNode = current.prev;

            newNode.prev = prevNode;
            newNode.next = current;
            prevNode.next = newNode;
            current.prev = newNode;
        }
        size++;
    }

    @Override
    public E remove(int index) {
        validateIndex(index);
        LinkedNode<E> nodeRemoved = getNodeByIndex(index);
        removeAndReconnect(nodeRemoved);
        return nodeRemoved.value;
    }

    @Override
    public boolean remove(Object object) {
        LinkedNode<E> current = first;
        boolean result = false;

        while (current != null) {
            if (object == null) {
                if (current.value == null) {
                    result = true;
                }
            } else {
                if (object.equals(current.value)) {
                    result = true;
                }
            }

            if (result) {
                removeAndReconnect(current);
            }
            current = current.next;
        }
        return result;
    }

    
    @Override
    public boolean contains(Object object) {
        LinkedNode<E> current = this.first;
        boolean result = false;

        while (current != null){
            if (object == null){
                if (current.value == null){
                    result = true;
                }
            }else {
                if (object.equals(current.value)){
                    result = true;
                }
            }
            current = current.next;
        }
        return result;
    }

    @Override
    public E get(int index) {
        validateIndex(index);
        return getNodeByIndex(index).value;
    }

    @Override
    public E set(int index, E element) {
        validateIndex(index);
        LinkedNode<E> node = getNodeByIndex(index);
        E oldValue = node.value;
        node.value = element;
        return oldValue;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        size = 0; //Vacio
        first = null; //Limpio las referenias
        last = null; //El garbage collector limpia los nodos que quedaron huerfanos.
    }
}
