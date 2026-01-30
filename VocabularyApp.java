import java.io.*;
import java.util.*;

public class VocabularyApp {

    static final String FILE_Name = "vocab_data.txt";
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Welcome to the IELTS Vocabulary App   ");
        System.out.println("   Learn, Review, and Quiz Yourself!     ");
        System.out.println("=========================================");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Display all avaliable words.");
            System.out.println("2. Add a new word.");
            System.out.println("3. Search for a word!");
            System.out.println("4. Take an interactive quiz");
            System.out.println("5. Exit");

            System.out.println("Enter your choice (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    displayWords();
                    break;
                case "2":
                    addWord();
                    break;
                case "3":
                    searchWord();
                    break;
                case "4":
                    quizMode();
                    break;
                case "5":
                    System.out.println("Thank you for using the IELTS Vocabulary App. Keep practicing and Good Luck!");
                    return;
                default:
                    System.out.println("Oops! Invalid Choice. Please enter a number between 1 and 5.");
            }
        }
    }

    // Displaying all words
    public static void displayWords() {
        System.out.println("\nHere are the words currently avaliable in your vocabulary list:\n ");

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_Name))) {
            String line;
            int count = 1;
            while ((line = br.readLine()) != null) {
                if (!line.contains(":")) {
                    continue;
                }

                String[] parts = line.split(":", 2);
                System.out.println(count + ". " + parts[0].trim() + " : " + parts[1].trim());
                count++;
            }
        } catch (IOException e) {
            System.out.println("Error reading the vocabulary File. Make sure 'vocab_data.txt' exists.");
        }
    }

    // Adding New Words
    public static void addWord() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_Name, true))) {
            System.out.println("Enter the word you want to add: ");
            String word = scanner.nextLine().trim();

            System.out.println("Enter the definition: ");
            String definition = scanner.nextLine().trim();
            bw.write(word + ":" + definition);
            bw.newLine();

            System.out.println("Awesome! '" + word + "' has been added successfully.  \nKeep Going!");
        } catch (IOException e) {
            System.out.println("Error writing to the vocabulary file.");
        }
    }

    // Searching Word
    public static void searchWord() {
        while (true) {
            System.out.println("Enter the word you want to search (or type 'exit' to return to the menu): ");
            String searchTerm = scanner.nextLine().trim();

            if (searchTerm.equalsIgnoreCase("exit")) {
                System.out.println("Returning to main menu....");
                break;
            }

            boolean found = false;

            try (BufferedReader br = new BufferedReader(new FileReader(FILE_Name))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(":", 2);
                    if (parts[0].equalsIgnoreCase(searchTerm)) {
                        System.out.println("Found it!" + parts[0].trim() + " : " + parts[1].trim());
                        found = true;
                        break;
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading the file.");
            }

            if (!found) {
                System.out.println("The word '" + searchTerm + "' was not found. Try adding it first!");
            }
        }
    }

    // Quiz mode
    public static void quizMode() {
        List<String> vocabList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_Name))) {
            String line;
            while ((line = br.readLine()) != null) {
                vocabList.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading vocabulary file.");
            return;
        }
        int totalQuestions = vocabList.size();
        if (totalQuestions == 0) {
            System.out.println("Your vocabualry list is empty. Please add words first!");
            return;
        }

        System.out.println("\nThere are " + totalQuestions + " words in your vocabulary list.");
        System.out.println("How many questions would you like to try? ");
        int numQuestions = Integer.parseInt(scanner.nextLine());

        if (numQuestions < 1 || numQuestions > totalQuestions) {
            System.out.println("Invalid number of questions. Returing to main menu.");
            return;
        }

        Collections.shuffle(vocabList);
        int score = 0;
        int maxAttempts = 3;

        System.out.println("\nGreat! Let's start the quiz. You have " + maxAttempts + " attempts for each word.\n");

        for(int i = 0; i < numQuestions; i++) {
            String[] parts = vocabList.get(i).split(":", 2);
            String word = parts[0];
            String definition = parts[1];

            System.out.println("Definition: " + definition);

            boolean correct = false;

            for (int attempts = 1; attempts <= maxAttempts; attempts++) {
                System.out.println("Attempt " + attempts + "/" + maxAttempts + " - Your Answer: ");

                String answer = scanner.nextLine().trim();
                if (answer.equalsIgnoreCase(word)) {
                    System.out.println("Correct!");
                    score++;
                    correct = true;
                    break;
                } else {
                    if (attempts < maxAttempts) {
                        System.out.println("Not quite. Try Again!");
                    } else {
                        System.out.println("Oops! The correct answer is: " + word + "\n");
                    }
                }
            }
        }

        System.out.println("Quiz Finished! Your final score is" + score + "/" + numQuestions + ". Keep Practicing!");
    }
}