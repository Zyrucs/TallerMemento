/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallermemento;

public class TextEditor {
    private String content;

    public TextEditor() {
        this.content = "";
    }

    public void write(String newText) {
        // Concatena el nuevo texto al texto existente
        this.content += newText;
    }

    public void showContent() {
        System.out.println("-------------------------------------------------");
        System.out.println("Texto actual:\n" + (content.isEmpty() ? "[Vacío]" : content));
        System.out.println("-------------------------------------------------");
    }

    public TextMemento save() {
        return new TextMemento(content);
    }

    public void restore(TextMemento memento) {
        this.content = memento.getContent();
    }
}
