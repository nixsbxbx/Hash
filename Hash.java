package HASH;

import java.io.*;
import java.util.*;

public class Hash {

    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    //Leer archivo y regresar HashMap
    public Map<Integer, String> fileToHashMap(String fileName) {
        Map<Integer, String> mapa = new HashMap<>();
        File file;
        FileReader reader;
        BufferedReader buffer;
        String linea;

        try {
            file = new File("C:\\archivos\\" + fileName);
            reader = new FileReader(file);
            buffer = new BufferedReader(reader);

            while ((linea = buffer.readLine()) != null) {
                // Formato: clave,valor
                String[] partes = linea.split(",");
                int clave = Integer.parseInt(partes[0].trim());
                String valor = partes[1].trim();

                mapa.put(clave, valor);
            }
            reader.close();

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.toString());
        }

        return mapa;
    }

    // Guardar HashMap ordenado
    public void writeHashToFile(String fileName, Map<Integer, String> mapa, List<Integer> clavesOrdenadas) {
        FileWriter file;
        PrintWriter writer;

        try {
            file = new FileWriter("C:\\archivos\\" + fileName);
            writer = new PrintWriter(file);

            for (int clave : clavesOrdenadas) {
                writer.println(clave + " → " + mapa.get(clave));
            }

            writer.close();
        } catch (Exception e) {
            System.out.println("Error al crear archivo: " + e.toString());
        }
    }

    // Proceso principal 
    public void ordenarArchivo() {
        try {
            System.out.print("Nombre del archivo a ordenar: ");
            String entrada = br.readLine();

            System.out.print("Nombre del archivo de salida: ");
            String salida = br.readLine();

            // Leer archivo y obtener HashMap
            Map<Integer, String> mapa = fileToHashMap(entrada);

            // Obtener claves y ordenarlas
            List<Integer> clavesOrdenadas = new ArrayList<>(mapa.keySet());
            Collections.sort(clavesOrdenadas);

            // Guardar resultado
            writeHashToFile(salida, mapa, clavesOrdenadas);

            System.out.println("Ordenamiento completado. Archivo guardado como: " + salida);

        } catch (IOException e) {
            System.out.println("Error al leer datos del usuario: " + e.toString());
        }
    }

    public static void main(String[] args) {
        Hash app = new Hash();
        app.ordenarArchivo();
    }
}
