/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class Film {

    private String filmName;
    private String filmID;
    private String genre;
    private int releaseYear;
    private double totalRevenue;
    private HistoricalRevenue historicalRevenue;
    private FilmNode head;
    private FilmScreening filmScreening;
    private double averageRating;
    double popularityScore;
    private ReviewLinkedList reviews;
    private String  actorName;
    private String actorID;
    private LinkedList <String> filmsParticipated;
    private ActorNode head2;
    
    
    public Film(String filmName, String filmID, String genre, int releaseYear) {
        this.filmName = filmName;
        this.filmID = filmID;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.totalRevenue = totalRevenue;
        this.averageRating = 0.0;
        this.popularityScore = 0.0;
        this.reviews = new ReviewLinkedList();
        this.actorName = actorName;
        this.actorID = actorID;
        this.filmsParticipated = filmsParticipated;
        this.head2 = null;
    }

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }

    public String getFilmID() {
        return filmID;
    }

    public void setFilmID(String filmID) {
        this.filmID = filmID;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public HistoricalRevenue getHistoricalRevenue() {
        return historicalRevenue;
    }

    public void setHistoricalRevenue(HistoricalRevenue historicalRevenue) {
        this.historicalRevenue = historicalRevenue;
    }

    public FilmNode getHead() {
        return head;
    }

    public void setHead(FilmNode head) {
        this.head = head;
    }

    public FilmScreening getFilmScreening() {
        return filmScreening;
    }

    public void setFilmScreening(FilmScreening filmScreening) {
        this.filmScreening = filmScreening;
    }

    public double getPopularityScore() {
        return popularityScore;
    }

    public void setPopularityScore(double popularityScore) {
        this.popularityScore = popularityScore;
    }

    public ReviewLinkedList getReviews() {
        return reviews;
    }

    public void setReviews(ReviewLinkedList reviews) {
        this.reviews = reviews;
    } 

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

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

    public ActorNode getHead2() {
        return head2;
    }

    public void setHead2(ActorNode head2) {
        this.head2 = head2;
    }
    
    

    public void addFilm(Film film) {
        FilmNode newNode = new FilmNode(film);
        if (head == null) {
            head = newNode;
        } else {
            FilmNode current = this.head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
    }

    public void deleteFilm(String filmID) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.getFilm().getFilmID().equals(filmID)) {
            head = head.getNext();
            System.out.println("Film with ID: " + filmID + " removed.");
            return;
        }
        FilmNode current = head;
        while (current.getNext() != null) {
            if (current.getNext().getFilm().getFilmID().equals(filmID)) {
                current.setNext(current.getNext().getNext());
                System.out.println("Film with ID: " + filmID + " removed.");
                return;
            }
            current = current.getNext();
        }
        System.out.println("Film with ID: " + filmID + " not found.");
    }

    public void printAllFilms() {
        if (head == null) {
            System.out.println("No films in the list.");
            return;
        }
        FilmNode temp = head;
        System.out.println("Film List:");
        while (temp != null) {
            Film film = temp.getFilm();
            System.out.println("Film Name: " + film.getFilmName() +
                    " | ID: " + film.getFilmID() +
                    " | Genre: " + film.getGenre() +
                    " | Release Year: " + film.getReleaseYear() +
                    " | Average Rating: " + film.getPopularityScore());
            temp = temp.getNext();
        }
    }
    
    public void addActor(Actor actor){
          
          ActorNode newNode = new ActorNode(actor);
          if(head2 == null){
              head2 = newNode;
          }

          else{
            ActorNode current = head2;  
            while(current.getNext() != null){
            current= current.getNext();
            }
           current.setNext(newNode);
          }

       }

    public void deleteActor(String actorID){
       
        if(head2 == null){
          System.out.println("List is empty !");
      }

      else if(head2.getActor().getActorID().equals(actorID)){
         head2 = head2.getNext();
          System.out.println("Actor with ID : " + actorID + "removed."); 
      }

      else{
          ActorNode current = head2;
          while(head.getNext() != null){
              if(current.getActor().getActorID().equals(actorID)){
              current.setNext(current.getNext().getNext());
              System.out.println("Actor with ID: " + actorID + " removed.");;;
              }

          }
          current=current.getNext();
      }

        System.out.println("Actor with ID: " +actorID + " not found.");

      }
    
   public void printAllActors() {
    if (head == null) {
        System.out.println("No films in the list.");
        return;
    }

    boolean hasActors = false; 
    FilmNode temp = head;
    
    System.out.println("Actors List:");
    while (temp != null) {
        
        Film film = temp.getFilm();
        ActorNode actorTemp = film.getHead2(); 
        while (actorTemp != null) {
            Actor actor = actorTemp.getActor();
            System.out.println("Actor Name: " + actor.getActorName() + " | Actor ID: " + actor.getActorID());
            actorTemp = actorTemp.getNext();
            hasActors = true;
        }
        temp = temp.getNext();
    }

    if (!hasActors) {
        System.out.println("No actors in the list.");
    }
}
      

    public void addReview(int rating, String comment, String reviewerName) {
        Review review = new Review(rating, comment, reviewerName);
        reviews.addReview(review);
    }

    public void deleteReview(String reviewerName) {
        reviews.deleteReview(reviewerName);
    }

    public void printReviews() {
        System.out.println("Reviews for the film " + filmName + ":");
        reviews.printReviews();
    }

    public void addRevenue(double viewership, double ticketPrice) {
        if (historicalRevenue == null) {
            historicalRevenue = new HistoricalRevenue();
        }
        historicalRevenue.push(viewership, ticketPrice);
        updateTotalRevenue();
    }

    public void updateTotalRevenue() {
        double total = 0;
        RevenueNode current = historicalRevenue.top;
        while (current != null) {
            total += current.totalRevenue;
            current = current.next;
        }
        this.totalRevenue = total;
    }

    public void addImdb(double imdb, String filmName) {
        if (filmScreening == null) {
            filmScreening = new FilmScreening();
        }
        filmScreening.enqueue(imdb, filmName);
    }

    public void printAllImdb() {
        if (head == null) {
            System.out.println("No films available in the list.");
            return;
        }
        FilmNode temp = head;
        System.out.println("IMDb ratings for all films:");
        while (temp != null) {
            Film film = temp.getFilm();
            if (film.getFilmScreening() != null && !film.getFilmScreening().isEmpty()) {
                System.out.println(film.getFilmName() + " IMDb ratings:");
                FilmScreening filmScreening = film.getFilmScreening();
                FilmScreening tempScreening = new FilmScreening();
                while (!filmScreening.isEmpty()) {
                    ImdbNode node = filmScreening.dequeue();
                    System.out.println("IMDb: " + node.imdb);
                    tempScreening.enqueue(node.imdb, node.filmName);
                }
                while (!tempScreening.isEmpty()) {
                    ImdbNode node = tempScreening.dequeue();
                    filmScreening.enqueue(node.imdb, node.filmName);
                }
            }
            temp = temp.getNext();
        }
    }

    public void printBestFilm() {
        if (filmScreening == null || filmScreening.isEmpty()) {
            System.out.println("No IMDb data");
            return;
        }
        double maxImdb = Double.MIN_VALUE;
        String bestFilmName = "";
        FilmScreening temp = new FilmScreening();
        while (!filmScreening.isEmpty()) {
            ImdbNode node = filmScreening.dequeue();
            if (node.imdb > maxImdb) {
                maxImdb = node.imdb;
                bestFilmName = node.filmName;
            }
            temp.enqueue(node.imdb, node.filmName);
        }
        while (!temp.isEmpty()) {
            ImdbNode node = temp.dequeue();
            filmScreening.enqueue(node.imdb, node.filmName);
        }
        System.out.println("The best film is: " + bestFilmName + " with IMDb: " + maxImdb);
    }

    public void printAllRevenues() {
        if (head == null) {
            System.out.println("No films in the list.");
            return;
        }
        FilmNode temp = head;
        System.out.println("Film Revenues:");
        while (temp != null) {
            Film film = temp.getFilm();
            System.out.println("Film: " + film.getFilmName() + " (ID: " + film.getFilmID() + ")   Revenue: " + film.getTotalRevenue());
            temp = temp.getNext();
        }
    }
}

    
    

