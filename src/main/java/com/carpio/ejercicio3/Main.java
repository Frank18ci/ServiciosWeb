package com.carpio.ejercicio3;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.*;

public class Main {
    public void escribirArchivoDeTexto(String rutaArchivo, String nombreArchivo, String contenido) {
        File archivo = new File(rutaArchivo, nombreArchivo);
        try(FileWriter fw = new FileWriter(archivo);
            BufferedWriter bufferedWriter = new BufferedWriter(fw)
        ){
            bufferedWriter.write(contenido);
        } catch (Exception e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
    public String leerArchivoDeTexto(String rutaCompleta){
        StringBuilder contenido = new StringBuilder();
        File archivo = new File(rutaCompleta);
        if(archivo.exists() && !archivo.isDirectory()){
            try(FileReader fr = new FileReader(archivo);
            BufferedReader bufferedReader = new BufferedReader(fr)){
                String linea;
                while((linea = bufferedReader.readLine()) != null){
                    contenido.append(linea).append(System.lineSeparator());
                }
            } catch (Exception e) {
                System.out.println("Error al leer el archivo: " + e.getMessage());
            }
        } else{
            contenido.append("No se encontro el archivo.");
        }
        return contenido.toString();
    }
    public void SerializarArchivo(String rutaArchivo, String nombreArchivo, Serializable objeto){
        File archivoASerializar = new File(rutaArchivo, nombreArchivo);
        try(FileOutputStream fos = new FileOutputStream(archivoASerializar);
            ObjectOutputStream oos = new ObjectOutputStream(fos)){
            oos.writeObject(objeto);
        } catch (Exception e) {
            System.out.println("Error al serializar el archivo: " + e.getMessage());
        }
    }
    public Object deserealizarArchivo(String rutaCompleta){
        Object objeto = null;
        File archivoADeserealizar = new File(rutaCompleta);
        try(FileInputStream fis = new FileInputStream(archivoADeserealizar);
            ObjectInputStream ois = new ObjectInputStream(fis)){
            objeto = ois.readObject();
        } catch (Exception e) {
            System.out.println("Error al deserealizar el archivo: " + e.getMessage());
        }
        return objeto;
    }
    public void escribirXML(String ruta, Object objeto){
        File archivoXML = new File(ruta);
        try{
            JAXBContext jaxbContext = JAXBContext.newInstance(objeto.getClass());
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            jaxbMarshaller.marshal(objeto, archivoXML);
            jaxbMarshaller.marshal(objeto, System.out);
        } catch (JAXBException e) {
            System.out.println("Error al escribir el archivo XML: " + e.getMessage());
        }
    }
    public Object leerXML(String ruta, Object... parametros){
        Object objeto = null;
        if(parametros == null || parametros.length == 0){
            throw new UnsupportedOperationException("La parametros no puede ser nulo");
        }
        if(parametros[0] instanceof Class<?> clase){
            File refFile = new File(ruta);
            try{
                JAXBContext context = JAXBContext.newInstance(clase);
                Unmarshaller unmarshaller = context.createUnmarshaller();
                objeto = unmarshaller.unmarshal(refFile);
            } catch (JAXBException e) {
                System.out.println("Error al leer el archivo XML: " + e.getMessage());
            }
        } else {
            throw new UnsupportedOperationException("El primer parametro debe ser de tipo Class<?>");
        }
        return objeto;
    }
    public void escribirJson(String ruta, Persona contenido) throws  IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(contenido);
        System.out.println(json);
        try(FileWriter fw = new FileWriter(ruta)){
            gson.toJson(contenido, fw);
        }
    }
    public <T> T leerJson(String ruta, Class<T> clase) throws IOException {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(ruta)) {
            return gson.fromJson(reader, clase);
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        String ruta = "C:\\Users\\fcarp\\Downloads\\java\\archivos\\";
        String nombreArchivo = "archivoTexto.txt";
        String contenido = "Hola, este es un archivo de texto de prueba.\nEsta es la segunda linea.";
        main.escribirArchivoDeTexto(ruta, nombreArchivo, contenido);
        String contenidoLeido = main.leerArchivoDeTexto(ruta + nombreArchivo);
        System.out.println("Contenido del archivo de texto:");
        System.out.println(contenidoLeido);

        Persona persona = new Persona("Juan", 30);
        String archivoSerializado = "persona.ser";
        main.SerializarArchivo(ruta, archivoSerializado, persona);
        Persona personaDeserializada = (Persona) main.deserealizarArchivo(ruta + archivoSerializado);
        System.out.println("Persona deserializada: " + personaDeserializada);
        System.out.println();

        String archivoXML = "persona.xml";
        main.escribirXML(ruta + archivoXML, persona);
        Persona personaDesdeXML = (Persona) main.leerXML(ruta + archivoXML, Persona.class);
        System.out.println("Persona desde XML: " + personaDesdeXML);
        System.out.println();

        String archivoJSON = "persona.json";
        try {

            main.escribirJson(ruta + archivoJSON, persona);

            Persona personaDesdeJson = main.leerJson(ruta + archivoJSON, Persona.class);
            System.out.println("Persona desde JSON: " + personaDesdeJson);
        } catch (IOException e) {
            System.out.println("Error al manejar el archivo JSON: " + e.getMessage());
        }

    }
}
