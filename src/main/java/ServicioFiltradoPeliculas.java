import java.io.*;
import java.util.ArrayList;
import java.util.List;

static String rutaArchivo = "peliculas.csv";
static String rutaSalida = "Resultado.csv";
static List<Pelicula> peliculas = new ArrayList<>();
public static void filtrarPorGenero(String genero) {
    try {
        BufferedReader lectorCSV = new BufferedReader(new FileReader(rutaArchivo));
        BufferedWriter escritorCSV = new BufferedWriter(new FileWriter(rutaSalida));
        String linea;
        while ((linea = lectorCSV.readLine()) != null) {
            String[] campos = linea.split(",");
            if (campos.length >= 5 && String.valueOf(campos[2]) == genero) {
                int id = Integer.parseInt(campos[0]);
                String titulo = campos[1];
                int anhoPelicula = Integer.parseInt(campos[2]);
                String director = campos[3];
                peliculas.add(new Pelicula(id, titulo, anhoPelicula, director, genero));
                for (int i = 0; i < peliculas.size(); i++) {
                    escritorCSV.write(peliculas.get(i).getId() + "," + peliculas.get(i).getTitulo() + "," + peliculas.get(i).getAnho() + "," + peliculas.get(i).getDirector() + "," + peliculas.get(i).getGenero() + "\n");
                };
            }
        }
    } catch (IOException e){
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }
}

public static void filtrarPorDirector(String director) {
    // Implementación para filtrar por título
    try {
        BufferedReader lectorCSV = new BufferedReader(new FileReader(rutaArchivo));
        BufferedWriter escritorCSV = new BufferedWriter(new FileWriter(rutaSalida));
        String linea;
        while ((linea = lectorCSV.readLine()) != null) {
            String[] campos = linea.split(",");
            if (campos.length >= 5 && String.valueOf(campos[1]) == director) {
                int id = Integer.parseInt(campos[0]);
                String titulo = campos[2];
                int anhoPelicula = Integer.parseInt(campos[3]);
                String genero = campos[4];
                peliculas.add(new Pelicula(id, titulo, anhoPelicula, director, genero));
                for (int i = 0; i < peliculas.size(); i++) {
                    escritorCSV.write(peliculas.get(i).getId() + "," + peliculas.get(i).getTitulo() + "," + peliculas.get(i).getAnho() + "," + peliculas.get(i).getDirector() + "," + peliculas.get(i).getGenero() + "\n");
                };
            }
        }
    } catch (IOException e){
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }


}

public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleccione una opción:");
        System.out.println("1. Filtrar por género");
        System.out.println("2. Filtrar por director");
        System.out.print("Opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        if (opcion == 1) {
            System.out.print("Ingrese el género: ");
            String genero = scanner.nextLine();
            filtrarPorGenero(genero);
            System.out.println("Filtrado por género completado. Verifique el archivo 'Resultado.csv'.");
        } else if (opcion == 2) {
            System.out.print("Ingrese el nombre del director: ");
            String director = scanner.nextLine();
            filtrarPorDirector(director);
            System.out.println("Filtrado por director completado. Verifique el archivo 'Resultado.csv'.");
        } else {
            System.out.println("Opción no válida.");
        }

        scanner.close();
    }


