package com.game.model;

public class Card {
    private String suit;
    private int value;
    private int id;

    public Card(String suit, int value, int id) {
        this.suit = suit;
        this.value = value;
        this.id = id;
    }

    public String getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public int getId() {
        return id;
    }
}