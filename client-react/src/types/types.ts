

export interface Card {
    id: number;
    suit: string;
    value: number;
}

export interface GameState {
    playerHand: Card[];
    playerScore: number;
    aiScore: number;
    lastPlayerCard?: Card;
    lastAiCard?: Card;
}