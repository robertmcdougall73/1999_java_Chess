// The Main File
// board starts at 0, pieces start at 1
import java.awt.*;
import java.awt.image.*;
import java.applet.*;
import java.awt.event.*;
import java.lang.Math;

public class RobChess extends Applet implements MouseListener, MouseMotionListener, KeyListener
{
  // This program creates a grid with rows, columns, elements, square size
  int elementsWide = 8;
  int totalElements = elementsWide * elementsWide;
  int squareDim = 40;
  // In each square there are pieces which can be either clues or part of the solution
  int numberOfPiece = 0;
  int numPieces = 28;
  int RowsOfPieces = 7;
  int ColsOfPieces = 4;
  // Around the grid there are 2 x 3px.
  int backgroundWidth = (squareDim * elementsWide) + (2 * 3) + 30;
  // At the base there is the options window
  int lowerMenuHeight = 100;
  int backgroundHeight = backgroundWidth + lowerMenuHeight;
  // The solution is displayed here
  int solMessageX = 170;
  int solMessageY = 350;
  int solMessageWidth = 150;
  int solMessageHeight = 50;
  Image background;
  Image solutionDigits[]=new Image[numPieces];
  // The user has button options at the bottom
  int numOptions = 4;
  Image buttons[]=new Image[numOptions];
  Graphics bg;
  Font f;
  int bgInt=0xc0c0c0;
  Color bgcol;
  // What appears on the board is in an array called myBoard
  int myBoard[][]=new int[elementsWide][elementsWide];
  // The solution array
  int solution[]=new int[totalElements];
  int tempBoard[]=new int[totalElements];
  int xPos[]=new int[elementsWide];
  int yPos[]=new int[elementsWide];
  int curX;
  int curY;
  int downButton=-1;
  boolean working;
  String theSolutionWhite = "";
  String theSolutionBlack = "";

  public static void main (String args[]) {
    // do nothing
  }

