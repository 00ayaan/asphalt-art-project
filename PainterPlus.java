import org.code.neighborhood.*;

public class PainterPlus extends Painter{

  /* turns the character to the right
   */
  public void turnRight() {
    turnLeft();
    turnLeft();
    turnLeft();
  }
  //takes all the paint the painter is standing on
  public void takeAllPaint(){
    while(isOnBucket()){
      takePaint();
    }
    }
  /* moves the painter as far as it can go 
   */
  public void moveFast(){
    while(canMove()){
      move();
    }
  }
  /* paints the entire row a color */
  public void paintToEmpty(String color){
  
    while(hasPaint()){
      paint(color);
      move();     
    }
    }
  /* paints a donut/paints a circle */
  public void paintDonut(String color){
    while(hasPaint()){
      turnRight();
      move();
      paint(color);
      move();
      paint(color);
    }
  }
}
  


  
