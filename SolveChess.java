// Solve the Chess Program

public class SolveChess {

  // Function receives an array of the board, and returns the best move for either colour next.
  public static String getSolution(int board[], int whitesTurn) {
    String theFinalSolution = "";
    int moveSuggestion;
    if (whitesTurn == 1) {
      moveSuggestion = AnalyseBoard.bestNextMove(board, 1);
      if (moveSuggestion == 9999) {
        theFinalSolution = "White's Turn: ???";
      }
      else if (moveSuggestion == 9998) {
        theFinalSolution = "White's Turn: Black Wins!!";
      }
      else if (moveSuggestion == 9997) {
        theFinalSolution = "White's Turn: Stalemate!!";
      }
      else {
        moveSuggestion = moveSuggestion + 1111;
        theFinalSolution = "White's Turn: " + moveSuggestion;
      }
    }
    else {
      moveSuggestion = AnalyseBoard.bestNextMove(board, 0);
      if (moveSuggestion == 9999) {
        theFinalSolution = "Black's Turn: ???";
      }
      else if (moveSuggestion == 9998) {
        theFinalSolution = "Black's Turn: White Wins!!";
      }
      else if (moveSuggestion == 9997) {
        theFinalSolution = "Black's Turn: Stalemate!!";
      }
      else {
        moveSuggestion = moveSuggestion + 1111;
        theFinalSolution = "Black's Turn: " + moveSuggestion;
      }
    }
    return theFinalSolution;
  }
}
