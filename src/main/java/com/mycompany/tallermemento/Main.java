/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallermemento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TextEditor editor = new TextEditor();
        History history = new History();
        boolean exit = false;

        while (!exit) {
            System.out.println("\nEDITOR DE TEXTO MEMENTO ");
            System.out.println("1. Escribir texto");
            System.out.println("2. Guardar estado actual");
            System.out.println("3. Deshacer último cambio");
            System.out.println("4. Ver texto actual");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("Escribe el texto a añadir: ");
                    String text = scanner.nextLine();
                    // Espacio en blanco para que las palabras no se peguen
                    editor.write(text + " "); 
                    System.out.println("Texto añadido.");
                    break;
                case "2":
                    history.save(editor.save());
                    System.out.println("Estado guardado (Checkpoint creado).");
                    break;
                case "3":
                    TextMemento previousState = history.undo();
                    if (previousState != null) {
                        editor.restore(previousState);
                        System.out.println("Operación deshacer ejecutada.");
                    } else {
                        System.out.println(" No hay estados guardados para deshacer.");
                    }
                    break;
                case "4":
                    editor.showContent();
                    break;
                case "5":
                    exit = true;
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
        scanner.close();
    }
}
