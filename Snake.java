import java.util.*;
public class Snake {
    static Random rand = new Random();
    static int free(ArrayList<Integer> snake, int food, int gate, int size) {
        int pos;
        while (true) {
            int r = rand.nextInt(size) + 1;
            int c = rand.nextInt(size) + 1;
            pos = r * (size + 2) + c;
            if (!snake.contains(pos) && pos != food && pos != gate) {
                return pos;
            }
        }
    }
    static void show(ArrayList<Integer> snake, int food, int gate,
                     int size, int score, int got, int target, int moves) {

        String[][] grid = new String[size + 2][size + 2];
        for (int i = 0; i < size + 2; i++) {
            for (int j = 0; j < size + 2; j++) {
                if (i == 0 || j == 0 || i == size + 1 || j == size + 1) {
                    grid[i][j] = "🟫";
                } else {
                    grid[i][j] = "⬜";
                }
            }
        }
        for (int i = 1; i < snake.size(); i++) {
            int pos = snake.get(i);
            int r = pos / (size + 2);
            int c = pos % (size + 2);
            grid[r][c] = "🟢";
        }
        int head = snake.get(0);
        int hr = head / (size + 2);
        int hc = head % (size + 2);
        grid[hr][hc] = "🐲";
        if (food != -1) {
            int r = food / (size + 2);
            int c = food % (size + 2);
            grid[r][c] = "🍎";
        }

        if (gate != -1) {

            int r = gate / (size + 2);
            int c = gate % (size + 2);

            grid[r][c] = "🚪";
        }

        System.out.println("\n==============================================");
        System.out.println("               🐲 WILD TRAIL 🐲");
        System.out.println("==============================================");

        System.out.println("⭐ Score        : " + score);
        System.out.println("🍎 Food         : " + got + "/" + target);
        System.out.println("🐲 Snake Length : " + snake.size());
        System.out.println("👣 Moves        : " + moves);

        System.out.println();

        for (int i = 0; i < size + 2; i++) {

            for (int j = 0; j < size + 2; j++) {
                System.out.print(grid[i][j] + " ");
            }

            System.out.println();
        }
    }

    static void play(Scanner sc) {

        System.out.print("Enter grid size: ");
        int size = sc.nextInt();

        if (size < 3) {
            System.out.println("Grid size must be at least 3.");
            return;
        }

        System.out.print("Enter number of Power Foods: ");
        int target = sc.nextInt();

        if (target < 1 || target > size * size - 2) {
            System.out.println("Invalid food count!");
            return;
        }

        ArrayList<Integer> snake = new ArrayList<>();

        int r = rand.nextInt(size) + 1;
        int c = rand.nextInt(size) + 1;

        int start = r * (size + 2) + c;

        snake.add(start);

        int food = free(snake, -1, -1, size);
        int gate = -1;

        int score = 0;
        int got = 0;
        int moves = 0;

        int up = -1;
        int down = 1;
        int left = -1;
        int right = 1;

        boolean win = false;
        boolean quit = false;

        while (!win && !quit) {

            show(snake, food, gate, size, score, got, target, moves);

            System.out.print("\nMove: ");

            char ch = sc.next().toLowerCase().charAt(0);

            if (ch == 'q') {
                quit = true;
                break;
            }

            int head = snake.get(0);

            int nr = head / (size + 2);
            int nc = head % (size + 2);

            if (ch == 'w') {
                nr = nr + up;
            }
            else if (ch == 's') {
                nr = nr + down;
            }
            else if (ch == 'a') {
                nc = nc + left;
            }
            else if (ch == 'd') {
                nc = nc + right;
            }
            else {
                System.out.println("Invalid direction!");
                continue;
            }

            if (nr == 0) {
                nr = size;
            }
            else if (nr == size + 1) {
                nr = 1;
            }

            if (nc == 0) {
                nc = size;
            }
            else if (nc == size + 1) {
                nc = 1;
            }

            int next = nr * (size + 2) + nc;

            boolean eat = (next == food);

            if (!eat) {
                snake.remove(snake.size() - 1);
            }

            int hit = -1;

            for (int i = 0; i < snake.size(); i++) {

                if (snake.get(i) == next) {
                    hit = i;
                    break;
                }
            }

            if (hit != -1) {

                while (snake.size() > hit) {
                    snake.remove(snake.size() - 1);
                }
            }

            snake.add(0, next);

            moves++;

            if (eat) {

                score++;
                got++;

                System.out.println("\n🍎 Power Food Collected!");

                food = -1;

                if (got < target) {

                    food = free(snake, -1, gate, size);
                }
                else {

                    gate = free(snake, -1, -1, size);

                    System.out.println("🚪 Exit Gate Opened!");
                }
            }

            if (next == gate && gate != -1) {
                win = true;
            }
        }

        if (win) {

            show(snake, food, gate, size, score, got, target, moves);

            System.out.println("\n==============================================");
            System.out.println("                 🏆 YOU WIN!");
            System.out.println("==============================================");

            System.out.println("\nCongratulations!");
            System.out.println("🍎 All Power Foods Collected!");
            System.out.println("🚪 You Escaped Successfully!");

            System.out.println("\nFINAL STATISTICS");
            System.out.println("--------------------------------");

            System.out.println("⭐ Final Score  : " + score);
            System.out.println("🐲 Snake Length : " + snake.size());
            System.out.println("👣 Total Moves  : " + moves);

            System.out.println("\nThanks for Playing!");
        }
        else {
            System.out.println("\nGame Exited!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String again = "y";

        while (again.equals("y")) {

            play(sc);

            System.out.print("\nPlay Again? (Y/N): ");

            again = sc.next().toLowerCase();
        }

        System.out.println("\nThanks for Playing!");

        sc.close();
    }
}