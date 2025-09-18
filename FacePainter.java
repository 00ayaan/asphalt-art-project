import org.code.neighborhood.*;


public class FacePainter extends PainterPlus{
/* 
  - goes row by row and paints the face
  - takes the paintRestOfFace and implements it into one smooth function
  - moves the painter down to the bottom right
*/
  public void paintFace(){
    // combines all methods to create our face
    moveToStartFace();
    paintRestOfFace();

    turnRight();
    turnRight();

    while(canMove()){
      move();
    }
    turnLeft();
    while(canMove()){
      move();
    }
    turnRight();
  }

  /* 
    - paints the rest of the face row by row after the painter
      gets to the start of the face
    - uses loops to paint large white spots of the face
    */
  public void paintRestOfFace(){
    paint("white");
    turnLeft();

    for (int i = 0; i<2; i++){
      move();
      paint("white");
    }

   move();
    move();
    turnRight();
    move();
    turnRight();

    paint("white");
    // paints a row
    for (int i = 0; i<4; i++){
      move();
      paint("white");
    }

    move();
    turnLeft();
    move();
    turnLeft();
    paint("white");
    move();

    for (int i = 0; i<4; i++){
      move();
      paint("white");
    }

    turnRight();
    move();
    turnRight();
    paint("white");
    // paints another row
    for (int i = 0; i<3; i++){
      move();
      paint("white");
    }
    for(int i = 0; i<6;i++){
      move();
    }
    paint("white");
    move();
    paint("white");
    turnLeft();
    move();
    turnLeft();
    paint("white");

    move();
    move();
    paint("white");
    move();
    move();
    move();
    paint("white");
    move();
    move();
    paint("white");
    move();
    paint("white");
    move();
    move();
    move();
    turnRight();
    move();
    turnRight();
    paint("white");
    move();
    paint("white");

    move();
    move();
    // paints another row
    for (int i = 0; i<3; i++){
      paint("white");
      move();
    }

    move();
    move();
    
    for (int i = 0; i<2; i++){
      paint("white");
      move();
    }
    turnLeft();
    move();
    turnLeft();
    move();
    move();

    for (int i = 0; i<7; i++){
      paint("white");
      move();
    }
    turnRight();
    move();
    turnRight();
    for (int i = 0; i<7; i++){
      paint("white");
      move();
    }  

    turnLeft();
    move();
    turnLeft();
    move();

    for (int i = 0; i<6; i++){
      paint("white");
      move();
    }
    paint("white");
// paints the mouth
    turnRight();
    move();
    turnRight();
    paint("white");
    move();
    move();
    move();
    paint("white");
    move();
    paint("white");

    turnLeft();
    move();
    turnLeft();
    move();
    move();
    paint("white");
    move();
    paint("white");

    turnRight();
    move();
    move();
    turnRight();
    
    paint("white");
    move();
    paint("white");

    for (int i = 0; i<9; i++){
      move();
    }
    turnRight();
    move();
    paint("white");
    
  }
  
  /* - moves the painter to the start of the face
     - sets us up to paint the face perfectly
   */
  public void moveToStartFace(){
    for (int i = 0; i<17; i++){
      move();
    }
    turnRight();
    for (int i = 0; i<9; i++){
      move();
    }
  }
}