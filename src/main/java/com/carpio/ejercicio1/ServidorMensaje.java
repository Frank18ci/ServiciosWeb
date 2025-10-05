package com.carpio.ejercicio1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorMensaje {
    private int puerto;
    private boolean prendido;
    private ServerSocket serverSocket;
    public ServidorMensaje(int puerto) throws IOException {
        this.puerto = puerto;
        this.serverSocket = new ServerSocket(this.puerto);
        System.out.println("Servidor iniciado en el puerto: " + this.puerto);
    }
    public void iniciarServidor(){
        this.prendido = true;
        while (prendido){
            try {
                System.out.println("Esperando cliente...");
                Socket conexionEntrante = this.serverSocket.accept();
                String hostCliente = conexionEntrante.getInetAddress().getHostName();
                System.out.println("Cliente conectado desde: " + hostCliente);
                InputStream inputStream = conexionEntrante.getInputStream();
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                String mensaje = bufferedReader.readLine();
                System.out.println("Mensaje recibido: " + mensaje);
                bufferedReader.close();
                inputStreamReader.close();
                inputStream.close();
                conexionEntrante.close();
            } catch (IOException e) {
                System.out.println("Error al aceptar cliente: " + e.getMessage());
                this.prendido = false;
            }
        }
    }
}
