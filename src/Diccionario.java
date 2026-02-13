import java.util.*;

public class Diccionario {
    static void main(String[] args) {
    /*  Indicaciones
    Crear un programa en Java que realice lo siguiente:
    1.- Crear un diccionario Español-Inglés, que contenga al menos 20 palabras (con traducción).
    2.- Utilizar un objeto HashMap para almacenar los pares de palabras.
    3.- Escoger al azar 5 palabras en español del mini diccionario.
    4.- Pedir al usuario que teclee la traducción al inglés de cada una de las palabras y comprobará si son correctas.
    5.- Al final debe mostrar por consola cuántas respuestas correctas e incorrectas tiene el usuario.
    */
        // 1. Inicializar el diccionario
        Map<String, String> diccionario = new HashMap<>();
        llenarDiccionario(diccionario);
            //System.out.println(diccionario);
        int juego = 1;

        do {

            // 3. Obtener las llaves y mezclarlas para la selección aleatoria
            List<String> todasLasLlaves = new ArrayList<>(diccionario.keySet());
            Collections.shuffle(todasLasLlaves); // shuffle reordena aleatoriamente los elementos de una lista

            // 4. Pedir al usuario que teclee la traducción al inglés
            Scanner scanner = new Scanner(System.in);
            int correctas = 0;
            int incorrectas = 0;
            int cantidadPreguntas = 5;

            System.out.println("--- Juego de Traducción: Español a Inglés ---");
            System.out.println("Traduce las siguientes " + cantidadPreguntas + " palabras:");

            // 5.- Mostrar por consola cuántas respuestas correctas e incorrectas tiene
            for (int i = 0; i < cantidadPreguntas; i++) {
                String palabraEsp = todasLasLlaves.get(i);
                String traduccionCorrecta = diccionario.get(palabraEsp);

                System.out.print((i + 1) + ". " + palabraEsp + ": ");
                String respuestaUsuario = scanner.nextLine().trim().toLowerCase();

                if (respuestaUsuario.equals(traduccionCorrecta.toLowerCase())) {
                    System.out.println("  ✅ ");
                    correctas++;
                } else {
                    System.out.println("  ❌. La respuesta era: " + traduccionCorrecta);
                    incorrectas++;
                }
            }
            System.out.println("** Fin del juego **");
            System.out.println("Resultado:");
            System.out.println("Respuestas correctas: ✅" + correctas);
            System.out.println("Respuestas incorrectas: ❌" + incorrectas);

            // Control del ciclo
            System.out.println("Repetir juego? ");
            System.out.println("1 = Si,  Otra cosa = No");
            juego = scanner.nextInt();

        }while(juego == 1);

    }
    // 2.- Usar HashMap para almacenar los pares de palabras del diccionario.
    private static void llenarDiccionario(Map<String, String> map) {
        // llave, valor
        map.put("perro", "dog");            //1
        map.put("gato", "cat");             //2
        map.put("casa", "house");           //3
        map.put("manzana", "apple");        //4
        map.put("libro", "book");           //5
        map.put("coche", "car");            //6
        map.put("ventana", "window");       //7
        map.put("mesa", "table");           //8
        map.put("silla", "chair");          //9
        map.put("sol", "sun");              //10
        map.put("luna", "moon");            //11
        map.put("agua", "water");           //12
        map.put("fuego", "fire");           //13
        map.put("arbol", "tree");           //14
        map.put("escuela", "school");       //15
        map.put("computadora", "computer"); //16
        map.put("teclado", "keyboard");     //17
        map.put("reloj", "watch");          //18
        map.put("lapiz", "pencil");         //19
        map.put("ciudad", "city");          //20
    }

}
