import { Card as CardType } from '../types/types';
import './Card.css';

interface Props {
    card: CardType;
    onClick: (id: number) => void;
}

export default function Card({ card, onClick }: Props) {
    const suitSymbols: { [key: string]: string } = {
        'hearts': '♥',
        'diamonds': '♦',
        'clubs': '♣',
        'spades': '♠'
    };

    const suitClass = card.suit.toLowerCase();
    const suitSymbol = suitSymbols[suitClass] || card.suit;

    return (
        <div
            className={`card card-${suitClass}`}
            onClick={() => onClick(card.id)}
        >
            <div className="card-value">{card.value}</div>
            <div className="card-suit">{suitSymbol}</div>
        </div>
    );
}