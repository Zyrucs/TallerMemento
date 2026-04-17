/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallermemento;

import java.util.Stack;

public class History {
    private final Stack<TextMemento> mementos;

    public History() {
        this.mementos = new Stack<>();
    }

    public void save(TextMemento memento) {
        mementos.push(memento);
    }

    public TextMemento undo() {
        if (!mementos.isEmpty()) {
            return mementos.pop();
        }
        return null; // Retorna null si no hay nada que deshacer
    }
}
