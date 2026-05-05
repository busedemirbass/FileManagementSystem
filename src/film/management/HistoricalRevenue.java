/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
public class HistoricalRevenue {
    
    int size;
    int count;
    RevenueNode top;
    
    public HistoricalRevenue (){
        size = 1000;
        count = 0;
        top = null;  
    }
    
    public void push (double viewership , double ticketPrice){
        
        RevenueNode newnode = new RevenueNode(viewership ,ticketPrice);
        if(isFull()){
            System.out.println("HistoricalRevenue is full.");
        }
        else{
            if(isEmpty()){
                top = newnode;
            }
            else{
                newnode.next = top;
                top = newnode;
            }
            count++;
            
        }
    }
    public void pop (){
        if(isEmpty()){
            System.out.println("HistoricalRevenue is empty.");
        }
        else{
            top = top.next;
        }
        count--;
    }
    boolean isFull(){
        return count == size;
    }
    boolean isEmpty(){
        return count == 0;
    }

 }

