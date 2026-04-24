package listModule;

public class SimpleArrayList <E> implements SimpleList<E>{
    private static final int DEFAULT_CAPACITY = 4;//Por convención, las constantes se escriben en MAYÚSCULAS_CON_GUION_BAJO.
    private E[] array;
    private int size;

    public SimpleArrayList(){
        array = (E[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    public SimpleArrayList(int capacidadInicial){
        array = (E[]) new Object[capacidadInicial];
        size = 0;
    }

    private void resize(){
        int capacidad = array.length;
        E[] arrayNew = (E[]) new Object[capacidad * 2];

        for(int i = 0; i < capacidad; i++){
            arrayNew[i] = array[i];
        }
        this.array = arrayNew;
    }

    private void validateSize(int newSize){
        if (newSize > array.length){
            resize();
        }
    }

    //Valido para casos de get, set, remove
    private void validateIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("El indice es invalido.");
        }
    }

    //Cubro el CU de agregar un elemento en el indice 0.
    private void validateIndexForAdd(int index){
        if (index < 0 || index > size){
            throw new IndexOutOfBoundsException("El indice es invalido.");
        }
    }



    /**-------  Metodos contratados de la interfaz -------*/

    //CU Agregar un elemento al final de la lista
    @Override
    public boolean add(E element) {
        validateSize(size + 1);//Verifico espacio para el nuevo tamaño
        array[size] = element;//Inserto en la proxima posicion libre
        size++;
        return true;
    }


    //CU - Agregar un elemento en el medio de la lista
    @Override
    public void add(int index, E element) {
        validateIndexForAdd(index);
        validateSize(size+1);

        for (int i = size-1; i>= index; i--){//Arranco en la posicion del size menos uno, osea el ultimo elemento actual.
            array[i+1] = array[i];//El ultimo elemento, lo copio
        }

        array[index] = element;
        size++;
    }

    @Override
    public E remove(int index) {
        validateIndex(index);
        E removed = array[index];

        for (int i=index; i < size; i++){
            array[i] = array[i+1]; //It 1: "C" lo guardo donde estaba "B". It 2: "D" pasa a la ubicacion ex "C" index 2
        }
        array[size-1] = null;
        size--;
        return removed;
    }

    @Override
    public boolean remove(Object object) {
        boolean result = false;

        if (contains(object)){
            result = true;
        }
        return result;
    }


    public int indexOf(Object object) {
        int result = -1;

        for (int i = 0; i < size; i++){
            if (object == null){
                if (array[i] == null){
                    result = i;
                }
            } else {
                if (array[i].equals(object)) {
                    result = i;
                }
            }
        }
        return result;
    }


    @Override
    public void clear() {
        for (int i = 0; i < size; i++){//Recorro hasta donde hayan valores y los nulleo.
            array[i] = null;
        }
        size = 0;
    }

    @Override
    public boolean contains(Object object) {
        boolean result = false;

            for (int i = 0; i < size; i++){
                if (object == null){ //Verifico si el objeto buscado es nulo, ya que tengo que usar el operador ==
                    if (array[i] == null){
                        result = true;
                    }
                } else {// Si no es nulo, comparo con el metodo de comparacion entre objetos, equals()
                    if (object.equals(array[i])){
                        result = true;
                    }
                }
            }

        return result;
    }

    @Override
    public E get(int index) {
        validateIndex(index);
        return array[index];
    }

    @Override
    public E set(int index, E element) {
        validateIndex(index);//Lanza exepcion y frena el flujo si el indice no es valido.
        E oldElement = array[index];//Guardo al viejo elemento para poder devolverlo antes de reemplazarlo.
        array[index] = element;
        return oldElement;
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
