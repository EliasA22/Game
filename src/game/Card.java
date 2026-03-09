/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

/**
 *
 * @author eliaslaptop
 */
public class Card {
    private final int suit;
    private final int value;
    
    private String[] cardSuit = {"Spades", "Diamonds", "Hearts", "Clubs"};
    private String[] cardValue = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
    
    public Card(int cSuit, int cValue){
        suit = cSuit;
        value = cValue;
    }
    
    public int getSuit(){
        return suit;
    }
    public int getValue(){
        return value;
    }
    
    public String getValueName(){
        return cardValue[value];
    }
    
    @Override
    public String toString(){
        String cardInfo = cardValue[value] + " of " + cardSuit[suit];
        return cardInfo;
    }
    
    public String getImg(){
        return cardValue[value] + cardSuit[suit] +".png";
    }
}
