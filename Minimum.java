
import java.util.*;

public class Minimum {

    public static void main(String[] args) {

        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};

        int x = 5;
        int y = 6;

        int posX = -1;
        int posY = -1;

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == x) {
                posX = i;
            }

            if (arr[i] == y) {
                posY = i;
            }

            if (posX != -1 && posY != -1) {

                int distance = Math.abs(posX - posY);

                if (distance < min) {
                    min = distance;
                }
            }
        }

        if (posX == -1 || posY == -1) {
            System.out.println(-1);
        } else {
            System.out.println(min);
        }
    }
}