  public void init()
  {
    background=createImage(backgroundWidth,backgroundHeight);
    bg=background.getGraphics();
    f=new Font("SansSerif",Font.PLAIN,12);
    bg.setFont(f);
    String s= "#FFFFFF";
    int i=0;
    int j=s.length();
    while (i<j && Character.digit(s.charAt(i),16)==-1) {
      i++;
    }
    try
    {
      bgInt=Integer.parseInt(s.substring(i),16);
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
    bgcol=new Color((bgInt>>16)&255,(bgInt>>8)&255,bgInt&255);
    prepareBoard();
    prepareBackground();
    addMouseListener(this);
    addMouseMotionListener(this);
    addKeyListener(this);
  }

  void prepareBoard()
  {
    int i,j,k,l;
    String s =  "r,n,b,q,k,b,n,r,p,p,p,p,p,p,p,p,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,P,P,P,P,P,P,P,P,R,N,B,Q,K,B,N,R";
    l=s.length();
    // i is a character including the commas within string s
    i=0;
    // k is a position of a successfully retrieved character
    k=0;
    while (i<l && k<64) {
      int blackSquare = (((k/8)%2)+((k%8)%2))%2;
      j=s.charAt(i);
      if (j != ',') {
        myBoard[k/8][k%8] = convertPieceLetterToNum(j,blackSquare);
        k++;
      }
      i++;
    }
    for (i=0;i<8;i++) {
      xPos[i]=5+(i*squareDim)+(i/3);
      yPos[i]=5+(i*squareDim)+(i/3);
    }
  }

  public static int convertPieceLetterToNum(int theKeyCode, int blackSquare)
  {
    int theKeyNum = 0;
    if (theKeyCode == '0') {
      if (blackSquare == 0)
        theKeyNum = 25; // white
      else
	theKeyNum = 26; // black
    }
    else if (theKeyCode =='R') {
      if (blackSquare == 0)
        theKeyNum = 1; // white
      else
        theKeyNum = 2; // black
    }
    else if (theKeyCode =='r') {
      if (blackSquare == 0)
        theKeyNum = 3; // white
      else
        theKeyNum = 4; // black
    }
    else if (theKeyCode == 'N') {
      if (blackSquare == 0)
        theKeyNum = 6; // white
      else
        theKeyNum = 5; // black
    }
    else if (theKeyCode == 'n') {
      if (blackSquare == 0)
        theKeyNum = 8; // white
      else
        theKeyNum = 7; // black
    }
    else if (theKeyCode == 'B') {
      if (blackSquare == 0)
        theKeyNum = 9; // white
      else
        theKeyNum = 10; // black
    }
    else if (theKeyCode == 'b') {
      if (blackSquare == 0)
        theKeyNum = 11; // white
      else
        theKeyNum = 12; // black
    }
    else if (theKeyCode == 'Q') {
      if (blackSquare == 0)
        theKeyNum = 14; // white
      else
        theKeyNum = 13; // black
    }
    else if (theKeyCode == 'q') {
      if (blackSquare == 0)
        theKeyNum = 16; // white
      else
        theKeyNum = 15; // black
    }
    else if (theKeyCode == 'K') {
      if (blackSquare == 0)
        theKeyNum = 17; // white
      else
        theKeyNum = 18; // black
    }
    else if (theKeyCode == 'k') {
      if (blackSquare == 0)
        theKeyNum = 19; // white
      else
        theKeyNum = 20; // black
    }
    else if (theKeyCode == 'P') {
      if (blackSquare == 0)
        theKeyNum = 22; // white
      else
        theKeyNum = 21; // black
    }
    else if (theKeyCode == 'p') {
      if (blackSquare == 0)
        theKeyNum = 24; // white
      else
        theKeyNum = 23; // black
    }
    return theKeyNum;
  }

  void prepareBackground() {
    MediaTracker mt;
    ImageProducer ip1,ip2;
    Image temp1,temp2;
    int i,j,k;
    // 0-1 white, 2-3 black, 4-5 white, 6-(squareDim*elementsWide - 1) board, 326-327 white, 328-329 black, 330-331 white, then lowerPanel more down
    bg.setColor(Color.white);
    bg.fillRect(0,0,331,431);
    bg.setColor(Color.black);
    // This is 1 px width black board border
    int borderOneXLength = squareDim * elementsWide + 8;
    int borderOneYLength = borderOneXLength + lowerMenuHeight;
    bg.drawRect(2,2,borderOneXLength,borderOneYLength);
    // This is 1 px width black board border
    int borderTwoXLength = squareDim * elementsWide + 6;
    int borderTwoYLength = borderTwoXLength + lowerMenuHeight;
    bg.drawRect(3,3,borderTwoXLength,borderTwoYLength);
    // This is the text display window fill colour before solution chosen
    bg.setColor(Color.lightGray);
    bg.draw3DRect(solMessageX,solMessageY,solMessageWidth,solMessageHeight,false);
    bg.fill3DRect(solMessageX,solMessageY,solMessageWidth,solMessageHeight,false);
    mt=new MediaTracker(this);
    temp1=getImage(getCodeBase(),"thePieces.gif");
    temp2=getImage(getCodeBase(),"userOptions.gif");
    mt.addImage(temp1,0);
    mt.addImage(temp2,0);
    try {
      mt.waitForID(0);
    }
    catch(InterruptedException e) {}
    ip1=temp1.getSource();
    ip2=temp2.getSource();
    // The Pieces are cut up here
    for (i=0;i<ColsOfPieces;i++) {
      for (j=0;j<RowsOfPieces;j++) {
        solutionDigits[((j*ColsOfPieces)+i)]=createImage(new FilteredImageSource(ip1,
        new CropImageFilter((squareDim*i),(squareDim*j),squareDim,squareDim)));
        mt.addImage(solutionDigits[((ColsOfPieces*j)+i)],1);
      }
    }
    // The Buttons are cut up here
    for (i=0;i<4;i++) {
      buttons[i]=createImage(new FilteredImageSource(ip2,
      new CropImageFilter(78*(i/2),32*(i&1),78,32)));
      mt.addImage(buttons[i],1);
    }
    try {
      mt.waitForID(1);
    }
    catch(InterruptedException e) {}
    // This is where the buttons are initially when screen loads
    bg.drawImage(buttons[0],6,solMessageY,this);
    bg.drawImage(buttons[2],88,solMessageY,this);
    fillInSquares();
  }

  void fillInSquares() {
    int i,j;
    bg.setColor(Color.white);
    for (i=0;i<8;i++) {
      for (j=0;j<8;j++) {
        if (myBoard[i][j]>0) {
          bg.drawImage(solutionDigits[myBoard[i][j]-1],xPos[j],yPos[i],this);
        }
        else {
          bg.fillRect(xPos[j],yPos[i],squareDim,squareDim);
        }
      }
    }
  }

  void drawSquare(int x, int y) {
    bg.setColor(Color.white);
    if (myBoard[y][x]>0) {
      bg.drawImage(solutionDigits[myBoard[y][x]-1],xPos[x],yPos[y],this);
    }
    else {
      bg.fillRect(xPos[x],yPos[y],squareDim,squareDim);
    }
  }

  void clearBoard() {
    int i,j,k,blackSquare;
    // Clear entire board if no clues
    for (i=0;i<8;i++) {
      for (j=0;j<8;j++) {
        k = (j * elementsWide) + i;
        blackSquare = (((k/8)%2)+((k%8)%2))%2;
        myBoard[i][j] = convertPieceLetterToNum('0',blackSquare);
      }
    }
    setMessage(null,null);
    fillInSquares();
  }

  void setMessage(String s1, String s2) {
    bg.setColor(Color.lightGray);
    bg.setColor(Color.lightGray);
    // This is how the solution message appears when chosen
    bg.fill3DRect(solMessageX,solMessageY,solMessageWidth,solMessageHeight,false);
    if (s1!=null) {
      bg.setColor(Color.white);
      bg.setFont(new java.awt.Font("Tahoma", Font.BOLD, 12));
      bg.drawString(s1,(solMessageX+20),(solMessageY+20));
      if (s2!=null) {
        bg.drawString(s2,(solMessageX+20),(solMessageY+solMessageHeight-15));
      }
    }
  }

  public void mouseExited(MouseEvent me) {
    if (downButton>=0)
      releaseButton(me);
  }

  public void mouseReleased(MouseEvent me) {
    if (downButton>=0)
      releaseButton(me);
  }

  public void mousePressed(MouseEvent me) {
    int x,y,i,j;
    x=me.getX();
    y=me.getY();
    requestFocus();
    if (x>=xPos[0] && y>=yPos[0] && x<xPos[(elementsWide-1)]+squareDim && y<yPos[(elementsWide-1)]+squareDim) {
      drawSquare(curX,curY);
      curX=0;
      while (xPos[curX]+squareDim<=x)
        curX++;
      curY=0;
      while (yPos[curY]+squareDim<=y)
        curY++;
      drawSquare(curX,curY);
      repaint();
    }
    else if (!working) {
      // Check if mouse clicked on SOLVE button
      if (x>=6 && x<78 && y>=(solMessageY+(squareDim/2)) && y<(solMessageY+(squareDim))) {
        downButton=0;
        // This is where button appears while clicked on
        bg.drawImage(buttons[1],6,solMessageY,this);
        repaint();
      }
      // Check if mouse clicked on CLEAR button
      else if (x>=90 && x<160 && y>=(solMessageY+(squareDim/2)) && y<(solMessageY+(squareDim))) {
        downButton=1;
        // This is where button appears while clicked on
        bg.drawImage(buttons[3],88,solMessageY,this);
        repaint();
      }
    }
  }

  public void releaseButton(MouseEvent me) {
    int x,y;
    x=me.getX();
    y=me.getY();
    if (downButton==0) {
      // When mouse button released, this is where buttons go
      bg.drawImage(buttons[0],6,solMessageY,this);
      // Check if mouse clicked on SOLVE button
      if (x>=6 && x<78 && y>=(solMessageY+(squareDim/2)) && y<(solMessageY+(squareDim)))
      {
        solveBoard();
      }
    }
    else {
      // When mouse button released, this is where buttons go
      bg.drawImage(buttons[2],88,solMessageY,this);
      // Check if mouse clicked on CLEAR button
      if (x>=90 && x<160 && y>=(solMessageY+(squareDim/2)) && y<(solMessageY+squareDim)) {
        clearBoard();
      }
    }
    downButton=-1;
    repaint();
  }

  public void solveBoard() {
    int i,j,k;
    long startTime,endTime;
    working=true;
    k=0;
    for (i=0;i<8;i++) {
      for (j=0;j<8;j++) {
        tempBoard[k++]=myBoard[i][j];
      }
    }
    setMessage("Thinking ...",null);
    repaint();
    theSolutionWhite = SolveChess.getSolution(tempBoard, 1);
    theSolutionBlack = SolveChess.getSolution(tempBoard, 0);
    fillInSquares();
    setMessage(theSolutionWhite, theSolutionBlack);
    working=false;
    repaint();
  }

  public void keyPressed(KeyEvent ke)	{
    int myKeyChar = ke.getKeyCode();
    boolean withShift = ke.isShiftDown();
    int numberOfPiece = 0;
    if (!working) {
      drawSquare(curX,curY);
      // if up pressed, don't go too high
      if (myKeyChar==KeyEvent.VK_UP && curY>0)
        curY--;
      // if down pressed, don't go too low
      else if (myKeyChar==KeyEvent.VK_DOWN && curY<7)
        curY++;
      // if left pressed, don't go too far
      else if (myKeyChar==KeyEvent.VK_LEFT && curX>0)
        curX--;
      // if right pressed, don't go too far
      else if (myKeyChar==KeyEvent.VK_RIGHT && curX<7)
        curX++;
      // if zero or space pressed, clear current spot
      else if (myKeyChar==KeyEvent.VK_0 || myKeyChar==KeyEvent.VK_SPACE) {
        if (((curY%2)+(curX%2))%2 == 0)
          numberOfPiece = 25; // white
        else
          numberOfPiece = 26; // black
        myBoard[curY][curX]=numberOfPiece;
      }
      // else assume something good
      else if (myKeyChar=='R' || myKeyChar=='N' || myKeyChar=='B' || myKeyChar=='Q' || myKeyChar=='K' || myKeyChar=='P') {
        if (myKeyChar==KeyEvent.VK_R && withShift) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 1; // white
          else
            numberOfPiece = 2; // black
        }
        else if (myKeyChar==KeyEvent.VK_R) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 3; // white
          else
            numberOfPiece = 4; // black
        }
        else if (myKeyChar==KeyEvent.VK_N && withShift) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 6; // white
          else
            numberOfPiece = 5; // black
        }
        else if (myKeyChar==KeyEvent.VK_N) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 8; // white
          else
            numberOfPiece = 7; // black
        }
        else if (myKeyChar==KeyEvent.VK_B && withShift) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 9; // white
          else
            numberOfPiece = 10; // black
        }
        else if (myKeyChar==KeyEvent.VK_B) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 11; // white
          else
            numberOfPiece = 12; // black
        }
        else if (myKeyChar==KeyEvent.VK_Q && withShift) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 14; // white
          else
            numberOfPiece = 13; // black
        }
        else if (myKeyChar==KeyEvent.VK_Q) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 16; // white
          else
            numberOfPiece = 15; // black
        }
        else if (myKeyChar==KeyEvent.VK_K && withShift) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 17; // white
          else
            numberOfPiece = 18; // black
        }
        else if (myKeyChar==KeyEvent.VK_K) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 19; // white
          else
            numberOfPiece = 20; // black
        }
        else if (myKeyChar==KeyEvent.VK_P && withShift) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 22; // white
          else
            numberOfPiece = 21; // black
        }
        else if (myKeyChar==KeyEvent.VK_P) {
          if (((curY%2)+(curX%2))%2 == 0)
            numberOfPiece = 24; // white
          else
            numberOfPiece = 23; // black
        }
        myBoard[curY][curX] = numberOfPiece;
      }
      drawSquare(curX,curY);
      repaint();
    }
  }

  public void update(Graphics g) {
    g.drawImage(background,0,0,this);
  }

  public void paint(Graphics g) {
    g.drawImage(background,0,0,this);
  }

  public void keyTyped(KeyEvent ke){}
  public void keyReleased(KeyEvent ke){}
  public void mouseDragged(MouseEvent me) {}
  public void mouseMoved(MouseEvent me) {}
  public void mouseEntered(MouseEvent me) {}
  public void mouseClicked(MouseEvent me) {}

}