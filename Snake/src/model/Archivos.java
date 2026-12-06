package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Archivos {

    private static final String NOMBRE_ARCHIVO = "puntajes.txt";
    private static File puntajes = new File(NOMBRE_ARCHIVO);
    private static List<String> listaTemporal = new ArrayList<>();

    public static void guardar() {
        ordenar(Datos.puntajes());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))) {

            bw.write("Fecha\t\tHora\tNombre\tPuntos\tDificultad");
            bw.newLine();
            
            for (String s : listaTemporal) {
                bw.write(s);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo");
        }
    }

    public static void leerArchivo() {

        if (puntajes.length() == 0) {
            System.out.println("Archivo vacio");
            return;
        } else {
            Datos.puntajes().clear();

            try (BufferedReader br = new BufferedReader(new FileReader(puntajes))) {
                br.readLine();
                String linea;

                while ((linea = br.readLine()) != null) {
                    Datos.puntajes().add(linea);
                }
            } catch (IOException e) {
                System.out.println("Error al leer archivo: " + e.getMessage());
            }
        }
    }

    public static void ordenar(List<String> puntajes) {
        listaTemporal.clear();

        List<String> copia = new ArrayList<>(puntajes);

        copia.sort((p1, p2) -> {

            int puntos1 = Integer.parseInt(p1.split("\t")[3].trim());
            int puntos2 = Integer.parseInt(p2.split("\t")[3].trim());

            return Integer.compare(puntos2, puntos1);
        });

        for (int i = 0; i < Math.min(5, copia.size()); i++) {
            listaTemporal.add(copia.get(i));
        }
    }

}
