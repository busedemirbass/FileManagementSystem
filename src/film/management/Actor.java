/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class Actor {
    
    private String actorName;
    private String actorID;
    private LinkedList<String> filmsParticipated;

    // Constructor
    public Actor(String actorName, String actorID) {
        this.actorName = actorName;
        this.actorID = actorID;
        this.filmsParticipated = new LinkedList<>();
    }

    // Getter ve Setter metodları
    public String getActorName() {
        return actorName;
    }

    public void setActorName(String actorName) {
        this.actorName = actorName;
    }

    public String getActorID() {
        return actorID;
    }

    public void setActorID(String actorID) {
        this.actorID = actorID;
    }

    public LinkedList<String> getFilmsParticipated() {
        return filmsParticipated;
    }

    public void setFilmsParticipated(LinkedList<String> filmsParticipated) {
        this.filmsParticipated = filmsParticipated;
    }

   
}

