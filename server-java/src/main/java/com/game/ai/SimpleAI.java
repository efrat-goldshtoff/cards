package com.game.ai;

import com.game.model.Card;

import java.util.*;

public class SimpleAI {

    public Card chooseMove(List<Card> hand) {
        // Never actually called - using SmartAI instead
        return hand.stream()
                .max(Comparator.comparingInt(Card::getValue))
                .orElse(null);
    }
}
