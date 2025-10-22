import java.util.Scanner;

public class GradeMCQ {
    public static void main(String[] args) {
        char[][] answers = {
            {'B', 'B', 'A', 'C', 'C', 'D'},
            {'C', 'D', 'D', 'B', 'B', 'A'},
            {'C', 'D', 'D', 'B', 'B', 'A'},
            {'A', 'B', 'C', 'C', 'B', 'A'}
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the key to the MCQ (6 letters separated by space): ");
        char[] key = new char[6];
        for (int i = 0; i < 6; i++) {
            key[i] = sc.next().charAt(0);
        }

        for (int i = 0; i < answers.length; i++) {
            int correct = 0;
            for (int j = 0; j < answers[i].length; j++) {
                if (answers[i][j] == key[j]) {
                    correct++;
                }
            }
            String result = (correct >= 3) ? "passed" : "failed";
            System.out.printf("Student %d's correct count is %d. Therefore, he/she %s the test.\n",
                    i, correct, result);
        }
    }
}
