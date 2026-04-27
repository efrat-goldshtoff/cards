package com.game.model;

import java.util.*;

public class Deck {
    private List<Card> cards = new ArrayList<Card>();

    public Deck() {
        String[] suits = {"H", "D", "C", "S"};
        int id = 0;

        for (String suit : suits) {
            for (int i = 1; i <= 13; i++) {
                cards.add(new Card(suit, i, id++));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card draw() {
        return cards.remove(0);
    }
}