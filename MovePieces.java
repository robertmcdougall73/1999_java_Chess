// Move pieces on the board

public class MovePieces {

  // Receives board and who's next, and determines possible moves.
  private static int[] possibleMoves(int tempBoard[], int whitesTurn) {
    int i;
    int moveIndex = 0;
    int checkPiece;
    int partialStep;
    int[] myMove = new int[100];
    // Position "i" has piece "tempBoard[i]".
    // For every square on the board
    for (i=0; i<64; i++) {
      // Set some parameters
      int xCoord = i % 8;
      int yCoord = i / 8;
      // Is it whites turn ?
      if (whitesTurn == 1) {
        // Am I looking at a white pawn ?
        if ((tempBoard[i] == 21) || (tempBoard[i] == 22)) {
          // Can this piece move forward two ?
          if ((yCoord == 6) && ((tempBoard[i-8] ==25) || (tempBoard[i-8] == 26))
            && ((tempBoard[i-16] ==25) || (tempBoard[i-16] == 26))) {
            // The piece at i can move up 2 !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord-2);
            moveIndex++;
          }
          // Can this piece move forward one ?
          if ((tempBoard[i-8] ==25) || (tempBoard[i-8] == 26)) {
            // The piece at i can move up 1 !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord-1);
            moveIndex++;
          }
          // Can this piece take forward left ?
          if ((xCoord != 0) && (AnalyseSquare.isBlackPieceThere(tempBoard, (i-9)) == 1)) {
            // The piece at i can move up left !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord-1);
            moveIndex++;
          }
          // Can this piece take forward right ?
          if ((xCoord != 7) && (AnalyseSquare.isBlackPieceThere(tempBoard, (i-7)) == 1)) {
            // The piece at i can move up right !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord-1);
            moveIndex++;
          }
        }
        // Am I looking at a white knight ?
        if ((tempBoard[i] == 5) || (tempBoard[i] == 6)) {
          // Can it move 2 up and one left ?
          checkPiece = i-17;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 2) && (xCoord >= 1))  {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord-2);
              moveIndex++;
            }
          }
          // Can it move 2 up and one right ?
          checkPiece = i-15;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 2) && (xCoord <= 6)) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord-2);
              moveIndex++;
            }
          }
          // Can it move 2 left and one up ?
          checkPiece = i-10;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 1) && (xCoord >= 2)) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-2) * 10) + (yCoord-1);
              moveIndex++;
            }
          }
          // Can it move 2 left and one down ?
          checkPiece = i+6;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 6) && (xCoord >= 2)) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-2) * 10) + (yCoord+1);
              moveIndex++;
            }
          }
          // Can it move 2 down and one left ?
          checkPiece = i+15;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 5) && (xCoord >= 1)) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord+2);
              moveIndex++;
            }
          }
          // Can it move 2 down and one right ?
          checkPiece = i+17;
	  if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 5) && (xCoord <= 6)) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord+2);
              moveIndex++;
            }
	  }
          // Can it move 2 right and one up ?
          checkPiece = i-6;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 1) && (xCoord <= 5)) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+2) * 10) + (yCoord-1);
              moveIndex++;
            }
          }
          // Can it move 2 right and one down ?
          checkPiece = i+10;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 6) && (xCoord <= 5)) {
	    if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+2) * 10) + (yCoord+1);
              moveIndex++;
            }
	  }
        }
        // Am I looking at a white bishop ?
        if ((tempBoard[i] == 9) || (tempBoard[i] == 10)) {
          int numOfSteps;
          int aValidMove;
          // For each move up to 7 further
          for (numOfSteps = 1; numOfSteps <= 7; numOfSteps++) {
            // Can I move to numOfSteps up right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps up left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
          }
        }
        // Am I looking at a white rook ?
        if ((tempBoard[i] == 1) || (tempBoard[i] == 2)) {
          int numOfSteps;
          int aValidMove;
          // For each move up to 7 further
          for (numOfSteps = 1; numOfSteps <= 7; numOfSteps++) {
            // Can I move to numOfSteps right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps down ?
            aValidMove = 1;
            checkPiece = i + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (numOfSteps > xCoord)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps up ?
            aValidMove = 1;
            checkPiece = i - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (numOfSteps > yCoord)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
          }
        }
        // Am I looking at a white queen ?
        if ((tempBoard[i] == 13) || (tempBoard[i] == 14)) {
          int numOfSteps;
          int aValidMove;
          // For each move up to 7 further
          for (numOfSteps = 1; numOfSteps <= 7; numOfSteps++) {
            // Can I move to numOfSteps up right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps up left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps down ?
            aValidMove = 1;
            checkPiece = i + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps up ?
            aValidMove = 1;
            checkPiece = i - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
          }
        }
        // Is it a white king ?
        if ((tempBoard[i] == 17) || (tempBoard[i] == 18)) {
          // Can the king move right one ?
          checkPiece = i + 1;
          if (xCoord != 7) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord);
              moveIndex++;
            }
          }
          // Can the king move down one ?
          checkPiece = i + 8;
          if (yCoord != 7) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord) * 10) + (yCoord+1);
              moveIndex++;
            }
          }
          // Can the king move left one ?
          checkPiece = i - 1;
          if (xCoord != 0) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord);
              moveIndex++;
            }
          }
          // Can the king move up one ?
          checkPiece = i - 8;
          if (yCoord != 0) {
            if (AnalyseSquare.isWhitePieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord) * 10) + (yCoord-1);
              moveIndex++;
            }
          }
        }
      }
      // Is it blacks turn ?
      if (whitesTurn == 0) {
        // Am I looking at a black pawn ?
        if ((tempBoard[i] == 23) || (tempBoard[i] == 24)) {
          // Can this piece move forward two ?
          if ((yCoord == 1) && ((tempBoard[i+8] ==25) || (tempBoard[i+8] == 26))
            && ((tempBoard[i+16] ==25) || (tempBoard[i+16] == 26))) {
            // The piece at i can move down 2 !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord+2);
            moveIndex++;
          }
          // Can this piece move forward one ?
          if ((tempBoard[i+8] ==25) || (tempBoard[i+8] == 26)) {
            // The piece at i can move down 1 !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord+1);
            moveIndex++;
          }
          // Can this piece take forward left ?
          if ((xCoord != 0) && (AnalyseSquare.isWhitePieceThere(tempBoard, (i+9)) == 1)) {
            // The piece at i can move down left !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord+1);
            moveIndex++;
          }
          // Can this piece take forward right ?
          if ((xCoord != 7) && (AnalyseSquare.isWhitePieceThere(tempBoard, (i+7)) == 1)) {
            // The piece at i can move down right !!
            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord+1);
            moveIndex++;
          }
        }
        // Am I looking at a black knight ?
        if ((tempBoard[i] == 7) || (tempBoard[i] == 8)) {
          // Can it move 2 up and one left ?
          checkPiece = i-17;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 2) && (xCoord >= 1))  {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord-2);
              moveIndex++;
            }
          }
          // Can it move 2 up and one right ?
          checkPiece = i-15;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 2) && (xCoord <= 6)) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord-2);
              moveIndex++;
            }
          }
          // Can it move 2 left and one up ?
          checkPiece = i-10;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 1) && (xCoord >= 2)) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-2) * 10) + (yCoord-1);
              moveIndex++;
            }
          }
          // Can it move 2 left and one down ?
          checkPiece = i+6;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 6) && (xCoord >= 2)) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
              myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-2) * 10) + (yCoord+1);
              moveIndex++;
            }
          }
          // Can it move 2 down and one left ?
          checkPiece = i+15;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 5) && (xCoord >= 1)) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord+2);
              moveIndex++;
            }
          }
          // Can it move 2 down and one right ?
          checkPiece = i+17;
	  if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 5) && (xCoord <= 6)) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord+2);
              moveIndex++;
            }
	  }
          // Can it move 2 right and one up ?
          checkPiece = i-6;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord >= 1) && (xCoord <= 5)) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+2) * 10) + (yCoord-1);
              moveIndex++;
            }
          }
          // Can it move 2 right and one down ?
          checkPiece = i+10;
          if ((checkPiece >= 0) && (checkPiece <= 63) && (yCoord <= 6) && (xCoord <= 5)) {
	          if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+2) * 10) + (yCoord+1);
              moveIndex++;
            }
	  }
        }
        // Am I looking at a black bishop ?
        if ((tempBoard[i] == 11) || (tempBoard[i] == 12)) {
          int numOfSteps;
          int aValidMove;
          // For each move up to 7 further
          for (numOfSteps = 1; numOfSteps <= 7; numOfSteps++) {
            // Can I move to numOfSteps up right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps up left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
          }
        }
        // Am I looking at a black rook ?
        if ((tempBoard[i] == 3) || (tempBoard[i] == 4)) {
          int numOfSteps;
          int aValidMove;
          // For each move up to 7 further
          for (numOfSteps = 1; numOfSteps <= 7; numOfSteps++) {
            // Can I move to numOfSteps right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps down ?
            aValidMove = 1;
            checkPiece = i + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (numOfSteps > xCoord)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps up ?
            aValidMove = 1;
            checkPiece = i - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (numOfSteps > yCoord)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
          }
        }
        // Am I looking at a black queen ?
        if ((tempBoard[i] == 15) || (tempBoard[i] == 16)) {
          int numOfSteps;
          int aValidMove;
          // For each move up to 7 further
          for (numOfSteps = 1; numOfSteps <= 7; numOfSteps++) {
            // Can I move to numOfSteps up right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps down left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps up left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps right ?
            aValidMove = 1;
            checkPiece = i + numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((xCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps down ?
            aValidMove = 1;
            checkPiece = i + (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || ((yCoord+numOfSteps) > 7)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i + (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord+numOfSteps);
              moveIndex++;
            }
            // Can I move to numOfSteps left ?
            aValidMove = 1;
            checkPiece = i - numOfSteps;
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (xCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - partialStep;
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	            myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-numOfSteps) * 10) + (yCoord);
              moveIndex++;
            }
            // Can I move to numOfSteps up ?
            aValidMove = 1;
            checkPiece = i - (numOfSteps * 8);
            // Check destination is on board
            if ((checkPiece < 0) || (checkPiece > 63) || (yCoord < numOfSteps)) {
              aValidMove = 0;
            }
            // Check destination does not have same colour
            else if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 1) {
              aValidMove = 0;
            }
            // Check nothing in the way
            else {
              for (partialStep = 1; partialStep < numOfSteps; partialStep++) {
                checkPiece = i - (partialStep * 8);
                if (AnalyseSquare.isNoPieceThere(tempBoard, checkPiece) == 0) {
                  aValidMove = 0;
                }
              }
            }
            if (aValidMove == 1) {
	      			myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + (xCoord * 10) + (yCoord-numOfSteps);
              moveIndex++;
            }
          }
        }
        // Am I looking at a black king ?
        if ((tempBoard[i] == 19) || (tempBoard[i] == 20)) {
          // Can the king move right one ?
          checkPiece = i + 1;
          if (xCoord != 7) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	      			myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord+1) * 10) + (yCoord);
              moveIndex++;
            }
          }
          // Can the king move down one ?
          checkPiece = i + 8;
          if (yCoord != 7) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	      			myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord) * 10) + (yCoord+1);
              moveIndex++;
            }
          }
          // Can the king move left one ?
          checkPiece = i - 1;
          if (xCoord != 0) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	      			myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord-1) * 10) + (yCoord);
              moveIndex++;
            }
          }
          // Can the king move up one ?
          checkPiece = i - 8;
          if (yCoord != 0) {
            if (AnalyseSquare.isBlackPieceThere(tempBoard, checkPiece) == 0) {
	      			myMove[moveIndex] = (xCoord * 1000) + (yCoord * 100) + ((xCoord) * 10) + (yCoord-1);
              moveIndex++;
            }
          }
        }
      }
    }
    return myMove;
  }

  // Receives board and move, and returns new board setup.
  public static int[] makeMove(int board[], int fromPos, int toPos) {
    int i, blackSquare;
    int[] tempBoard = new  int[64];
    for (i=0; i<64; i++) {
      tempBoard[i] = board[i];
    }
    tempBoard[toPos] = board[fromPos];
    blackSquare = (((fromPos/8)%2)+((fromPos%8)%2))%2;
    tempBoard[fromPos] = RobChess.convertPieceLetterToNum('0',blackSquare);
    return tempBoard;
  }

}