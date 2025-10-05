package com.carpio.ejercicio2;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

public class MainPersona {
    public static void main(String[] args) throws IOException {
        ArrayList<Persona> personas = new ArrayList<Persona>();
        for (int i = 0; i < 10; i++) {
            personas.add(new Persona(new Socket("localhost", 9000), 20 + i));
            personas.get(i).start();
        }
    }
}
