package com.example;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

    static final String API = "https://dog.ceo/api/breeds/image/random";

    /** Devuelve el JSON como texto, o null si algo falla. */
    static String dogJSON() {
        HttpURLConnection con = null;
        try {
            // 1. Crear la URL y abrir la conexión
            URL url = URI.create(API).toURL();
            con = (HttpURLConnection) url.openConnection();

            // 2. Configurar la petición
            con.setRequestMethod("GET");

            // 3. Enviar y leer el código de respuesta
            int status = con.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) {
                return null; // 404, 500... -> no hay JSON que leer
            }

            // 4. Leer el cuerpo de la respuesta
            try (InputStream in = con.getInputStream()) {
                return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            return null; // sin internet, URL mal formada, etc.
        } finally {
            if (con != null) con.disconnect(); // 5. Cerrar la conexión
        }
    }

    /** Devuelve un objeto Dog a partir del JSON, o null si algo falla. */
    static Dog dog() {
        String json = dogJSON();          // reutilizamos la función anterior
        if (json == null) return null;
        try {
            ObjectMapper mapper = new ObjectMapper();//
            return mapper.readValue(json, Dog.class); // JSON -> objeto
        } catch (Exception e) {
            return null; // el JSON no encaja con la clase Dog
        }
    }

    /** Descarga una imagen de perro y la guarda en path. false si falla o ya existe. */
    static boolean saveDog(String path) {
        Path filePath = Paths.get(path);
        if (Files.exists(filePath)) return false;

        Dog d = dog();                    // la URL de la imagen viene dentro del JSON
        if (d == null) return false;

        HttpURLConnection con = null;
        try {
            URL imgUrl = URI.create(d.getMessage()).toURL();
            con = (HttpURLConnection) imgUrl.openConnection();
            con.setRequestMethod("GET");
            if (con.getResponseCode() != HttpURLConnection.HTTP_OK) return false;

            try (InputStream in = con.getInputStream()) {
                Files.copy(in, filePath); // bytes del stream -> archivo
            }
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            if (con != null) con.disconnect();
        }
    }

    // main: el ÚNICO sitio donde se imprime por consola
    public static void main(String[] args) {
        System.out.println("JSON:  " + dogJSON());
        System.out.println("Objeto: " + dog());
        System.out.println("Imagen guardada: " + saveDog("perro.jpg"));
    }
}