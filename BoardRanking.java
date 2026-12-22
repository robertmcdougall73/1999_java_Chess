public class BoardRanking {

  private static int levelOfDepth = 0;

  // Receives board and who's next, and returns the ranking of this state for the player.
  public static int getBoardRanking(int thisBoard[], int whitesNext, int imWhite) {
    int boardRanking = 0;
    int currentBoard[] = thisBoard;
    int totalBoardRanking = 0;
    levelOfDepth = levelOfDepth + 1;
    int theOutCome = AnalyseBoard.getOutCome(thisBoard, whitesNext);
    // First determine the outcome of the board
    if (theOutCome == 0) {
      if (whitesNext == 1) {
      // white has lost
        if (imWhite == 1) {
          boardRanking = -1;
        }
        else {
          boardRanking = 1;
        }
      }
      else {
      // black has lost
        if (imWhite == 1) {
          boardRanking = 1;
        }
        else {
          boardRanking = -1;
        }
      }
    }
    // stalemate
    else if (theOutCome == 1) {
      boardRanking = 0;
    }
    // game not over
    else if (theOutCome == 2) {
      // From available moves, average the boardRankings after that move has been made.
      if (levelOfDepth < 5) {
        int availableMoves[] = AnalyseBoard.possibleMoves(thisBoard, whitesNext);
        int numOfMoveOptions = 0;
        int potentialBoardRanking[] = new int[50];
        for ( int whichMove = 0; whichMove <= 50; whichMove++ ) {
          if (availableMoves[whichMove] != 0) {
            int onePos = ((availableMoves[whichMove] / 100) / 10);
            onePos = onePos  + (((availableMoves[whichMove] / 100) % 10) * 8);
            int twoPos = ((availableMoves[whichMove] % 100) / 10);
            twoPos = twoPos + (((availableMoves[whichMove] % 100) % 10) * 8);
            int[] aNewBoard = MovePieces.makeMove(thisBoard, onePos, twoPos);
            int tempWhitesTurn = 1 - whitesNext;
            numOfMoveOptions = numOfMoveOptions + 1;
            potentialBoardRanking[numOfMoveOptions] = BoardRanking.getBoardRanking(aNewBoard, tempWhitesTurn, imWhite);
          }
        }
        // Average the potentialBoardRanking's for numOfMoveOptions. This is the boardRanking.
        for ( int aStepForward = 0; aStepForward <= numOfMoveOptions; aStepForward++ ) {
          totalBoardRanking = totalBoardRanking + potentialBoardRanking[aStepForward];
        }
        boardRanking = totalBoardRanking / numOfMoveOptions;
      }
    }
    // email thisBoard[], whitesNext, imWhite, levelOfDepth, boardRanking
    return boardRanking;
    // Use to be : return 1;
  }
}