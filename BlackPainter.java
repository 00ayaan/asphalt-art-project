import org.code.neighborhood.*;

public class BlackPainter extends PainterPlus{
  /* - Combines the rightMove and leftMove functions
     - Loops it 14 times to fill the black rectangle area */
  public void paintBlack(){
    moveToStartBlack();
    for (int i = 0; i < 14; i++){
      rightMoveBlack();
      leftMoveBlack();
    }
    while(canMove()){
      move();
    }
    turnRight();
    move();
  }
  /* - the painter moves to the right painting everything in 
       its path 21 times 
     - turns around and moves to the next row  
  */
  public void rightMoveBlack(){
    //paints the one entire row of the black rectangle 
    for (int i = 0; i<21; i++){
      paint("black");
      move();
    }
    paint("black");
    //turns around
    turnRight();
    move();
    turnRight();
  }
  /* - the painter moves to the left painting everything in its 
       path 21 times 
    - turns around and moves to the next row
  */
  public void leftMoveBlack(){
    //paints the one entire row of the black rectangle 
    for (int i = 0; i<21; i++){
      paint("black");
      move();
    }
    paint("black");
    //turns around
    turnLeft();
    move();
    turnLeft();
  }
  /* - Moves the painter to the starting position 
     - start painting the black part of the image */
  public void moveToStartBlack(){
   for (int i = 0; i<5; i++ ){
     move();
   }
    turnRight();
    move();
    move();
    turnLeft();
  }
}