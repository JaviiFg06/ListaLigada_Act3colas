/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.filas;

/**
 *
 * @author Javier de Jesus
 */
public class nodoFila {
    private int dato;          
    private nodoFila siguiente;    

    // Constructores
    public nodoFila(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
    public nodoFila(int x, nodoFila sig){
        this.dato = x;
        this.siguiente = sig;
    }
    
    // Getters y Setters
    public void setDato(int x){
        this.dato = x;
    }
    
    public int getDato(){
        return dato;
    }
    
    public void setSiguiente(nodoFila sig){
        this.siguiente = sig;
    }
    
    public nodoFila getSiguiente(){
        return siguiente;
    }
}
