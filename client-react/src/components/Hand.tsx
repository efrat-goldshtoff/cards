import { Card as CardType } from "../types/types";
import Card from "./Card";
import './Hand.css';

interface Props {
    cards: CardType[];
    onPlay: (cardId: number) => void;
}

export default function Hand({ cards, onPlay }: Props) {
    return (
        <div className="hand">
            {cards.length === 0 ? (
                <p className="empty-message">No cards left! Game Over!</p>
            ) : (
                cards.map(c => (
                    <Card key={c.id} card={c} onClick={onPlay} />
                ))
            )}
        </div>
    )
}