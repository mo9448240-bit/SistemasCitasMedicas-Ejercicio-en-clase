package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Cita;

public class ArchivoCitas {

    private static final String ARCHIVO = "citas.txt";

    public static void guardar(ObservableList<Cita> lista) throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO));

        for (Cita c : lista) {

            bw.write(
                    c.getCodigo() + ";" +
                    c.getPaciente() + ";" +
                    c.getCedula() + ";" +
                    c.getTelefono() + ";" +
                    c.getMedico() + ";" +
                    c.getEspecialidad() + ";" +
                    c.getFecha() + ";" +
                    c.getHora() + ";" +
                    c.getMotivo() + ";" +
                    c.getEstado());

            bw.newLine();
        }

        bw.close();
    }

    public static ObservableList<Cita> cargar() throws IOException {

        ObservableList<Cita> lista = FXCollections.observableArrayList();

        BufferedReader br = new BufferedReader(new FileReader(ARCHIVO));

        String linea;

        while ((linea = br.readLine()) != null) {

            String[] d = linea.split(";");

            lista.add(new Cita(
                    d[0],
                    d[1],
                    d[2],
                    d[3],
                    d[4],
                    d[5],
                    d[6],
                    d[7],
                    d[8],
                    d[9]));
        }

        br.close();

        return lista;
    }
}