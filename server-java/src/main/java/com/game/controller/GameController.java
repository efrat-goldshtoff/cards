package com.game.controller;

import com.game.service.GameService;
import com.game.model.GameState;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
@CrossOrigin(origins = "http://localhost:5173")
public class GameController {

    private GameService service = new GameService();

    @PostMapping("/play")
    public GameState play(@RequestBody PlayRequest request) {
        return service.play(request.cardId);
    }

    @GetMapping("/state")
    public GameState getState() {
        return service.getState();
    }

    @PostMapping("/reset")
    public GameState reset() {
        return service.reset();
    }
}

class PlayRequest {
    public int cardId;
}