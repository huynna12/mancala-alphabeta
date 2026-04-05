import java.util.ArrayList;

public class H1MancalaNode extends MancalaNode {
    public H1MancalaNode() {
        super();
    }

    public H1MancalaNode(int index) {
        super(index);
    }

    public H1MancalaNode(MancalaNode node) {
        super(node);
    }

    @Override
    public double utility() {
        double score = 0; 

        //free move score
        if(isFreeMove(prevMove)){ //1000
            return 600;
        }
        
        //capture score
        int endPit = prevMove + state[prevMove]; // Final position of the last stone
        if (endPit < (player == MAX ? MAX_SCORE_PIT : MIN_SCORE_PIT)) {
        int oppIndex = opp_pit(endPit);
            if (state[endPit] == 0 && state[oppIndex] > 0) {  
                score += 200 * state[oppIndex];  // More bonus for capturing more stones
            }
        }

        //get the number of legal moves
        ArrayList<Integer> legalMoves = getLegalMoves();
        score += legalMoves.size();

        //get the number of pits that will be in/pass the scoring pit after the move
		for(int idx : legalMoves) {
			int numPiece = state[idx];
			int condition = player == MAX ? MAX_SCORE_PIT : MIN_SCORE_PIT;
			if (idx + numPiece >= condition) {	// state[0] ... state[6] (MAX) and state[7] ... state[13] (MIN)
				score++;
			}
		}

        int factor = (piecesRemaining() > 16) ? 10 : 2;
        return score + prevMove*factor + (state[MAX_SCORE_PIT] - state[MIN_SCORE_PIT])* 100;
    }
    
    private int opp_pit(int move){
        return move + (PLAY_PITS - move)*2;
    }
    private boolean isFreeMove(int prevMove) {
        return prevMove + state[prevMove] == MAX_SCORE_PIT || prevMove + state[prevMove] == MIN_SCORE_PIT;
    }

    public int piecesRemaining() {
        int pieces = 0;
  
        int i;
        for(i = 0; i < 6; ++i) {
           pieces += state[i];
        }
  
        for(i = 7; i < 13; ++i) {
           pieces += state[i];
        }
  
        return pieces;
     }
}
