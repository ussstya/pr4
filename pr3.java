/*На шахматной доске размером 8×8 клеток требуется найти маршрут коня, который проходит через каждую клетку ровно один раз 
(ход конём). Начальная позиция верхний левый угол. Необходимо вывести последовательность ходов в виде координат клеток. */
import java.util.ArrayList;
import java.util.List;

public class pr3 {
    private static final int SIZE = 8;
    private int[][] board;
    private List<String> path;

    public pr3() {
        board = new int[SIZE][SIZE];
        path = new ArrayList<>();
    }

    public boolean solve(int startx, int starty) {
        return solveRecursive(startx, starty, 1);
    }

    private boolean solveRecursive(int x, int y, int moveNum) {
        board[x][y] = moveNum;
        path.add("(" + x + ", " + y + ")");

        if (moveNum == SIZE * SIZE) {
            return true;
        }

        int[] dx = {2, 1, -1, -2, -2, -1, 1, 2};
        int[] dy = {1, 2, 2, 1, -1, -2, -2, -1};

        for (int i = 0; i < dx.length; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];

            if (nextX >= 0 && nextX < SIZE && nextY >= 0 && nextY < SIZE && board[nextX][nextY] == 0) {
                if (solveRecursive(nextX, nextY, moveNum + 1)) {
                    return true;
                }
            }
        }

        board[x][y] = 0;
        path.remove(path.size() - 1);
        return false;
    }

    public void printPath() {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        pr3 knight = new pr3();

        boolean solved = knight.solve(0, 0);

        if (solved) {
            System.out.println("Обход найден!");
            knight.printPath();
        } else {
            System.out.println("Обход не существует");
        }
    }
}