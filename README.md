# Mancala AI

A Mancala game engine with AI players powered by Minimax and Alpha-Beta pruning, written in Java.

---

## What it does

Implements two AI search algorithms and two custom heuristic evaluation functions to play Mancala. AI players compete against each other in an automated tournament to evaluate which heuristic performs better.

---

## Algorithms

### Minimax
Explores the full game tree up to a depth limit, assuming both players play optimally.

### Alpha-Beta Pruning
An optimized version of Minimax that prunes branches that cannot affect the final decision, significantly reducing the number of nodes evaluated.

---

## Heuristics

### H1 — Tactical Heuristic
Evaluates board states based on:
- **Free move bonus** — heavily rewards moves that land in the scoring pit (granting an extra turn)
- **Capture bonus** — rewards moves that capture opponent stones
- **Mobility** — counts available legal moves
- **Scoring potential** — rewards pits whose stones can reach the scoring pit
- **Dynamic weighting** — adjusts score difference weight based on how many pieces remain

### H2 — Strategic Heuristic
Evaluates board states based on:
- **Score difference** — directly rewards leading in score
- **Capture incentive** — bonuses for capturing opponent stones
- **Mobility bonus** — rewards having more playable pits
- **Opponent starvation** — rewards positions where the opponent has fewer than 3 playable pits
- **Win/loss/draw** — returns extreme values when the game is over

---

## Tournament Results

H1 vs Simple player across 30 games:

| Player | Match Wins | Total Game Wins | Total Points |
|--------|-----------|-----------------|--------------|
| H1     | 2         | 49              | 1653         |
| Simple | 0         | 9               | 1227         |

**H1 won 26 out of 30 games as first player.**

---

## Project Structure

```
├── GameNode.java              # Abstract game node interface
├── GameTreeSearcher.java      # Search algorithm interface
├── MancalaNode.java           # Mancala board state and rules
├── MinimaxSearcher.java       # Minimax implementation
├── EHAlphaBetaSearcher.java   # Alpha-Beta pruning implementation
├── H1MancalaNode.java         # Heuristic 1 evaluation function
├── H2MancalaNode.java         # Heuristic 2 evaluation function
├── MancalaTournament.java     # Runs automated tournaments
├── MancalaTournamentResults.csv
└── logs/                      # Tournament game logs
```

---

## How to Run

### Compile
```bash
javac *.java
```

### Play against AI
```bash
java Mancala
```

### Run tournament
```bash
java MancalaTournament
```
