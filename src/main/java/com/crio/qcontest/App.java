package com.crio.qcontest;

import com.crio.qcontest.commands.*;
import com.crio.qcontest.repositories.*;
import com.crio.qcontest.services.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class App {

    private Map<String, ICommand> commands = new HashMap<>();

    public App() {

        IUserRepository userRepo = new UserRepository();
        IQuestionRepository questionRepo = new QuestionRepository();
        IContestRepository contestRepo = new ContestRepository();
        IContestantRepository contestantRepo = new ContestantRepository();

        UserService userService = new UserService(userRepo);
        QuestionService questionService = new QuestionService(questionRepo);
        ContestService contestService =
                new ContestService(contestantRepo, contestRepo, questionRepo, userRepo);

        commands.put("CREATE_USER", new CreateUserCommand(userService));
        commands.put("CREATE_QUESTION", new CreateQuestionCommand(questionService));
        commands.put("LIST_QUESTIONS", new ListQuestionsCommand(questionService));
        commands.put("CREATE_CONTEST", new CreateContestCommand(contestService));
        commands.put("LIST_CONTESTS", new ListContestsCommand(contestService));
        commands.put("LEADERBOARD", new LeaderBoardCommand(userService));
    }

    // ✅ ENTRY POINT (THIS FIXES "NOT RUNNABLE" ISSUE)
//    public static void main(String[] args) {
//
//        App app = new App();
//
//        // Case 1: Read input from file
//        if (args.length == 1) {
//            try {
//                List<String> lines = Files.readAllLines(Paths.get(args[0]));
//                app.run(lines);
//            } catch (IOException e) {
//                System.out.println("ERROR: Unable to read input file");
//            }
//            return;
//        }
//
//        // Case 2: Manual input (for quick testing)
//        List<String> input = new ArrayList<>();
//        input.add("CREATE_USER,Ayush");
//        input.add("CREATE_QUESTION,Two Sum,LOW");
//        input.add("CREATE_CONTEST,Weekly Contest,LOW,1,1");
//        input.add("LIST_CONTESTS,LOW");
//        input.add("LEADERBOARD,DESC");
//
//        app.run(input);
//    }

    public static void main(String[] args) {

        App app = new App();

        // ---------- FILE INPUT MODE ----------
        if (args.length == 1) {
            try {
                List<String> lines = Files.readAllLines(Paths.get(args[0]));
                app.run(lines);
            } catch (IOException e) {
                System.out.println("ERROR: Unable to read input file");
            }
            return;
        }

        // ---------- INTERACTIVE CLI MODE ----------
        Scanner scanner = new Scanner(System.in);
        List<String> input = new ArrayList<>();

        System.out.println("QContest started. Type commands or EXIT to quit.");

        while (true) {
            String line = scanner.nextLine();

            if (line.equalsIgnoreCase("EXIT")) {
                break;
            }

            input.add(line);
        }

        app.run(input);
    }


    public void run(List<String> input) {
        for (String line : input) {
            try {
                if (line == null || line.trim().isEmpty()) continue;

                List<String> tokens = Arrays.asList(line.split(","));
                ICommand command = commands.get(tokens.get(0));

                if (command == null)
                    throw new RuntimeException("INVALID_COMMAND");

                command.invoke(tokens);

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
