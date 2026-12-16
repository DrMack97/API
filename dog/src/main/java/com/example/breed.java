package com.example;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.fasterxml.jackson.databind.ObjectMapper;

public class breed {

    // Api
    static final String API = "https://dog.ceo/api/breeds/image/random";

    // dogJson
    static String dogJson() {
        HttpURLConnection con = null;
        try {
            // 1 crear url
            URL url = URI.create(API).toURL();
            con = (HttpURLConnection) url.openConnection();

            // 2. configurar peticion
            con.setRequestMethod("GET");

            // 3. input/output
            int status = con.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) { // en caso de no encontrarlo
                return null; // devuelve null
            }

            // 4. leer el cuerpo de la respuesta

            try (InputStream in = con.getInputStream()) {
                return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            return null;
        } finally {
            if (con != null)
                con.disconnect();
        }

    }

    /**
     * Descarga el JSON de un perro aleatorio de la raza indicada.
     * 
     * @param breed La raza (ej: "husky", "beagle")
     * @returns null si ha habido algún problema (conexión, raza
     *          inexistente, etc.), el JSON en formato String si todo ha ido bien.
     */
    static String dogJSONByBreed(String breed) {
        String encode = URLEncoder.encode(breed, StandardCharsets.UTF_8);
        return getJSONbyURL("https://dog.ceo/api/breed/" + encode + "/images/random");
    }

    private static String getJSONbyURL(String path) {
        HttpURLConnection con = null;
        try {
            // 1 crear url
            URL url = URI.create(path).toURL();
            con = (HttpURLConnection) url.openConnection();

            // 2. configurar peticion
            con.setRequestMethod("GET");

            // 3. input/output
            int status = con.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) { // en caso de no encontrarlo
                return null; // devuelve null
            }

            // 4. leer el cuerpo de la respuesta

            try (InputStream in = con.getInputStream()) {
                return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            return null;
        } finally {
            if (con != null)
                con.disconnect();
        }
    }

    /**
     * Descarga un perro aleatorio de la raza indicada.
     * 
     * @param breed La raza
     * @returns null si ha habido algún problema, un objeto Dog si todo ha ido bien.
     */
    static Dog dogByBreed(String breed) {
        String jsonDogBreed = dogJSONByBreed(breed);
        if (jsonDogBreed == null)
            return null;
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonDogBreed, Dog.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Descarga la imagen de un perro aleatorio de la raza indicada
     * y la guarda en la ruta indicada.
     * Si el archivo ya existe, no se crea uno nuevo.
     *
     * @param path  La ruta donde se guarda la imagen (ej: "perro.jpg")
     * @param breed La raza (ej: "husky")
     * @returns
     *          0 si todo ha ido bien
     *          1 si hay un problema relacionado con la creación del fichero
     *          2 si hay un problema relacionado con la conexión / URL
     *          el código de respuesta HTTP en cualquier otro caso
     */
    static int saveDogDebug(String path, String breed) {
        Path filePath = Paths.get(path);
        if (Files.exists(filePath))
            return 1;

        Dog imageDog = dogByBreed(breed);
        if (imageDog == null)
            return 2;

        HttpURLConnection con = null;
        try {
            URL imgDog = URI.create(imageDog.getMessage()).toURL();
            con = (HttpURLConnection) imgDog.openConnection();
            con.setRequestMethod("GET");

            if (con.getResponseCode() != HttpURLConnection.HTTP_OK){
                return con.getResponseCode();
            }
                

            try (InputStream in = con.getInputStream()) {
                Files.copy(in, filePath);
                return 0;
            }catch(FileSystemException e){
                return 1;
            }catch(IOException e){
                Files.deleteIfExists(filePath);
                return 2;
            }
            
        } catch (Exception e) {
            return 2;
        } finally {
            if (con != null) {
                con.disconnect();
            }
        }
    }

    public static void main(String[] args) {
        String breed = "golden retriver";
        System.out.println("JSON beagle: " + dogJSONByBreed(breed));
        System.out.println("ObjectByBreed: " + dogByBreed(breed));
        System.out.println("Imagen del perro:"+ saveDogDebug("golden3.jpg", breed));
    }

}
