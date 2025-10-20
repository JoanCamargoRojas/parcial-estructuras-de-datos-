
package nodo;

public class Main {
    public static void main(String[] args) {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        
        int[] valores = {42, 22, 62, 12, 32, 52, 72};
        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("=== Ejercicio 1 ===");
        System.out.print("Recorrido pre-orden inicial: ");
        arbol.preOrden(); 

        System.out.println("Número de hojas del árbol: " + arbol.contarHojas());

        System.out.println("\nInsertando el valor 28...");
        arbol.insertar(28);
        System.out.print("Recorrido pre-orden actualizado: ");
        arbol.preOrden();

       
        System.out.println("\n=== Ejercicio 2 ===");
        System.out.println("Eliminando el nodo con valor 22...");
        arbol.eliminar(22);
        System.out.print("Recorrido pre-orden después de eliminar 22: ");
        arbol.preOrden();
    }
}
