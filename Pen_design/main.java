public class Main{
  public static void main(String[] args){
    LoadRegisteredPen.registerPens();

    pen pen = PenFactory.createPen("Gel", "Red", true);
    pen.start();
    pen.write("This is my first line");
    pen.close();
    pen.refill();
  }  
}
