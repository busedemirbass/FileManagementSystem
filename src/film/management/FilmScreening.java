/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class FilmScreening {
    
    
    ImdbNode front;
    ImdbNode rear;

    public FilmScreening() {
        this.front = null;
        this.rear = null;
    }

    public void enqueue(double imdb, String filmName) {
        ImdbNode newNode = new ImdbNode(imdb, filmName);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public ImdbNode dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        ImdbNode temp = front;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return temp;
    }

    public boolean isEmpty() {
        return null == front;
    }
}
    
