/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.colaimplementada;

import ec.edu.espoch.colaimplementada.Clase.Cola;
import java.util.Scanner;


/**
 *
 * @author anthony
 */
public class ColaImplementada {

    public static void main(String[] args) {
        
        Cola cola = new Cola();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ COLA ---");
            System.out.println("1. Encolar");
            System.out.println("2. Desencolar");
            System.out.println("3. Ver frente (peek)");
            System.out.println("4. Mostrar cola");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el número a encolar: ");
                    int dato = sc.nextInt();
                    cola.encolar(dato);
                    System.out.println("Elemento encolado correctamente.");
                    break;

                case 2:
                    cola.desencolar();
                    break;

                case 3:
                    int frente = cola.peek();
                    if (frente != -1) {
                        System.out.println("Elemento al frente: " + frente);
                    }
                    break;

                case 4:
                    cola.mostrar();
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        sc.close();      
    } 
   } 
    
    
    
    































    
    
    
    
    
    
    
    
    
    
    
    
    
       /* Cola cola = new Cola();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ COLA ---");
            System.out.println("1. Encolar");
            System.out.println("2. Desencolar");
            System.out.println("3. Ver frente (peek)");
            System.out.println("4. Mostrar cola");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el número a encolar: ");
                    int dato = sc.nextInt();
                    Nodo nuevo = new Nodo(dato);
                    cola.encolar(nuevo);
                    System.out.println("Elemento encolado correctamente.");
                    break;

                case 2:
                    System.out.println(cola.desencolar());
                    break;

                case 3:
                    int frente = cola.peek();
                    if (frente != -1) {
                        System.out.println("Elemento al frente: " + frente);
                    }
                    break;

                case 4:
                    cola.mostrar();
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        sc.close();
    }*/
    