# Proyecto - Unidad II - Práctica: Tienda de Videojuegos


Competencia: Aplica los conceptos de clases y objetos (encapsulamiento, this, constructores y sobrecarga de métodos) para resolver un problema.
🎯 Objetivo
Implementar un mini‑sistema orientado a objetos con tres clases:

    - Videojuego (modelo del producto)
    - Inventario (gestión de existencias)
    - Carrito (operaciones de compra y totales)

🧩 Requisitos funcionales

1. Clase Videojuego


    * Atributos privados: id (String), titulo (String), precio (double ≥ 0).

    * Constructores (sobrecarga):

        * Videojuego() → valores por defecto ("NA", "Sin título", 0.0), usando this(...).

        * Videojuego(String id, String titulo, double precio) con validaciones (no nulos/blank; precio ≥ 0).

        * Videojuego(Videojuego otro) (copia).


    * Encapsulamiento: getters y setters con validación (precio ≥ 0).

    * Métodos:

        + double precioConDescuento(double porcentaje) → porcentaje en [0, 100].

        + Sobrecarga: double precioConDescuento(String cupon)

            "GAMER10" → 10%, "GAMER20" → 20%, otros → 0%.


        + toString() con formato: id + " - " + titulo + " ($" + precio + ")".


2. Clase Inventario


    * Mantiene catálogo y existencias (por id). No usa excepciones.
    * Métodos clave:

        + void registrar(Videojuego juego, int existenciasIniciales) - valida y registra; imprime error si falla

        + Sobrecarga: void registrar(String id, String titulo, double precio, int existenciasIniciales) - valida y registra; imprime error si falla

        + int existencias(String id) - retorna stock, o -1 si id no existe

        + boolean hayStock(String id, int cantidad) - true si hay suficiente, false si error/insuficiencia

        + boolean retirar(String id, int cantidad) - true si retira exitosamente, false si error/insuficiencia

        + boolean reabastecer(String id, int cantidad) - true si reabastece, false si error

        + Videojuego obtener(String id) - retorna el juego, o null si no existe


3. Clase Carrito


    * Agrega y quita productos por id o por Videojuego (sobrecarga). No usa excepciones. Mantiene asociación 1:1 con Inventario.
    * Métodos clave:

        + boolean agregar(String id, int cantidad) - true si agrega exitosamente, false si error/stock insuficiente/carrito lleno

        + Sobrecarga: boolean agregar(Videojuego juego, int cantidad) - true si agrega, false si error

        + boolean eliminar(String id, int cantidad) - true si elimina y devuelve stock, false si error/no existe/cantidad insuficiente

        + int getCantidad(String id) - retorna la cantidad en carrito para ese id, 0 si no existe

        + double total() - suma total de precios sin descuento

        + double totalConDescuento(double porcentaje) - porcentaje inválido ([0,100]) se trata como 0

        + Sobrecarga: double totalConDescuento(String cupon) - GAMER10=10%, GAMER20=20%, otro=0%


Notas didácticas:

    - Usar this en constructores/setters donde aplique.
    - No usar herencia/polimorfismo en esta unidad.
    - Evitar I/O en clases (no System.out.println dentro de la lógica de negocio).

Manejo de errores sin excepciones (Inventario y Carrito):

    - En lugar de lanzar excepciones, los métodos retornan valores especiales:
        * Métodos que retornan `boolean`: true para éxito, false para error o validación fallida
        * Métodos que retornan `int`: -1 indica error/no encontrado/índice fuera de rango
        * Métodos que retornan objetos (Videojuego, String): null indica no encontrado/índice fuera de rango
    - El método `Inventario.registrar()` imprime un mensaje descriptivo si falla la validación
    - Los métodos de validación retornan `false` si hay problemas (id inválido/duplicado, inventario lleno, stock insuficiente, etc.)
    - Carrito valida automáticamente: cantidad positiva, stock disponible, espacio en carrito
    - Porcentajes inválidos en descuentos se tratan como 0 descuento

