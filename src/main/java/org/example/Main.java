package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B[31m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30m";







        System.out.println(purpura+"*** FABRICA DE LICORES DE ANTIOQUIA\uD83C\uDF7B ***");
        System.out.println("*****************************");

        Scanner leerTeclado = new Scanner(System.in);

        System.out.println("Bienvenido:");
        System.out.println("Ingresa tu usuario☺\uFE0F:");
        String nombreUsuario=leerTeclado.nextLine();

        System.out.println("Ingresa tu contraseña\uD83E\uDD2B:");
        String contraseñaUsuario=leerTeclado.nextLine();

        System.out.println(rojo+"El ususario ingresado fue:"+nombreUsuario);

        System.out.println(rojo+"La contraseña ingresada fue:"+contraseñaUsuario);






    }
}