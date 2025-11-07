/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.colaimplementada.Clase;

/**
 *
 * @author anthony
 */
public class Cola {

    private Nodo frente;
    private Nodo ultimo;
    private int tamaño;

    public boolean encolar(int dato) {
        Nodo nuevo = new Nodo(dato);
        boolean resp = false;
        if (isEmpty()) {
            frente = nuevo;
            ultimo = nuevo;
            resp = true;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
            resp = true;
        }

        return resp;
    }
    public boolean isEmpty(){
        boolean resp = false;
        if(frente == null){
            resp=true;
            
        }
        return resp;
    }
    public boolean desencolar (){
        boolean resp=false;
        if(!isEmpty())
            frente=frente.siguiente;
        tamaño--;
        if(frente==null){
        ultimo = null;
            
        }
        return resp;
    }
    // Método peek: muestra el elemento del frente sin eliminarlo
    public int peek() {
        if (isEmpty()) {
            System.out.println("La cola está vacía.");
            return -1;
        } else {
            return frente.dato;
        }
    }

    // Muestra todos los elementos de la cola
    public void mostrar() {
        if (isEmpty()) {
            System.out.println("La cola está vacía.");
        } else {
            Nodo actual = frente;
            System.out.print("Cola: ");
            while (actual != null) {
                System.out.print(actual.dato + " ");
                actual = actual.siguiente;
            }
            System.out.println();
        }
    }
}

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
 