public class H2MancalaNode extends MancalaNode {
    public H2MancalaNode() {
        super();
     }

    // Removed duplicate constructor
    public H2MancalaNode(MancalaNode node) {
        super(node);
    }


    public H2MancalaNode(int index){
        super(index);
    }

     @Override
     public double utility() {
        // If the game is over, return a large positive or negative value
        if (gameOver()) {
            if (state[MAX_SCORE_PIT] > state[MIN_SCORE_PIT]) {
                // Winning reward
                return 10000; 
            } else if (state[MAX_SCORE_PIT] < state[MIN_SCORE_PIT]) {
                // Losing penalty
                return -10000; 
            } else {
                // Draw
                return 0; 
            }
        }
    
        // Score Difference 
        double scoreDifference = 6 * (state[MAX_SCORE_PIT] - state[MIN_SCORE_PIT]);
    
        // Reward for capturing opponent pieces
        double captureBonus = 0;
        for (int i = 0; i < PLAY_PITS; ++i) {
            int playerPit = i;
            int opponentPit = TOTAL_PITS - 2 - i;  // Mirrored opponent pit
    
            if (state[playerPit] == 0 && state[opponentPit] > 0) { 
                // Incentive for capturing
                captureBonus += state[opponentPit] * 3; 
            }
        }

        int mobility = 0;
        for (int i = 0; i < PLAY_PITS; ++i) {
            if (state[i] > 0) mobility++;  
        }
        double mobilityBonus = mobility * 3; 
    
        // 5. Opponent Starvation - If opponent has < 3 playable pits, reward
        int opponentPits = 0;
        for (int i = PLAY_PITS + 1; i < TOTAL_PITS - 1; i++) {
            if (state[i] > 0) opponentPits++;
        }
        double opponentStarvationBonus = (opponentPits < 3) ? 50 : 0;
    
      
        return scoreDifference + captureBonus + mobilityBonus + opponentStarvationBonus;
    }
}

