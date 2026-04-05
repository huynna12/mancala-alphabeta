public class H2MancalaPlayer implements MancalaPlayer {
    @Override
    public int chooseMove(MancalaNode node, long timeRemaining) {

        //Implement iterative deepening to search for the bestMove
        //using the HAlphaBetaSearcher class with the constructor taking a depth limit   
        double DEPTH_FACTOR = (piecesRemaining(node) > 16) ? 1.8 : 1.3;
        // final double DEPTH_FACTOR = 1.3;
		   int depthLimit = (int) (DEPTH_FACTOR * Math.log((double) timeRemaining 
							/ piecesRemaining(node)));
		   if (depthLimit < 1) depthLimit = 1;
        
            //  AlphaBetaPruning searcher = new AlphaBetaPruning(depthLimit);
         HAlphaBetaSearcher searcher = new HAlphaBetaSearcher(depthLimit);
         H2MancalaNode searchNode = new H2MancalaNode(node);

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