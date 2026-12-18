/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.filas;

/**
 *
 * @author Javier de Jesus
 */
public class FilaLigada {
    private nodoFila frente;
    private nodoFila final_;
    private int tamano = 0;

    private void estaVacia() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
    }

    public void enqueue(int valor) {
        nodoFila nuevo = new nodoFila(valor);
        if (isEmpty()) {
            frente = nuevo;              
        } else {
            final_.setSiguiente(nuevo);   
        }
        final_ = nuevo;
        tamano++;
    }

    public int dequeue() {
        estaVacia();
        int valor = frente.getDato();
        frente = frente.getSiguiente(); 
        if (frente == null) {
            final_ = null;                
        }
        tamano--;
        return valor;
    }

    public int peek() {
        estaVacia();
        return frente.getDato();
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public int size() {
        return tamano;
    }
}