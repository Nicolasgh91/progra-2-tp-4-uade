Genéricos: el "qué" y el "para qué"

En Python, una lista puede contener lo que quieras sin avisar: 
mi_lista = [1, "hola", True]. Java es estáticamente tipado, entonces necesita saber de antemano qué tipo de cosas va a contener una estructura. 
Ahí entran los genéricos.
Pensalo así: un genérico es un parámetro de tipo. En vez de escribir una clase ListaDeStrings y otra ListaDeEnteros y otra ListaDeItems, escribís una sola clase Lista<E> donde E es un "hueco" que se rellena cuando alguien usa tu clase.
javapublic class SimpleArrayList<E> {
private E[] elements;   // el tipo exacto lo decide quien use la clase
private int size;

    public boolean add(E element) { ... }
    public E get(int index) { ... }
}
Y cuando la usás, "rellenás el hueco":
javaSimpleArrayList<String> nombres = new SimpleArrayList<>();
nombres.add("Ana");      // OK
nombres.add(42);         // ERROR de compilación
Convenciones de nombre
Son solo letras, pero hay convención:

E → Element (para colecciones: listas, pilas, colas)
T → Type (genérico "cualquier tipo")
K, V → Key, Value (para diccionarios)

En los TPs vas a ver <E> casi siempre, porque estamos programando colecciones.
El detalle raro que vas a chocar en el TP 03
Java tiene una limitación histórica: no podés hacer new E[capacity]. El compilador no te deja crear un array de un tipo genérico directamente.
La solución es un truco:
javaelements = (E[]) new Object[capacity];
Creás un array de Object (la superclase de todo) y lo "casteás" (forzás) al tipo E[]. El resumen que subiste lo menciona explícitamente; lo vas a usar en el TP 03.

Pregunta de verificación
Volviendo al código del TP:
javapublic void run()          // ← NO es abstracto, tiene cuerpo
protected abstract void exerciseLogic()   // ← SÍ es abstracto, sin cuerpo
Con la analogía de la plantilla, ¿cuál de estos dos es "el logo ya impreso" y cuál es "el hueco en blanco que cada profesor completa"?

Segundo: qué significa cada pieza del código
Ahora desarmemos las tres cosas que no te cerraron, una por una.
1. protected boolean running = true
   Esto es una variable de instancia (un campo de la clase). Es como un interruptor:

Mientras running valga true → el ejercicio sigue corriendo.
Cuando algo lo cambie a false → el ejercicio termina.

Es la forma clásica de controlar un bucle que no sabés cuántas veces va a ejecutarse (depende de lo que elija el usuario).
En Python harías algo equivalente a:
pythonself.running = True
while self.running:
...  # hacer cosas
 en algún momento: self.running = False
2. protected Scanner scanner
   Scanner es la clase de Java que lee lo que el usuario escribe por consola. Es el equivalente a input() en Python, pero como objeto.
   En Python:
   pythontexto = input("Ingrese algo: ")
   En Java con Scanner:
   javaScanner scanner = new Scanner(System.in);
   String texto = scanner.nextLine();
   Como varios ejercicios van a necesitar leer del usuario, la clase padre Exercise ya tiene uno guardado listo para usar.
3. public void run() con bucle, más protected abstract void exerciseLogic()
   Acá está el truco central, y es un patrón de diseño clásico. Mirá el flujo:
   run()  ← está en Exercise, escrito una sola vez
   │
   ├── while (running) {
   │      exerciseLogic();   ← ¿QUÉ ejecuta acá? Depende de la subclase
   │   }
   run() no sabe qué va a hacer exerciseLogic(). Solo sabe que hay que llamarlo en un bucle. La subclase (TestExercise, ListExercise, etc.) es la que define el contenido específico.
   Esto se llama Template Method Pattern: el padre define el "esqueleto del algoritmo" (el loop) y los hijos rellenan los pasos concretos.

El porqué de todo esto
Volvamos a tu pregunta original: ¿qué se repite y qué cambia entre los distintos ejercicios?
Cosa¿Se repite en todos los ejercicios?¿Dónde vive?Tener un scanner para leer inputSíExercise (padre)Tener un flag runningSíExercise (padre)Tener un bucle que corre hasta que running = falseSíExercise (padre)La lógica específica del ejercicioNo, cambia en cada unoCada subclase
Por eso tiene sentido una clase abstracta: lo común se escribe una sola vez, y cada subclase solo se preocupa por su parte única.

