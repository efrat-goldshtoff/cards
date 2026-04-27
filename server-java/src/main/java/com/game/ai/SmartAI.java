package com.game.ai;

import com.game.model.Card;

import java.util.*;

public class SmartAI {
    private int playerScore;
    private int aiScore;

    public SmartAI(int playerScore, int aiScore) {
        this.playerScore = playerScore;
        this.aiScore = aiScore;
    }

    public Card chooseMove(List<Card> hand) {
        if (hand.isEmpty()) {
            return null;
        }

        int cardsRemaining = hand.size();
        int scoreDifference = aiScore - playerScore;

        // Strategy 1: If we're winning and have few cards left, play weak cards
        if (scoreDifference >= 2 && cardsRemaining <= 2) {
            return hand.stream()
                    .min(Comparator.comparingInt(Card::getValue))
                    .orElse(null);
        }

        // Strategy 2: If we're losing significantly, play strong cards
        if (scoreDifference <= -2) {
            return hand.stream()
                    .max(Comparator.comparingInt(Card::getValue))
                    .orElse(null);
        }

        // Strategy 3: If tied or close, use balanced approach
        List<Card> sortedHand = new ArrayList<>(hand);
        sortedHand.sort(Comparator.comparingInt(Card::getValue));

        if (cardsRemaining == 1) {
            // Last card - play it
            return sortedHand.get(0);
        } else if (cardsRemaining == 2) {
            // 2 cards left - play the weaker one to save the strong
            return sortedHand.get(0);
        } else if (cardsRemaining <= 4) {
            // 3-4 cards - balance strategy
            // Play a mid-range card
            return sortedHand.get(cardsRemaining / 2);
        } else {
            // 5 cards - early game, play mid-range to probe
            return sortedHand.get(2);
        }
    }
}
