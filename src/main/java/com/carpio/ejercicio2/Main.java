package com.carpio.ejercicio2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        System.out.println("Servidor iniciado en el puerto: 9000");
        try{
            serverSocket = new ServerSocket(9000);
            System.out.println("\t[OK]");
            int id = 0;
            while(true){
                Socket socket = serverSocket.accept();
                System.out.println("Cliente conectado: " + socket.getInetAddress().getHostName());
                new ServidorHilo(socket, id).start();
                id++;
            }
        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }
}
