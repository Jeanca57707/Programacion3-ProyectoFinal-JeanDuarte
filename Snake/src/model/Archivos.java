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

            bw.write(String.format("%-12s%-9s%-13s%-9s%-12s", "Fecha", "Hora", "Nombre", "Puntos", "Dificultad"));
            bw.newLine();
            bw.write("-----------------------------------------------------------");
            bw.newLine();

            for (String s : listaTemporal) {
                String[] partes = s.split("\t");
                bw.write(String.format("%-12s%-9s%-13s%-9s%-12s", partes[0], partes[1], partes[2], partes[3],
                        partes[4]));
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

            int puntos1 = Integer.parseInt(p1.split("\t")[3]);
            int puntos2 = Integer.parseInt(p2.split("\t")[3]);

            return Integer.compare(puntos2, puntos1);
        });

        for (int i = 0; i < Math.min(5, copia.size()); i++) {
            listaTemporal.add(copia.get(i));
        }
    }

}
