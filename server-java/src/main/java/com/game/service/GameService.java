package com.game.service;

import com.game.model.*;
import com.game.ai.SmartAI;

import java.util.*;

public class GameService {

    private Player player = new Player();
    private Player ai = new Player();
    private Deck deck = new Deck();
    private Card lastPlayerCard;
    private Card lastAiCard;

    public GameService() {
        initializeGame();
    }

    private void initializeGame() {
        player = new Player();
        ai = new Player();
        deck = new Deck();
        deck.shuffle();
        for (int i = 0; i < 5; i++) {
            player.addCard(deck.draw());
            ai.addCard(deck.draw());
        }
        lastPlayerCard = null;
        lastAiCard = null;
    }

    public GameState play(int cardId) {
        Card playerCard = player.getHand()
                .stream()
                .filter(c -> c.getId() == cardId)
                .findFirst()
                .orElse(null);

        SmartAI aiLogic = new SmartAI(player.getScore(), ai.getScore());
        Card aiCard = aiLogic.chooseMove(ai.getHand());

        resolveTurn(playerCard, aiCard);

        lastPlayerCard = playerCard;
        lastAiCard = aiCard;

        player.getHand().remove(playerCard);
        ai.getHand().remove(aiCard);

        return buildState();
    }

    public GameState getState() {
        return buildState();
    }

    public GameState reset() {
        initializeGame();
        return buildState();
    }

    private void resolveTurn(Card p, Card a) {
        if (p.getValue() > a.getValue()) player.incrementScore();
        else if (a.getValue() > p.getValue()) ai.incrementScore();
    }

    private GameState buildState() {
        GameState state = new GameState();
        state.playerHand = player.getHand();
        state.playerScore = player.getScore();
        state.aiScore = ai.getScore();
        state.lastPlayerCard = lastPlayerCard;
        state.lastAiCard = lastAiCard;
        return state;
    }
}