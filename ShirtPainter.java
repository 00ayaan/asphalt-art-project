import org.code.neighborhood.*;

public class ShirtPainter extends PainterPlus{
  /* - paints the shirt
     - goes row by row and paints the shirt
     - returns back to the bottom right of the grid
   */
  public void paintShirt(){ 
    //calls our two existing functions
    moveToStartShirt();
    paintRestOfShirt();

    turnRight();
    turnRight();

    while(canMove()){
      move();
    }
    turnRight();
    while(canMove()){
      move();
    }
  }

  /* - goes line by line to try paint the shirt
     - uses loops to paint the long white lines
     - paints the cross
     */
  public void paintRestOfShirt(){
    turnRight();
    move();
    turnRight();
    turnRight();
// paints a row
    for (int i = 0; i<3; i++){
      paint("white");
      move();
    }
    paint("white");
    turnRight();
    move();
    turnRight();
    move();
    move();
    turnRight();
    turnRight();
// paints a row
    for (int i = 0; i<4; i++){
      paint("white");
      move();
    }
    paint("white");
// paints a row

    for (int i = 0; i<7; i++){
      move();
    }
    paint("white");
    turnRight();
    move();
    turnRight();

    paint("white");
    move();
    paint("white");

    move();
    move();
    move();
    move();
// paints a row
    for (int i = 0; i<6; i++){
      paint("white");
      move();
    }
    paint("white");

    turnLeft();
    move();
    turnLeft();
    move();

    for (int i = 0; i<10; i++){
      paint("white");
      move();
    }
    paint("white");

    turnRight();
    move();
    turnRight();
    move();

    for (int i = 0; i<8; i++){
      paint("white");
      move();
    }
    paint("white");

    turnLeft();
    move();
    turnLeft();

    move();
    move();
    move();

    for (int i = 0; i<5; i++){
      paint("white");
      move();
    }
    paint("white");
    turnRight();
    move();
    turnRight();
    move();
    paint("white");
    move();
    turnLeft();
    move();
    turnLeft();
// paints the cross
    for(int i = 0; i<2; i++){
      paint("white");
      move();
    }
    paint("white");

    turnRight();
    move();
    turnRight();
    move();
    paint("white");

    
  }
  /* 
    - moves to the start of the shirt part
    - sets us up perfectly to complete the shirt
  */
  public void moveToStartShirt(){
    //moves to the correct coordinate of the start of the shirt
    for (int i = 0; i<10; i++){
      move();
    }
    turnRight();

    for (int i = 0; i<21; i++){
      move();
    }
  }
}