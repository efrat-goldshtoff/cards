import { GameState } from "../types/types";

export async function getState(): Promise<GameState> {
    const res = await fetch('http://localhost:8080/game/state');
    return res.json();
}

export async function play(cardId: number): Promise<GameState> {
    const res = await fetch('http://localhost:8080/game/play', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ cardId })
    });
    return res.json();
}

export async function resetGame(): Promise<GameState> {
    const res = await fetch('http://localhost:8080/game/reset', {
        method: 'POST'
    });
    return res.json();
}
