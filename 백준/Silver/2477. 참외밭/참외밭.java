import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int K = sc.nextInt();
        Direction[] A = new Direction[6];
        for (int i = 0; i < 6; i++) {
            int direction = sc.nextInt();
            int length = sc.nextInt();
            A[i] = new Direction(direction, length);
        }

        int maxWidth = 0;
        int maxWidthIndex = 0;
        int maxHeight = 0;
        int maxHeightIndex = 0;
        for (int i = 0; i < 6; i++) {
            if (A[i].direction == 1 || A[i].direction == 2) {
                if (maxWidth < A[i].length) {
                    maxWidth = A[i].length;
                    maxWidthIndex = i;
                }
            } else if (A[i].direction == 3 || A[i].direction == 4) {
                if (maxHeight < A[i].length) {
                    maxHeight = A[i].length;
                    maxHeightIndex = i;
                }
            }
        }
        int maxExtend = maxWidth * maxHeight;

        int emptyHeight = Math.abs(A[(maxWidthIndex + 1) % 6].length - A[(maxWidthIndex - 1 + 6) % 6].length);
        int emptyWidth = Math.abs(A[(maxHeightIndex + 1) % 6].length - A[(maxHeightIndex - 1 + 6) % 6].length);
        int emptyExtent = emptyWidth *  emptyHeight;

        int resultExtend = maxExtend - emptyExtent;
        int result = resultExtend * K;
        
        System.out.println(result);
    }

    static class Direction {
        int direction;
        int length;

        public Direction(int direction, int length) {
            this.direction = direction;
            this.length = length;
        }
    }
}