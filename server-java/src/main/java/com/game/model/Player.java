package com.game.model;

import java.util.*;

public class Player {
    private List<Card> hand = new ArrayList<Card>();
    private int score = 0;

    public List<Card> getHand() {
        return hand;
    }

    public int getScore() {
        return score;
    }

    public void addCard(Card c) {
        hand.add(c);
    }

    public void incrementScore() {
        score++;
    }
}