const gameBoard = document.getElementById('game-board');
const movesDisplay = document.getElementById('moves');
const resetBtn = document.getElementById('reset-btn');

const cardSymbols = ['🍎', '🍌', '🍇', '🍓', '🍒', '🍍', '🥝', '🍉'];
let cards = [...cardSymbols, ...cardSymbols];
let flippedCards = [];
let matchedCount = 0;
let moves = 0;
let isProcessing = false;

function shuffle(array) {
    for (let i = array.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1));
        [array[i], array[j]] = [array[j], array[i]];
    }
    return array;
}

function createCard(symbol) {
    const card = document.createElement('div');
    card.classList.add('card');
    card.innerHTML = `
        <div class="card-face card-back">?</div>
        <div class="card-face card-front">${symbol}</div>
    `;
    card.addEventListener('click', () => flipCard(card, symbol));
    return card;
}

function flipCard(card, symbol) {
    if (isProcessing || flippedCards.includes(card) || card.classList.contains('matched') || card.classList.contains('flipped')) {
        return;
    }

    card.classList.add('flipped');
    flippedCards.push({ card, symbol });

    if (flippedCards.length === 2) {
        moves++;
        movesDisplay.textContent = moves;
        checkMatch();
    }
}

function checkMatch() {
    isProcessing = true;
    const [card1, card2] = flippedCards;

    if (card1.symbol === card2.symbol) {
        setTimeout(() => {
            card1.card.classList.add('matched');
            card2.card.classList.add('matched');
            matchedCount += 2;
            flippedCards = [];
            isProcessing = false;
            if (matchedCount === cards.length) {
                alert(`Congratulations! You won in ${moves} moves!`);
            }
        }, 600);
    } else {
        setTimeout(() => {
            card1.card.classList.remove('flipped');
            card2.card.classList.remove('flipped');
            flippedCards = [];
            isProcessing = false;
        }, 1000);
    }
}

function initGame() {
    gameBoard.innerHTML = '';
    matchedCount = 0;
    moves = 0;
    movesDisplay.textContent = moves;
    flippedCards = [];
    isProcessing = false;
    
    const shuffledCards = shuffle([...cards]);
    shuffledCards.forEach(symbol => {
        gameBoard.appendChild(createCard(symbol));
    });
}

resetBtn.addEventListener('click', initGame);

// Start the game
initGame();
