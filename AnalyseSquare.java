// Analyse a square on the board

public class AnalyseSquare {

  // Is there no piece there ?
  public static int isNoPieceThere(int tempBoard[], int boardPos) {
    if (((tempBoard[boardPos]) >= 24) && ((tempBoard[boardPos]) <= 27)) {
      return 1;
    }
    else {
      return 0;
    }
  }

  // Is there a white piece there ?
  public static int isWhitePieceThere(int tempBoard[], int boardPos) {
    if ((((tempBoard[boardPos]-1) % 4) < 2) && ((tempBoard[boardPos]) <= 24)) {
      return 1;
    }
    else {
      return 0;
    }
  }

  // Is there a black piece there ?
  public static int isBlackPieceThere(int tempBoard[], int boardPos) {
    System.out.print(boardPos);
    System.out.print(tempBoard[boardPos]);
    if ((((tempBoard[boardPos]-1) % 4) > 1) && ((tempBoard[boardPos]) <= 24)) {
      return 1;
    }
    else {
      return 0;
    }
  }

  // Is current colour of piece there ?
  public static int isCurrentColourOfPieceThere(int tempBoard[], int boardPos, int whitesTurn) {
    if (whitesTurn == 1) {
      if (isWhitePieceThere(tempBoard, boardPos) == 1) {
        return 1;
      }
      else {
        return 0;
      }
    }
    if (whitesTurn == 0) {
      if (isBlackPieceThere(tempBoard, boardPos) == 1) {
        return 1;
      }
      else {
        return 0;
      }
    }
    return 0;
  }

}

