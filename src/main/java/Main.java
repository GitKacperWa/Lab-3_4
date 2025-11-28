
// import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Scanner;
// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
    Scanner number = new Scanner(System.in);

    System.out.println("Enter number");
    int a = number.nextInt();

    for (int i = 1; i <= a; i++) {
      System.out.print(" ".repeat(a - i));
      System.out.println("*".repeat(2 * i - 1));
    }

    int width = 3;
    int height = 2;
    int full_width = 2 * a - 1;
    int left = (full_width - width) / 2;

    for (int i = 0; i < height; i++) {
      System.out.print(" ".repeat(left));
      System.out.println("*".repeat(width));
    }
  }

  // @Test
  // void addition() {
  // assertEquals(2, 1 + 1);
  // }
}