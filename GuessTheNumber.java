
// Import
import java.util.Scanner;
import java.util.Random;

class GuessTheNumber {
    public static void main(String[] args) {

        // ASCII Art
        System.out.println("\n\n  ________                            __________________ \r\n" + //
                " /  _____/ __ __   ____   ______ _____\\_____   \\_____   \\\r\n" + //
                "/   \\  ___|  |  \\_/ __ \\ /  ___//  ___/  /   __/  /   __/\r\n" + //
                "\\    \\_\\  \\  |  /\\  ___/ \\___ \\ \\___ \\  |   |    |   |   \r\n" + //
                " \\______  /____/  \\___  >____  >____  > |___|    |___|   \r\n" + //
                "        \\/            \\/     \\/     \\/  <___>    <___>   ");

        gameIntro();

    }

    public static void gameIntro() {
        // Creating Instance
        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        // Variable Initialize ad Declare
        int min = 1, max = 100, life;
        int ran_num = random.nextInt((max - min) + 1) + min;

        System.out.println(
                "\n\nThis is a number guessing game ranged from 0 to 100.\nGame Levels:\n1.Easy(10)\n2.Medium(8)\n3.Hard(6)\n4.Extreme(4)");
        System.out.print("Please select your level(1,2,3,4): ");
        int choice = scan.nextInt();

        switch (choice) {
            case 1:
                System.out.println("\nLevel:    EASY");
                life = 10;
                game(life, ran_num);
                break;
            case 2:
                System.out.println("\nLevel:    MEDIUM");
                life = 8;
                game(life, ran_num);
                break;
            case 3:
                System.out.println("\nLevel:    HARD");
                life = 6;
                game(life, ran_num);
                break;
            case 4:
                System.out.println("\nLevel:    EXTREME");
                life = 4;
                game(life, ran_num);
                break;
            default:
                System.out.println("\nPlease enter a valid input!!!");
                gameIntro();
                break;
        }
        scan.close();
    }

    public static void game(int life, int ran_num) {

        Scanner scan = new Scanner(System.in);

        int max_life = life;

        System.out.println("You have " + life + " chances to guess the number correctly. Here goes now...");

        while (life > 0) {
            System.out.println("\nLife: " + life + "/" + max_life);
            System.out.print("Enter a number: ");
            int guessnum = scan.nextInt();
            if (guessnum == ran_num) {
                gameWin(life, ran_num, max_life);
                scan.close();
                break;
            } else if (guessnum > ran_num || guessnum < ran_num) {
                String diff = checkDiff(guessnum, ran_num);
                System.out.println(guessnum + " is " + diff + " compared to the actual number.");
            }
            life--;
        }
        if (life == 0) {
            gameOver(ran_num);
            scan.close();
        }
    }

    public static String checkDiff(int guessnum, int ran_num) {
        if (guessnum > ran_num) {
            if (guessnum - ran_num > 90) {
                return "Far Away";
            } else if (guessnum - ran_num > 75) {
                return "Very Very High";
            } else if (guessnum - ran_num > 50) {
                return "Very High";
            } else if (guessnum - ran_num > 25) {
                return "High";
            } else {
                return "Little High";
            }
        } else {
            if (ran_num - guessnum > 90) {
                return "Far Beyond";
            } else if (ran_num - guessnum > 75) {
                return "Very Very Low";
            } else if (ran_num - guessnum > 50) {
                return "Very Low";
            } else if (ran_num - guessnum > 25) {
                return "Low";
            } else {
                return "Little Low";
            }
        }
    }

    public static void gameWin(int life, int ran_num, int max_life) {
        System.out.println("\n\n __        _____ _   _ \r\n" + //
                " \\ \\      / /_ _| \\ | |\r\n" + //
                "  \\ \\ /\\ / / | ||  \\| |\r\n" + //
                "   \\ V  V /  | || |\\  |\r\n" + //
                "    \\_/\\_/  |___|_| \\_|\r\n" + //
                "                       ");
        System.out.println(
                "\nYou have correctly guessed the number " + ran_num + ".\nScore: " + life + "/" + max_life);
    }

    public static void gameOver(int ran_num) {
        System.out.println("\n\n  _     ___  ____  _____ \r\n" + //
                " | |   / _ \\/ ___|| ____|\r\n" + //
                " | |  | | | \\___ \\|  _|  \r\n" + //
                " | |__| |_| |___) | |___ \r\n" + //
                " |_____\\___/|____/|_____|\r\n" + //
                "                         ");
        System.out.println("\nThe correct number is " + ran_num);
    }
}