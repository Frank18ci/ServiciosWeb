package com.carpio.ejercicio1;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class ClienteMensaje {
    private String host;
    private int puerto;
    public ClienteMensaje(String host, int puerto) {
        this.host = host;
        this.puerto = puerto;
    }
    public void enviarMensaje(String mensaje) throws UnknownHostException, IOException {
        try {
            Socket socket = new Socket(this.host, this.puerto);
            OutputStream outputStream = socket.getOutputStream();
            PrintWriter printWriter = new PrintWriter(outputStream, true);
            printWriter.println(mensaje);
            printWriter.close();
            outputStream.close();
            socket.close();
            System.out.println("Mensaje enviado: " + mensaje);
        } catch (IOException e) {
            System.out.println("Error al enviar mensaje: " + e.getMessage());
        }
    }
}
