import model.Question;
import model.QuizResult;
import service.QuizService;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        QuizService service = new QuizService();

        System.out.println("===== QUIZ APPLICATION =====");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        List<String> categoryList = new ArrayList<>(service.getCategories());

        System.out.println("\nCategories:");
        for (int i = 0; i < categoryList.size(); i++) {
            System.out.println((i + 1) + ". " + categoryList.get(i));
        }

        System.out.print("\nChoose category : ");
        int catChoice = sc.nextInt();
        sc.nextLine(); // buffer clear

        String category = categoryList.get(catChoice - 1);

        System.out.println("\nDifficulties:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        System.out.print("Choose difficulty: ");
        int diffChoice = sc.nextInt();
        sc.nextLine(); // buffer clear

        String difficulty = "";

        switch(diffChoice) {
            case 1: difficulty = "Easy"; break;
            case 2: difficulty = "Medium"; break;
            case 3: difficulty = "Hard"; break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        List<Question> quiz = service.getQuestions(category, difficulty);

        if (quiz.isEmpty()) {
            System.out.println("No questions found!");
            return;
        }

        List<Integer> answers = new ArrayList<>();

        long start = System.currentTimeMillis();
  
        for (int i = 0; i < quiz.size(); i++) {

            Question q = quiz.get(i);

            System.out.println("\nQ" + (i + 1) + ": " + q.getText());

            for (int j = 0; j < q.getOptions().size(); j++)
                System.out.println((j + 1) + ". " + q.getOptions().get(j));

            System.out.print("Answer: ");
            answers.add(sc.nextInt());
        }

        long end = System.currentTimeMillis();
        int timeTaken = (int)((end - start)/1000);

        int score = service.calculateScore(answers, quiz);

        QuizResult result = new QuizResult(name,email,score,quiz.size(),category,difficulty,timeTaken);

        service.saveResult(result);

        System.out.println("\n===== RESULT =====");
        System.out.println("Score: " + score + "/" + quiz.size());
        System.out.println("Percentage: " + result.getPercentage() + "%");
        System.out.println("Time: " + timeTaken + " sec");

        if(result.getPercentage() >= 40)
            System.out.println("PASSED 🎉");
        else
            System.out.println("FAILED 📚");

        service.showLeaderboard();

        sc.close();
    }
}