El running no es para elegir entre ejercicios (eso lo maneja MainProgram). Es para controlar cuándo termina UN ejercicio específico.
Pensalo así, te hago un mini recorrido del flujo:
MainProgram                      ListExercise
│                                │
│ 1. Usuario elige              │
│    "Trabajar con Listas"      │
│                                │
│ 2. Ejecuta exercise.run() ────→ while (running) {
│                                │    mostrar menú
│                                │    leer opción
│                                │    si usuario elige "Salir":
│                                │        running = false
│                                │  }
│ 3. El ejercicio terminó    ←───┘
│    vuelve al menú principal
│
No es para mejorar performance, es para dar control al usuario: mientras esté usando listas, sigue en el loop de ListExercise. Cuando quiera volver al menú principal, el ejercicio pone running = false y se termina su bucle.

running = true → sigue en el ejercicio. running = false → sale del ejercicio y vuelve a MainProgram.

// Esto dará ERROR de compilación
Exercise miEjercico = new Exercise(scanner);

// Esto es VÁLIDO y es una buena práctica
Exercise miPrueba = new TestExercise(scanner);

// Referenciamos a la interfaz, instanciamos la implementación estática
SimpleList<String> lista = new SimpleArrayList<>();

// Luego, si quiero cambiar a la dinámica, solo cambio una línea:
// SimpleList<String> lista = new SimpleLinkedList<>();

Observación clave antes de empezar
Fijate algo interesante: MainProgram también tiene un campo running. Y Exercise también tiene un campo running.
¿Son el mismo running o son dos variables distintas? ¿Qué controla cada uno?
Pensalo un segundo y contame qué se te ocurre. No hay respuesta incorrecta, quiero ver tu razonamiento.You said: tecnicamente, son dos variables distintas.tecnicamente, son dos variables distintas. Ambas son banderas y sirven para avisarle al metodo run cuando entrar a mainprogram o cuando entrar a un ejercicio.4:54 p.m.Claude responded: ¡Exacto!¡Exacto! Son dos variables completamente independientes que controlan bucles distintos:
MainProgram.running = true
│
└─→ while (MainProgram.running) {
│
│  Usuario elige un ejercicio
│  
│  Exercise.running = true
│    │
│    └─→ while (Exercise.running) {
│           Lógica del ejercicio específico
│        }
│
│  Usuario vuelve al menú principal
}
MainProgram.running → "¿El programa completo sigue corriendo?"
Exercise.running → "¿Este ejercicio específico sigue corriendo?"
Cuando el usuario termina un ejercicio (Exercise.running = false), vuelve al menú principal. Cuando quiere cerrar todo el programa (MainProgram.running = false), la aplicación termina.

protected es para cuando hay herencia y las subclases necesitan acceso. MainProgram no tiene (ni necesita) subclases, entonces private es suficiente y mejor (principio de menor privilegio: dar solo el acceso mínimo necesario).
Pequeño matiz: protected no es exclusivo de clases abstractas/interfaces, también se usa en clases concretas que saben que van a ser heredadas.

static significa que el método pertenece a la clase (no a una instancia). Cuando Java arranca tu programa, todavía no existe ningún objeto MainProgram en memoria, por eso necesita un método que pueda llamar sin tener que crear una instancia primero.


while → evalúa la condición antes de entrar, podría no ejecutarse nunca
do-while → ejecuta al menos una vez, después evalúa la condición

Las interfaces son más restrictivas:
❌ No puede tener campos (variables de instancia)
❌ No puede tener constructores
✓ Solo tiene firmas de métodos (sin cuerpo)
✓ Todos los métodos son public abstract por defecto (no hace falta escribirlo)
Todos los métodos de la interfaz deben ser implementados obligatoriamente por las clases que la implementen. Es un contrato.


size = cantidad de elementos actuales (los que el usuario agregó)
capacity = tamaño total del array (espacios disponibles en memoria)

La clave: recorrer de atrás hacia adelante
Tenés que empezar desde el último elemento con datos (size - 1) y retroceder hasta el índice de inserción:
javafor (int i = size - 1; i >= index; i--) {
array[i + 1] = array[i];
}
Veamos por qué funciona:
Estado inicial: [A, B, C, D, null, null, null, null]
0  1  2  3    4
size = 4, insertamos en index = 2
Bucle for (int i = 3; i >= 2; i--):
Iteración 1: i = 3

array[4] = array[3] → copia D
[A, B, C, D, D, null, null, null]

Iteración 2: i = 2

array[3] = array[2] → copia C
[A, B, C, C, D, null, null, null]

Ahora sí, la posición 2 está "libre" (tiene una copia de C en el 3), podés poner X ahí:

array[2] = X
[A, B, X, C, D, null, null, null]