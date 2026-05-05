/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class ImdbNode {
    
    double imdb;
    String filmName;
    ImdbNode next;

    public ImdbNode(double imdb, String filmName) {
        
        this.imdb = imdb;
        this.filmName = filmName;
        this.next = null;
   }

}
