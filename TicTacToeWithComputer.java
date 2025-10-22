import java.util.*;

public class TicTacToeWithComputer {
    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++)
            Arrays.fill(board[i], ' ');

        while (true) {
            printBoard();
            playerTurn();
            if (checkWin('X')) {
                printBoard();
                System.out.println("Game ended, Player Win");
                break;
            }
            if (isFull()) {
                printBoard();
                System.out.println("Game ended, Draw");
                break;
            }

            cpuTurn();
            if (checkWin('O')) {
                printBoard();
                System.out.println("Game ended, CPU Win");
                break;
            }
        }
    }

    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.printf(" %c | %c | %c \n", board[i][0], board[i][1], board[i][2]);
            if (i < 2) System.out.println("---------");
        }
        System.out.println();
    }

    static void playerTurn() {
        System.out.println("Player's turn");
        int r, c;
        while (true) {
            System.out.print("Enter a row (0,1 or 2): ");
            r = sc.nextInt();
            System.out.print("Enter a column (0,1 or 2): ");
            c = sc.nextInt();
            if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == ' ') {
                board[r][c] = 'X';
                break;
            } else System.out.println("Invalid move, try again.");
        }
    }

    static void cpuTurn() {
        Random rand = new Random();
        int r, c;
        do {
            r = rand.nextInt(3);
            c = rand.nextInt(3);
        } while (board[r][c] != ' ');
        board[r][c] = 'O';
    }

    static boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) return true;
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) return true;
        }
        return (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            || (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }

    static boolean isFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ') return false;
        return true;
    }
}
