public class Lista implements Ilista {
    private Nodo cabeza;
   

    public Lista() {
        this.cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int obtenerTamaño() {
        int tamanio = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            tamanio++;
            actual = actual.getSiguiente();
        }
        return tamanio;
    }

   public void AgregarAlFinal(int dato) {
        Nodo nuevoNodo = new Nodo(dato);

        if (estaVacia()) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }

    }

    public void AgregarAlInicio(int dato) {

        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.setDato(dato);

        if(estaVacia()){
           cabeza = nuevoNodo;
        }
       
        nuevoNodo.setSiguiente(cabeza);
        cabeza = nuevoNodo;
        
    }   

   public boolean Buscar(int dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.getDato() == dato) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void Elimnar()
    {
         cabeza = null;
        
    }
       
    public void listar() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.getDato() + " ");
            actual = actual.getSiguiente();
        }
        System.out.println();
    }

    public void removerPosicion(int posicion) {
        if (posicion < 0 || posicion >= obtenerTamaño()) {
            throw new IndexOutOfBoundsException("Posición inválida");
        }

        if (posicion == 0) {
            cabeza = cabeza.getSiguiente();
            return;
        }

        Nodo actual = cabeza;
        for (int i = 0; i < posicion - 1; i++) {
            actual = actual.getSiguiente();
        }
        actual.setSiguiente(actual.getSiguiente().getSiguiente());
    }


    public void imprimir() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.getDato() + " ");
            actual = actual.getSiguiente();
        }
        System.out.println();
    }
}