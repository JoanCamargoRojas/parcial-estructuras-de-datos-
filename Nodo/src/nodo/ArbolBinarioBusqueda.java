package nodo;
class ArbolBinarioBusqueda {
    Nodo raiz;

    
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izquierda = insertarRecursivo(actual.izquierda, valor);
        } else if (valor > actual.valor) {
            actual.derecha = insertarRecursivo(actual.derecha, valor);
        }
        return actual;
    }

   
    public void preOrden() {
        preOrdenRecursivo(raiz);
        System.out.println();
    }

    private void preOrdenRecursivo(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preOrdenRecursivo(nodo.izquierda);
            preOrdenRecursivo(nodo.derecha);
        }
    }

   
    public int contarHojas() {
        return contarHojasRecursivo(raiz);
    }

    private int contarHojasRecursivo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.izquierda == null && nodo.derecha == null) {
            return 1;
        }
        return contarHojasRecursivo(nodo.izquierda) + contarHojasRecursivo(nodo.derecha);
    }

    
    public void eliminar(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }

    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) return null;

        if (valor < actual.valor) {
            actual.izquierda = eliminarRecursivo(actual.izquierda, valor);
        } else if (valor > actual.valor) {
            actual.derecha = eliminarRecursivo(actual.derecha, valor);
        } else {
            
            if (actual.izquierda == null && actual.derecha == null) {
                return null;
            }
          
            else if (actual.izquierda == null) {
                return actual.derecha;
            } else if (actual.derecha == null) {
                return actual.izquierda;
            }
         
            else {
                int sucesor = valorMinimo(actual.derecha);
                actual.valor = sucesor;
                actual.derecha = eliminarRecursivo(actual.derecha, sucesor);
            }
        }
        return actual;
    }

    private int valorMinimo(Nodo nodo) {
        int min = nodo.valor;
        while (nodo.izquierda != null) {
            nodo = nodo.izquierda;
            min = nodo.valor;
        }
        return min;
    }
}
