package com.carpio.ejercicio1;

public class Main {
    public static void main(String[] args) {
        try{
            ServidorMensaje miServidor = new ServidorMensaje(9000);
            miServidor.iniciarServidor();
        } catch (Exception e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }

}
