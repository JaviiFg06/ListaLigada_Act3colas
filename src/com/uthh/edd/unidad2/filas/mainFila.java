/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.filas;

import java.util.Scanner;

/**
 *
 * @author Javier de Jesus
 */
public class mainFila {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        FilaLigada fila = new FilaLigada();

        int opcion;

        do {
            System.out.println("\n===== MENÚ COLA =====");
            System.out.println("1. Encolar (enqueue)");
            System.out.println("2. Desencolar (dequeue)");
            System.out.println("3. Ver frente (peek)");
            System.out.println("4. Verificar si está vacía");
            System.out.println("5. Ver tamaño");
            System.out.println("0. Salir");

            System.out.print("Opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Valor a encolar: ");
                    fila.enqueue(teclado.nextInt());
                    System.out.println("Valor encolado correctamente");
                    break;

                case 2:
                    try {
                        int eliminado = fila.dequeue();
                        System.out.println("Elemento desencolado: " + eliminado);
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Frente de la cola: " + fila.peek());
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println(fila.isEmpty()
                            ? "La cola está vacía"
                            : "La cola tiene elementos");
                    break;

                case 5:
                    System.out.println("Tamaño: " + fila.size());
                    break;

                case 0:
                    System.out.println("Hasta luego");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        teclado.close();
    }
}
