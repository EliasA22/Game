/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;
import java.util.ArrayList;
import java.util.Collections;
/**
 *
 * @author eliaslaptop
 */
public class Deck {
    private ArrayList<Card> deck = new ArrayList<Card>();
    
    public Deck(){
        for (int suit = 0; suit < 4; suit++){
            for (int value = 0; value < 13; value++){
                deck.add(new Card(suit, value));
            }
        }
    }
    
    public void printAllCards(){
        for(Card c : deck){
            System.out.println(c);
        }
    }
    
    public int countCards(){
        return deck.size();
    }
    
    public void shuffle(){
        Collections.shuffle(deck);
    }
    
    public Card getTopCard(){
        return deck.remove(0);
    }

}
