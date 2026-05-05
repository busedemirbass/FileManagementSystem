/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class RevenueNode {
    
    RevenueNode next;
    double ticketPrice;
    double viewership;
    double totalRevenue;
    
    
    public RevenueNode (double viewership , double ticketPrice){
        
        this.ticketPrice = ticketPrice;
        this.viewership = viewership;
        this.totalRevenue = ticketPrice * viewership;
        next = null;
        
    }
    
}
