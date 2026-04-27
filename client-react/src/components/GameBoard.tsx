import { useEffect, useState } from "react";
import { getState, play, resetGame } from "../api/gameApi";
import { GameState } from "../types/types";
import Hand from "./Hand";
import './GameBoard.css';

export default function GameBoard() {
    const [state, setState] = useState<GameState>({
        playerHand: [],
        playerScore: 0,
        aiScore: 0
    });

    useEffect(() => {
        getState().then(setState);
    }, []);

    const handlePlay = async (cardId: number) => {
        const newState = await play(cardId);
        setState(newState);
    };

    const handleReset = async () => {
        const newState = await resetGame();
        setState(newState);
    };

    const isGameOver = state.playerHand.length === 0;

    return (
        <div className="game-board">
            <h1>Card Game</h1>

            <div className="score-board">
                <div className="score-section">
                    <h2>Your Score</h2>
                    <div className="score-value">{state.playerScore}</div>
                </div>
                <div className="score-section">
                    <h2>AI Score</h2>
                    <div className="score-value">{state.aiScore}</div>
                </div>
            </div>

            <div className="played-cards-section">
                <h3>Last Round</h3>
                <div className="played-cards">
                    <div className="played-card-container">
                        <p className="player-label">Your Card</p>
                        {state.lastPlayerCard ? (
                            <div className="played-card">
                                <div className="card-display">
                                    {state.lastPlayerCard.value}
                                    <div className="suit-display">
                                        {getCardSuit(state.lastPlayerCard.suit)}
                                    </div>
                                </div>
                            </div>
                        ) : (
                            <div className="no-card">-</div>
                        )}
                    </div>
                    <div className="vs">VS</div>
                    <div className="played-card-container">
                        <p className="ai-label">AI Card</p>
                        {state.lastAiCard ? (
                            <div className="played-card">
                                <div className="card-display">
                                    {state.lastAiCard.value}
                                    <div className="suit-display">
                                        {getCardSuit(state.lastAiCard.suit)}
                                    </div>
                                </div>
                            </div>
                        ) : (
                            <div className="no-card">-</div>
                        )}
                    </div>
                </div>
            </div>

            <div className="hand-section">
                <h3>Your Hand</h3>
                <Hand cards={state.playerHand} onPlay={handlePlay} />
            </div>

            <div className="button-container">
                {isGameOver && (
                    <div className="game-over">
                        <p className="game-over-message">
                            Game Over! {state.playerScore > state.aiScore ? 'You Won! 🎉' : state.playerScore === state.aiScore ? "It's a Tie!" : 'AI Won!'}
                        </p>
                    </div>
                )}
                <button
                    onClick={handleReset}
                    className="reset-button"
                >
                    {isGameOver ? 'Play Again' : 'New Game'}
                </button>
            </div>
        </div>
    );
}

function getCardSuit(suit: string): string {
    const suitSymbols: { [key: string]: string } = {
        'hearts': '♥',
        'diamonds': '♦',
        'clubs': '♣',
        'spades': '♠'
    };
    return suitSymbols[suit.toLowerCase()] || suit;
}