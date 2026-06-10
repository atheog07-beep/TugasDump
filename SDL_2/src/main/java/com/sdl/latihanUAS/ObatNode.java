/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sdl.latihanUAS;

/**
 *
 * @author Ath07
 */
public class ObatNode {
    private Obat data;
    private ObatNode next;

    public ObatNode(Obat data, ObatNode next) {
        this.data = data;
        this.next = next;
    }

    public Obat getData() {
        return data;
    }

    public void setData(Obat data) {
        this.data = data;
    }

    public ObatNode getNext() {
        return next;
    }

    public void setNext(ObatNode next) {
        this.next = next;
    }
    
}
