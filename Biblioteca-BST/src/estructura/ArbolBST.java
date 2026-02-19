package estructura;

import modelo.*;

public class ArbolBST {

    private NodoBST raiz;

    // INSERTAR
    public void insertar(Libro libro) {
        raiz = insertarRec(raiz, libro);
    }

    private NodoBST insertarRec(NodoBST nodo, Libro libro) {

        if (nodo == null)
            return new NodoBST(libro);

        int cmp = libro.getAutor().compareToIgnoreCase(nodo.libro.getAutor());

        if (cmp < 0)
            nodo.izquierdo = insertarRec(nodo.izquierdo, libro);
        else if (cmp > 0)
            nodo.derecho = insertarRec(nodo.derecho, libro);
        else
            throw new IllegalArgumentException("Autor duplicado.");

        return nodo;
    }

    // BUSCAR POR AUTOR
    public Libro buscar(String autor) {
        return buscarRec(raiz, autor);
    }

    private Libro buscarRec(NodoBST nodo, String autor) {
        if (nodo == null)
            throw new IllegalArgumentException("Autor no encontrado.");

        int cmp = autor.compareToIgnoreCase(nodo.libro.getAutor());

        if (cmp == 0)
            return nodo.libro;
        else if (cmp < 0)
            return buscarRec(nodo.izquierdo, autor);
        else
            return buscarRec(nodo.derecho, autor);
    }

    // RECORRIDOS
    public void inOrden() { inOrdenRec(raiz); }
    private void inOrdenRec(NodoBST n) {
        if (n != null) {
            inOrdenRec(n.izquierdo);
            System.out.println(n.libro);
            inOrdenRec(n.derecho);
        }
    }

    public void preOrden() { preOrdenRec(raiz); }
    private void preOrdenRec(NodoBST n) {
        if (n != null) {
            System.out.println(n.libro);
            preOrdenRec(n.izquierdo);
            preOrdenRec(n.derecho);
        }
    }

    public void postOrden() { postOrdenRec(raiz); }
    private void postOrdenRec(NodoBST n) {
        if (n != null) {
            postOrdenRec(n.izquierdo);
            postOrdenRec(n.derecho);
            System.out.println(n.libro);
        }
    }

    // CONTAR NODOS
    public int contarNodos() { return contar(raiz); }
    private int contar(NodoBST n) {
        if (n == null) return 0;
        return 1 + contar(n.izquierdo) + contar(n.derecho);
    }

    // ALTURA
    public int altura() { return alturaRec(raiz); }
    private int alturaRec(NodoBST n) {
        if (n == null) return -1;
        return 1 + Math.max(alturaRec(n.izquierdo), alturaRec(n.derecho));
    }

    // MINIMO
    public Libro encontrarMinimo() {
        NodoBST actual = raiz;
        while (actual.izquierdo != null)
            actual = actual.izquierdo;
        return actual.libro;
    }

    // MAXIMO
    public Libro encontrarMaximo() {
        NodoBST actual = raiz;
        while (actual.derecho != null)
            actual = actual.derecho;
        return actual.libro;
    }
}