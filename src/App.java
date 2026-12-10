/**
 * Clase principal de la aplicación.
 * Contiene el bucle principal de ejecución.
 * @version 1.0
 * TODO: 01 - Extrae el código de los case a métodos privados y coménta todos los métodos con javadoc.
 */
public class App {

    // region constantes
    private static final int OPC_EXIT = 0;
    private static final int OPC_DISPLAY = 1;
    private static final int OPC_QUERY = 2;
    private static final int OPC_INSERT_FIRST = 3;
    private static final int OPC_INSERT_POSITION = 4;
    private static final int OPC_REMOVE = 5;
    // endregion

    private Armario armario;

    public App() {
        armario = new Armario();
    }

    public void run() {
        int numOpc;
        boolean bExit = false;

        Loader.cargarDatos(armario);

        while (!bExit) {
            Gui.mostrarMenu();
            numOpc = Gui.leerOpcion();
            bExit= ejecutarOpcion(numOpc);
        }

    }
    private String id;
    private Posicion posicion;
    private Articulo articulo;

    private boolean ejecutarOpcion(int numOpc) {

        switch (numOpc) {

            case OPC_EXIT:
                opc_exit();

            case OPC_DISPLAY:
                opc_display();

            case OPC_QUERY:
                opc_query();

            case OPC_INSERT_FIRST:
                opc_insert_first();

            case OPC_INSERT_POSITION:
                opc_insert_position();

            case OPC_REMOVE:
                opc_remove();

            default:
                return false;
        }
    }

    /**
     * Si escoge el caso de remover mira la pocion no es null
     * o si, si no lo es muestra un meje y pude si seguro lo quieres usar.
     * @return
     */
    private boolean opc_remove() {
        id = Gui.leerIdArticulo();
        posicion = armario.estaArticulo(id);
        if (posicion != null) {
            System.out.println("El artículo " + id + " está en la " + posicion);
            if (Gui.leerConfirmacion("Seguro que desea sacarlo [S/N]", "S")) {
                armario.sacarArticulo(id);
                System.out.println("Artículo sacado");
            }else{
                System.out.println("Artículo NO sacado");
            }
        }else{
            System.out.println("El artículo " + id + " NO está en el armario");
        }
        return false;
    }

    /**
     *Mira si hay pociones o articulos en el armario y devuelve si o no;
     * @return
     */
    private boolean opc_insert_position() {
        articulo = Gui.leerArticulo();
        posicion = Gui.leerPosicion();
        if (armario.insertarArticulo(articulo, posicion)) {
            System.out.println("El artículo " + articulo + " se ha metido en la " + posicion);
        }else{
            System.out.println("El artículo " + articulo + " NO se ha metido en el armario");
        }
        return false;
    }

    /**
     * Mira si hay artuculos y su pisicion si no has
     * debuelve que no hay y si hay debuelbe su pisicion y que es
     * @return
     */
    private boolean opc_insert_first() {
        articulo = Gui.leerArticulo();
        posicion = armario.insertarArticulo(articulo);
        if (posicion != null) {
            System.out.println("El artículo " + articulo + " se ha metido en la " + posicion);
        }else{
            System.out.println("El artículo " + articulo + " NO se ha metido en el armario");
        }
        return false;
    }

    /**
     * Lee la id del artuculo si hay devuelvela si no hay la devuelbes y dices que no hay.
     * @return
     */
    private boolean opc_query() {
        id = Gui.leerIdArticulo();
        posicion = armario.estaArticulo(id);
        if (posicion != null) {
            System.out.println("El artículo " + id + " está en la " + posicion);
        }else{
            System.out.println("El artículo " + id + " NO está en el armario");
        }
        return false;
    }

    /**
     * quieres salir y devuelve true para que salgas
     * @return
     */
    private boolean opc_exit() {
        return true;
    }

    /**
     * Si hay articulos en el armario y quieres pintar devuelve false y no deja.
     * @return
     */
    private boolean opc_display() {
        armario.pintar();
        System.out.println("Hay " + armario.getCantidadArticulos() + " artículos.");
        return false;
    }

}