## Diagrama de clases
[Editor en línea](https://mermaid.live/)
```mermaid

classDiagram
    
direction LR

    %% =======================
    %% Clases del dominio
    %% =======================

    class Videojuego {
        - String id
        - String titulo
        - double precio

        + Videojuego()
        + Videojuego(id: String, titulo: String, precio: double)
        + Videojuego(otro: Videojuego)

        + String getId()
        + String getTitulo()
        + double getPrecio()
        + void setTitulo(titulo: String)
        + void setPrecio(precio: double)

        + double precioConDescuento(porcentaje: double)
        + double precioConDescuento(cupon: String)  %% Sobrecarga
        + String toString()
    }

    class Inventario {
        - Videojuego[] catalogo
        - int[] stock
        - int size
        + Inventario(capacidad: int)

        + void registrar(juego: Videojuego, existenciasIniciales: int)
        + void registrar(id: String, titulo: String, precio: double, existenciasIniciales: int) %% Sobrecarga
        + int existencias(id: String)  %% retorna -1 si no existe
        + boolean hayStock(id: String, cantidad: int)
        + boolean retirar(id: String, cantidad: int)
        + boolean reabastecer(id: String, cantidad: int)
        + Videojuego obtener(id: String)  %% retorna null si no existe

        - int indexOf(id: String)  %% búsqueda lineal
        - boolean validarNuevoId(id: String)
    }

    class Carrito {
        - String[] ids
        - int[] cantidades
        - int size
        - Inventario inventario
        + Carrito(capacidad: int, inventario: Inventario)

        + boolean agregar(id: String, cantidad: int)
        + boolean agregar(juego: Videojuego, cantidad: int)  %% Sobrecarga
        + boolean eliminar(id: String, cantidad: int)
        + int getCantidad(id: String)
        + double total()
        + double totalConDescuento(porcentaje: double)
        + double totalConDescuento(cupon: String)  %% Sobrecarga

        - int indexOf(id: String)      %% búsqueda lineal
        - void removeAt(idx: int)      %% compactación del arreglo
    }

    %% =======================
    %% Relaciones (ajustadas)
    %% =======================

    %% El Inventario gestiona un conjunto (arrays) de Videojuego
    Inventario "1" o-- "0..*" Videojuego : gestiona

    %% El Carrito mantiene una relación estable con Inventario (lo usa)
    Carrito "1" --> "1" Inventario : usa

    %% El Carrito NO guarda Videojuego; solo lo consulta (dependencia)
    Carrito ..> Videojuego : consulta por id


```

[Referencia-Mermaid](https://mermaid.js.org/syntax/classDiagram.html)

## Diagrama de clases UML con draw.io
El repositorio está configurado para crear Diagramas de clases UML con ```draw.io```. Para usarlo simplemente agrega un archivo con extensión ```.drawio.png```, das doble clic sobre el mismo y se activará el editor ```draw.io``` incrustado en ```VSCode``` para edición. Asegúrate de agregar las formas UML en el menú de formas del lado izquierdo (opción ```+Más formas```).

## Uso del proyecto con make

### Default - Compilar+Probar+Ejecutar
```
make
```
### Compilar
```
make compile
```
### Probar todo
```
make test
```
### Ejecutar App
```
make run
```
### Limpiar binarios
```
make clean
```
## Comandos Git-Cambios y envío a Autograding

### Por cada cambio importante que haga, actualice su historia usando los comandos:
```
git add .
git commit -m "Descripción del cambio"
```
### Envíe sus actualizaciones a GitHub para Autograding con el comando:
```
git push origin main
```
## Comandos individuales
### Compilar

```
find ./ -type f -name "*.java" > compfiles.txt
javac -d build -cp lib/junit-platform-console-standalone-1.5.2.jar @compfiles.txt
```
Ejecutar ambos comandos en 1 sólo paso:

```
find ./ -type f -name "*.java" > compfiles.txt ; javac -d build -cp lib/junit-platform-console-standalone-1.5.2.jar @compfiles.txt
```


### Ejecutar Todas la pruebas locales de 1 Test Case

```
java -jar lib/junit-platform-console-standalone-1.5.2.jar -class-path build --select-class miTest.AppTest
```
### Ejecutar 1 prueba local de 1 Test Case

```
java -jar lib/junit-platform-console-standalone-1.5.2.jar -class-path build --select-method miTest.AppTest#appHasAGreeting
```
### Ejecutar App
```
java -cp build miPrincipal.Principal
```
Los comandos anteriores están considerados para un ambiente Linux. [Referencia.](https://www.baeldung.com/junit-run-from-command-line)
