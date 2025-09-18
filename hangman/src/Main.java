import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {

    static ArrayList<String> listOfWords = new ArrayList<>();
    static String secretWord;
    static StringBuilder maskedWord = new StringBuilder();
    static final int MISTAKELIMITNUMBER = 6;
    static final String maskingCharacter = "*";
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        do {
            System.out.println("Хотите сыграть? y/n");
            if (scanner.next().equals("y")) {
                gameLoop();
            } else {
                System.out.println("Удачного дня!");
                break;
            }
        } while (true);
    }

    public static void fillingListOfName() {
        try (Scanner scanner = new Scanner(new File("dict.txt"))) {
            while (scanner.hasNextLine()) {
                listOfWords.add(scanner.nextLine().toLowerCase());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void setSecretWord() {
        secretWord = null;
        int random_number = getRandomValue();
        while(secretWord == null) {
            if (isCorrectWord(listOfWords.get(random_number))) {
                secretWord = listOfWords.get(random_number);
            } else {
                random_number = getRandomValue();
            }
        }
    }

    public static boolean isCorrectWord(String word) {
        return word.length() > 4;
    }

    public static int getRandomValue() {
        Random random = new Random();
        return random.nextInt(listOfWords.size());
    }

    public static void setMaskedWord() {
        for (int i = 0; i < secretWord.length(); i++) {
            maskedWord.append(maskingCharacter);
        }
    }

    public static void drawGallows(int sessionMistakeCnt) {
        String[] gallows = {/*0 ошибок*/
                            "  |‾‾‾|    " + "\n" +
                            "      |    " + "\n" +
                            "      |    " + "\n" +
                            "      |    " + "\n" +
                            "  ____|____",
                            /*1 ошибка*/
                            "  |‾‾‾|    " + "\n" +
                            "  0   |    " + "\n" +
                            "      |    " + "\n" +
                            "      |    " + "\n" +
                            "  ____|____",
                            /*2 ошибки*/
                            "  |‾‾‾|    " + "\n" +
                            "  0   |    " + "\n" +
                            "  |   |    " + "\n" +
                            "      |    " + "\n" +
                            "  ____|____",
                            /*3 ошибки*/
                            "  |‾‾‾|    " + "\n" +
                            " \\0   |    " + "\n" +
                            "  |   |    " + "\n" +
                            "      |    " + "\n" +
                            "  ____|____",
                            /*4 ошибки*/
                            "  |‾‾‾|    " + "\n" +
                            " \\0/  |    " + "\n" +
                            "  |   |    " + "\n" +
                            "      |    " + "\n" +
                            "  ____|____",
                            /*5 ошибок*/
                            "  |‾‾‾|    " + "\n" +
                            " \\0/  |    " + "\n" +
                            "  |   |    " + "\n" +
                            " /    |    " + "\n" +
                            "  ____|____",
                            /*6 ошибок = конец игры*/
                            "  |‾‾‾|    " + "\n" +
                            " \\0/  |    " + "\n" +
                            "  |   |    " + "\n" +
                            " / \\  |    " + "\n" +
                            "  ____|____"
        };
        System.out.println(gallows[sessionMistakeCnt]);
    }

    public static void showGameResult(int sessionMistakeCnt) {
        if (sessionMistakeCnt == MISTAKELIMITNUMBER) {
            System.out.println("Вы проиграли!");
        } else {
            System.out.println("Вы победили!");
        }
    }

    public static void gameLoop() {
        if (listOfWords.isEmpty()) {
            fillingListOfName();
        }
        setSecretWord();
        setMaskedWord();
        int sessionMistakeCnt = 0;
        Set<Character> userWrongLetterSet = new HashSet<>();
        while (sessionMistakeCnt != MISTAKELIMITNUMBER & maskedWord.indexOf(maskingCharacter) != -1) {
            System.out.print("\n");
            System.out.println("Загаданное слово - " + maskedWord);
            System.out.println("Введите букву:");
            char inputLetter = scanner.next().toLowerCase().charAt(0);
            int checkFlg = secretWord.indexOf(inputLetter);
            if (checkFlg == -1) {
                if (!userWrongLetterSet.contains(inputLetter)) {
                    sessionMistakeCnt++;
                    userWrongLetterSet.add(inputLetter);
                }
            } else {
                for (int i = 0; i < secretWord.length(); i++) {
                    if (secretWord.charAt(i) == inputLetter) {
                        maskedWord.setCharAt(i, inputLetter);
                    }
                }
            }
            System.out.println("Количество ошибок: " + sessionMistakeCnt + "; Введенные буквы, отсутствующие в загаданном слове: " + userWrongLetterSet);
            drawGallows(sessionMistakeCnt);
        }
        showGameResult(sessionMistakeCnt);
    }
}