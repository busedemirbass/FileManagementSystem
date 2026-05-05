/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class Node<T>{
    T data; // Düğümde saklanan veri
    Node <T> next; // Bir sonraki düğüm

    // Yapıcı (Constructor)
    public Node(T data) {
        this.data = data;
        this.next = null;
    }

}
