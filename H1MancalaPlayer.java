
//This class is the player for the Intelligent Design Mancala game
// Each player will be allotted 2.5 minutes each for decision making
public class H1MancalaPlayer implements MancalaPlayer{

    @Override
    public int chooseMove(MancalaNode node, long timeRemaining) {
         //The depth limit is value - the depth of the Alpha Beta search tree
         double DEPTH_FACTOR = (piecesRemaining(node) > 16) ? 1.8 : 1.3;
         // double DEPTH_FACTOR = 1.8; 
         // final double DEPTH_FACTOR = 1.3;
		   int depthLimit = (int) (DEPTH_FACTOR * Math.log((double) timeRemaining 
							/ piecesRemaining(node)));
		   if (depthLimit < 1) depthLimit = 1;

        //  AlphaBetaPruning searcher = new AlphaBetaPruning(depthLimit);
         HAlphaBetaSearcher searcher = new HAlphaBetaSearcher(depthLimit);
         H1MancalaNode searchNode = new H1MancalaNode(node);

		   searcher.eval(searchNode);

         return searcher.getBestMove();
     }

  
     public int piecesRemaining(MancalaNode node) {
        int pieces = 0;
  
        int i;
        for(i = 0; i < 6; ++i) {
           pieces += node.state[i];
        }
  
        for(i = 7; i < 13; ++i) {
           pieces += node.state[i];
        }
  
        return pieces;
     }
}
