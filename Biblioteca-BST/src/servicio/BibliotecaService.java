package servicio;

import estructura.ArbolBST;
import modelo.Libro;

public class BibliotecaService {

    private ArbolBST arbol;

    public BibliotecaService() {
        arbol = new ArbolBST();
        cargarDatos();
    }

    public ArbolBST getArbol() {
        return arbol;
    }

    private void cargarDatos() {

        arbol.insertar(new Libro("978-0-06","Cien Años de Soledad","García M. Gabriel","Sudamericana",1967,"Literatura"));
        arbol.insertar(new Libro("978-0-07","Ficciones","Borges Jorge L.","Sur",1944,"Ficción"));
        arbol.insertar(new Libro("978-0-08","Rayuela","Cortázar Julio","Sudamericana",1963,"Literatura"));
        arbol.insertar(new Libro("978-0-09","La Casa de los Espíritus","Allende Isabel","Plaza & Janés",1982,"Ficción"));
        arbol.insertar(new Libro("978-0-10","Veinte Poemas de Amor","Neruda Pablo","Nascimento",1924,"Poesía"));
        arbol.insertar(new Libro("978-0-11","Desolación","Mistral Gabriela","Instituto Hisp.",1922,"Poesía"));
        arbol.insertar(new Libro("978-0-12","La Ciudad y los Perros","Vargas Ll Mario","Seix Barral",1963,"Literatura"));
        arbol.insertar(new Libro("978-0-13","Pedro Páramo","Rulfo Juan","FCE",1955,"Literatura"));
    }
}
