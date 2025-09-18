import org.code.neighborhood.*;

public class WhitePainter extends PainterPlus{

/*  - Combines painting to the right and the left
    - alternates between them to create a white background */
  public void paintWhite(){
    // loops it 15 times to fill up the 32x32 grid
    for (int i = 0; i<15; i++){
      rightMove();
      leftMove();
    }
    //does it one more time seperate so the painter does not move out of bounds
    rightMove();
    while(canMove()){
   paint("white");
   move();
  }
  paint("white");

    turnRight();
    turnRight();

    while(canMove()){
      move();
    }
    turnRight();
  }

/*  - Painter moves to the right painting everything in its path
    - and then moving to the next row and turning around */
public void rightMove(){
  //paints the entire row white
  while(canMove()){
   paint("white");
   move();
  }
  paint("white");
  turnRight();
  move();
  paint("white");
  turnRight();
  
}
/* - Painter moves to the right painting everything in its path, 
   - moving to the next row and turning around */
public void leftMove(){
  //paints the entire row white
  while(canMove()){
   paint("white");
   move();
  }
  paint("white");
  turnLeft();
  move();
  paint("white");
  turnLeft();
}
  
}