/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package film.management;

import java.util.Scanner;

/**
 *
 * @author bused
 */
public class FilmManagement {

    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        
        Scanner scanner = new Scanner(System.in);
        
        Film filmList = new Film("", "", "", 0);
        
        Film film1 = new Film( "Minions" , "01" , "Animation" , 2015);
        Film film2 = new Film("Love the Coopers" , "02" , "Romantic Comedy" , 2015);
        Film film3 = new Film("The Holiday" , "03" , "Romantic" , 2006);
        Film film4 = new Film( "10 Things I Hate About You" , "11" , "Romantic Comedy" , 1999);
        Film film5 = new Film("The Curious Case of Benjamin Button" , "12" , "Fantastic" , 2008) ;
        Film film6 = new Film("Parasite" , "13" , "Horror" , 2019);
        Film film7 = new Film( "He's Just not That Into You" , "21" , "Romantic" , 2009 );
        Film film8 = new Film("Shrek" , "22" , "Animation" , 2001);
        Film film9 = new Film("Black Swan" , "23" , "Thriller" , 2010 );        
        
        
        filmList.addFilm(film1);
        filmList.addFilm(film2);
        filmList.addFilm(film3);
        filmList.addFilm(film4);
        filmList.addFilm(film5);
        filmList.addFilm(film6);
        filmList.addFilm(film7);
        filmList.addFilm(film8);
        filmList.addFilm(film9);
        
        
        film1.addImdb(6.4 , "Minions");
        film2.addImdb(5.8 ,"Love the Coopers");
        film3.addImdb(7.0 , "The Holiday");
        film4.addImdb(7.3 , "10 Things I Hate About You");
        film5.addImdb(7.8 , "The Curious Case of Benjamin Button");
        film6.addImdb(8.5 , "Parasite");
        film7.addImdb(6.5 , "He's Just not That Into You");
        film8.addImdb(7.9 , "Shrek");
        film9.addImdb(8.0 , "Black Swan");
        
        
        
        Actor actor1 = new Actor ("Steve Martin" , "A1");
        Actor actor2 = new Actor ("Diane Keaton" , "A2");
        Actor actor3 = new Actor ("Kate Winlest" , "A3");
        Actor actor4 = new Actor ("Cameron Diaz" , "A4");
        Actor actor5 = new Actor ("Heath Ledger" , "A5");
        Actor actor6 = new Actor ("Julia Stiles" , "A6");
        Actor actor7 = new Actor ("Brad Pitt" , "A7");
        Actor actor8 = new Actor ("Cate Blanchett" , "A8");
        Actor actor9 = new Actor ("Song Kang-ho" , "A9");
        Actor actor10 = new Actor ("Lee Sun-kyun" , "A10");
        Actor actor11 = new Actor ("Cho Yeo-jeong" , "A11");
        Actor actor12 = new Actor ("Ginnifer Goodwin" , "A12");
        Actor actor13 = new Actor ("Jennifer Aniston" , "A13");
        Actor actor14 = new Actor ("Jennifer Connelly" , "A14");
        Actor actor15 = new Actor ("Natalie Portman" , "A15");
        Actor actor16 = new Actor ("Mila Kunis" , "A16");
        
        
        film2.addActor(actor1);
        film2.addActor(actor2);
        film3.addActor(actor3);
        film3.addActor(actor4);
        film4.addActor(actor5);
        film4.addActor(actor6);
        film5.addActor(actor7);
        film5.addActor(actor8);
        film6.addActor(actor9);
        film6.addActor(actor10);
        film6.addActor(actor11);
        film7.addActor(actor12);
        film7.addActor(actor13);
        film7.addActor(actor14);        
        film9.addActor(actor15);
        film9.addActor(actor16);    

        film1.addRevenue(200000, 10.0); 
        film2.addRevenue(150000, 8.5); 
        film3.addRevenue(300000, 7.5);
        film4.addRevenue(180000, 4.0); 
        film5.addRevenue(400000, 12.0);
        film6.addRevenue(500000, 16.0); 
        film7.addRevenue(220000, 9.0); 
        film8.addRevenue(350000, 10.0); 
        film9.addRevenue(250000, 11.0); 

        filmList.deleteActor("A13");
        
        int choice = -1;
        while(choice != 0){
            System.out.println("1- print all films.");
            System.out.println("2- print all actors.");
            System.out.println("3- print reviwes.");
            System.out.println("4- print all imdbs. ");
            System.out.println("5- print best film. ");
            System.out.println("6- print all revenues.");
            System.out.println("0- exit.");
            System.out.println("Please choose a number between 0 and 6");
        
        choice = scanner.nextInt();
        scanner.nextLine();
        
        switch(choice){
            case 1: filmList.printAllFilms();
            break;
            case 2: filmList.printAllActors();
            break;
            case 3: filmList.printReviews();
            break;
            case 4: filmList.printAllImdb();
            break;
            case 5: filmList.printBestFilm();
            break;
            case 6: filmList.printAllRevenues();
            break;
            case 0: System.out.println("exit");
            break;
            default: System.out.println("Please choose a number between 0 and 6.");
            break;
        }
      }
        
    }
    
}
