import org.code.neighborhood.*;

public class RedPainter extends PainterPlus{

  /* - paints the red letters on the album cover
     - moves the painter to the start of red
     - uses the methods to go line by line
     - moves to the corner
     */
  public void paintRed(){
    moveToStartRed();
    paintLineRed();
    paintRestRed();

    while(canMove()){
      move();
    }
    turnRight();

    while(canMove()){
      move();
    }
  }
  /*  - paints the rest of the red text, except for the long line
      - no pattern, so done one at at a time
      - loops are utilized to paint long sections of red or black */
  public void paintRestRed(){
    turnLeft();
    turnLeft();
    for (int i = 0; i<7; i++){
      move();
    }
    turnLeft();
    for (int i = 0; i<6; i++){
      move();
    }
    for (int i = 0; i<3; i++){
      move();
      paint("red");
    }
    //paints first few lines red
    move();
    move();
    paint("red");
    turnLeft();
    move();
    turnLeft();
    paint("red");
    move();
    paint("red");
    move();
    move();
    paint("red");
    move();
    move();
    paint("red");
    move();
    paint("red");
    move();
    move();
    paint("red");
    move();
    move();
    paint("red");

    // paints next few lines according to the design
    move();
    turnRight();
    move();
    turnRight();
    move();
    move();
    paint("red");
    move();
    move();
    move();
    move();
    paint("red");
    move();
    move();
    move();
    paint("red");
    move();
    move();
    paint("red");

    turnLeft();
    move();
    turnLeft();
    paint("red");
    move();
    paint("red");
    move();
    move();
    move();
    for (int i = 0; i<8; i++){
      paint("red");
      move();
    }
    turnRight();
    move();
    turnRight();
    move();
    move();
    move();
    paint("red");
    move();
    move();
    move();
    move();
    paint("red");
    move();
    move();
    for (int i = 0; i<6; i++){
      paint("red");
      move();
    }

    turnLeft();
    move();
    turnLeft();
    move();
    move();
    move();
    paint("red");
    move();
    move();
    paint("red");
    move();
    paint("red");
    move();
    move();
    paint("red");

    move();
    turnRight();
    move();
    turnRight();
    paint("red");
    move();
    move();
    move();
    paint("red");
    move();
    move();
    move();
    paint("red");

    turnLeft();
    move();
    turnLeft();
    move();
    move();
    move();
    paint("red");

    turnRight();
    move();
    turnLeft();

    for (int i = 0; i<8; i++){
      move();
    }
    paint("red");
    

    
  }

  /*  - paints the entire line of the "d" in red 
   *  - turns around and goes to the starting position
   *     the next method
   */
  public void paintLineRed(){
    //paints the red dot on top of the black
    paint("red");
    turnLeft();
    turnLeft();
    move();
    turnLeft();

    for (int i = 0; i<6; i++){
      move();
      paint("red");
    }
    turnLeft();
    //paints the very left horizontal red line
    for (int i = 0; i<3; i++){
      move();
      paint("red");
    }
    turnLeft();
    turnLeft();
    for (int i = 0; i<3; i++){
      move();
    }
    turnLeft();
    for (int i = 0; i<5; i++){
      move();
      paint("red");
    }
    
    
  }

  /* - moves the painter to the start of the red
     - sets us up for the next method
  */
  public void moveToStartRed(){
    turnRight();
    move();
    turnLeft();
    for (int i = 0; i<23; i++){
          move();
    }

  }
}