package com.game.ai;

import java.util.*;

public class LearningAI {

    private Map<Integer, Integer> frequency = new HashMap<>();

    public void logMove(int value) {
        frequency.put(value, frequency.getOrDefault(value, 0) + 1);
    }

    public int predict() {
        return frequency.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(1);
    }
}