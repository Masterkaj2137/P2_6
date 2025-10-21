public class Main {
  public static void main(String[] args) {
    System.out.println("C     F");
    for (int C = 0; C <= 148.9; C+=20){
      double F = C * 2 + 32;
      System.out.println(C + "    " + F);
    }
  }
}