import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

  WhitePainter AyaanWhite = new WhitePainter();    
  AyaanWhite.paintWhite();

  BlackPainter AyaanBlack = new BlackPainter();
  AyaanBlack.paintBlack();

  RedPainter AyaanRed = new RedPainter();
  AyaanRed.paintRed();

  FacePainter AyaanFace = new FacePainter();
  AyaanFace.paintFace();

  ShirtPainter AyaanShirt = new ShirtPainter();
  AyaanShirt.paintShirt();

  //Prints out the album name and the artist into the console
  System.out.println();
  System.out.print("Whole Lotta Red - Playboi Carti");
    
  }
}