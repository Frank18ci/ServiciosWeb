package com.carpio.ejercicio1;

public class MainCliente {
    public static void main(String[] args) {
        ClienteMensaje cliente = new ClienteMensaje("localhost", 9000);
        try {
            cliente.enviarMensaje("Hola desde el cliente!");
        } catch (Exception e) {
            System.out.println("Error al enviar el mensaje: " + e.getMessage());
        }
    }
}
