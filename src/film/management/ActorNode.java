/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class ActorNode {
    
    private Actor actor;
    private ActorNode next;

    public ActorNode(Actor actor) {
        this.actor = actor;
        this.next = null;
    }

    public Actor getActor() {
        return actor;
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    public ActorNode getNext() {
        return next;
    }

    public void setNext(ActorNode next) {
        this.next = next;
    }
}

