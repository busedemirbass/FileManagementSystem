/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class FilmNode {
    
    private Film film; 
    private FilmNode next;

    public FilmNode(Film film) {
        this.film = film;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public FilmNode getNext() {
        return next;
    }

    public void setNext(FilmNode next) {
        this.next = next;
    }
}  