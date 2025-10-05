package com.carpio.ejercicio2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Persona extends Thread{
    protected Socket socket;
    protected DataOutputStream out;
    protected DataInputStream in;
    protected int id;
    public Persona(Socket socket, int id) {
        this.socket = socket;
        this.id = id;
        try{
            this.out = new DataOutputStream(this.socket.getOutputStream());
            this.in = new DataInputStream(this.socket.getInputStream());
        } catch (IOException e){
            System.out.println("Error al crear los flujos de datos: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        try{
            System.out.println("Hola, soy la persona con id: " + this.id);
            out.writeUTF("hola");
            String respuesta = in.readUTF();
            System.out.println("Respuesta del servidor: " + respuesta);
            in.close();
            out.close();
            socket.close();
        } catch (IOException e){
            System.out.println("Error en la comunicación con el servidor: " + e.getMessage());
        }
    }
}
