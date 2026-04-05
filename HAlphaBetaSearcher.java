import java.util.ArrayList;

public class HAlphaBetaSearcher implements GameTreeSearcher{
    private int depthLimit;
    private int nodeCount;
    private int bestMove = GameNode.UNDEFINED_MOVE;

    public HAlphaBetaSearcher(int depthLimit) {
        this.depthLimit = depthLimit;
    }

    @Override
    public double eval(GameNode node) {
        nodeCount = 0;

        return alphaBetaEval(node, depthLimit, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
    }

    public double alphaBetaEval(GameNode node, int depth, double alpha, double beta){
        if (depth == 0 || node.gameOver()) {
            return node.utility();
        }

        int localBestMove = GameNode.UNDEFINED_MOVE;
        boolean maximizing = (node.getPlayer() == GameNode.MAX);

		nodeCount++;
        
        ArrayList<GameNode> children = node.expand();
        
        
        for(GameNode child : children){
            double childUtility = alphaBetaEval(child, depth - 1, alpha, beta);
            
            if(maximizing && childUtility > alpha){
                alpha = childUtility;
                localBestMove = child.prevMove;

                if(beta <= alpha){
                    return alpha;
                }
            }
            else if (!maximizing && childUtility < beta){
                beta = childUtility;
                localBestMove = child.prevMove;

                if(alpha >= beta){
                    return beta;
                }
            }
            
        }

        bestMove = localBestMove;
        return (maximizing) ? alpha : beta;
    }
    @Override
    public int getBestMove() {
        return bestMove;
    }

    @Override
    public int getNodeCount() {
        return nodeCount;
    }
    
}
