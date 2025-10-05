package com.carpio.ejercicio2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ServidorHilo extends Thread {
    private Socket socket;
    private DataOutputStream dataOutputStream;
    private DataInputStream dataInputStream;
    private int id;
    public ServidorHilo(Socket socket, int id) {
        this.socket = socket;
        this.id = id;
        try {
            this.dataInputStream = new DataInputStream(this.socket.getInputStream());
            this.dataOutputStream = new DataOutputStream(this.socket.getOutputStream());
        } catch (Exception e) {
            System.out.println("Error al crear los flujos de datos: " + e.getMessage());
        }
    }
    public void desconectar(){
        try{
            this.dataInputStream.close();
            this.dataOutputStream.close();
            this.socket.close();
        } catch (Exception e) {
            System.out.println("Error al desconectar el cliente: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        String accion = "";
        try{
            accion = dataInputStream.readUTF();
            System.out.println("Cliente " + this.id + " accion: " + accion);
            if (accion.equals("saludar")){
                dataOutputStream.writeUTF("Hola desde el servidor, cliente " + this.id);
            } else if (accion.equals("despedir")){
                dataOutputStream.writeUTF("Adiós desde el servidor, cliente " + this.id);
            } else {
                dataOutputStream.writeUTF("Acción no reconocida, cliente " + this.id);
            }
        } catch (IOException e){
            System.out.println("Error en la comunicación con el cliente " + this.id + ": " + e.getMessage());
        } finally {
            desconectar();
            System.out.println("Cliente " + this.id + " desconectado.");
        }
        desconectar();
        System.out.println("Cliente " + this.id + " desconectado.");
    }
}
