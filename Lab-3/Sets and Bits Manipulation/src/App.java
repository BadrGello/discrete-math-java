import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void clearConsole() {
        System.out.print("\u001b[H\u001b[2J");
        System.out.flush();
    }

    public static void main(String[] args) throws Exception {
        ArrayList<String> universe = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {
            System.out.println("Enter the universe set as a list of words separated by commas ( a, b, c ):");
            input = scanner.nextLine();
            if (!input.isBlank()) break;
            clearConsole();
            System.out.println("Input cannot be empty. Please try again.");
        }
        universe = new ArrayList<String>(Arrays.stream(input.split(",")).map(String::trim).filter(string -> !string.isEmpty()).toList());
        for (int j = 0; j < universe.size(); ++j) {
            universe.set(j, universe.get(j).replaceAll("\\s", ""));
        }
        clearConsole();
        Set sets = new Set(universe);
        int numberOfSets;
        while (true) {
            System.out.println("Universe: " + sets.getUniverse());
            System.out.println("Enter the number of sets: ");
            try {
                numberOfSets = scanner.nextInt();
                scanner.nextLine();
            }
            catch (Exception exception) {
                scanner.nextLine();
                clearConsole();
                System.out.println("Enter a valid number!");
                continue;
            }
            if (numberOfSets > 0) break;
            clearConsole();
            System.out.println("Enter a number that's > 0 !");
        }
        clearConsole();
        for (int i = 1; i <= numberOfSets; ++i) {
            System.out.println("Universe: " + sets.getUniverse());
            System.out.println("Enter elements of set " + i + " separated by commas: ");
            String line = scanner.nextLine();
            ArrayList<String> elements = new ArrayList<>();
            if (line.isBlank()) {
                clearConsole();
                System.out.println("Input cannot be empty. Please try again.");
                --i;
                continue;
            }
            elements = new ArrayList<String>(Arrays.stream(line.split(",")).map(String::trim).filter(string -> !string.isEmpty()).toList());
            boolean notInUniverse = false;
            for (int j = 0; j < elements.size(); ++j) {
                elements.set(j, elements.get(j).replaceAll("\\s", ""));
                if (universe.indexOf(elements.get(j)) != -1) continue;
                clearConsole();
                System.out.println("Enter elements that exist in the universe");
                --i;
                notInUniverse = true;
                break;
            }
            if (notInUniverse) continue;
            clearConsole();
            System.out.println(elements);
            for (int j = 0; j < elements.size(); ++j) {
                sets.addToSet("" + i, elements.get(j));
            }
        }
        clearConsole();
        String lastResult = "";
        menu: while (true) {
            String choice;
            int first = 0;
            int second = 0;
            System.out.println("Enter the number of operation");
            System.out.println("0. Quit Program");
            System.out.println("1. Union of two sets");
            System.out.println("2. Intersection of two sets");
            System.out.println("3. Complement of a set");
            System.out.println("4. Difference between two sets");
            System.out.println("5. Cardinality of a set");
            System.out.println("6. Print a set");
            System.out.println("Last Result: " + lastResult);
            String menuChoice = scanner.nextLine().trim();
            int operation = 0;
            switch (menuChoice) {
                case "0": 
                case "0.": {
                    operation = 0;
                    break;
                }
                case "1": 
                case "1.": {
                    operation = 1;
                    break;
                }
                case "2": 
                case "2.": {
                    operation = 2;
                    break;
                }
                case "3": 
                case "3.": {
                    operation = 3;
                    break;
                }
                case "4": 
                case "4.": {
                    operation = 4;
                    break;
                }
                case "5": 
                case "5.": {
                    operation = 5;
                    break;
                }
                case "6": 
                case "6.": {
                    operation = 6;
                    break;
                }
                default: {
                    clearConsole();
                    System.out.println("Enter a valid number!");
                    continue menu;
                }
            }
            clearConsole();
            if (operation == 0) break;
            if (operation == 1 || operation == 2 || operation == 4) {
                if (numberOfSets == 1) {
                    clearConsole();
                    System.out.println("There's only 1 set!");
                    continue;
                }
                while (true) {
                    System.out.println("Choose the 2 sets separated by a comma (ex: 1, 3): ");
                    for (int i = 1; i <= numberOfSets; ++i) {
                        System.out.println(i + ". " + sets.getSetFromString("" + i));
                    }
                    choice = scanner.nextLine().trim();
                    String[] parts = choice.split(",");
                    if (parts.length != 2) {
                        clearConsole();
                        System.out.println("Invalid Input!");
                    }
                    try {
                        first = Integer.parseInt(parts[0].trim());
                        second = Integer.parseInt(parts[1].trim());
                    }
                    catch (Exception exception) {
                        clearConsole();
                        System.out.println("Invalid Input!");
                    }
                    if (first > 0 && first <= numberOfSets && second > 0 && second <= numberOfSets) break;
                    clearConsole();
                    System.out.println("Invalid Input!");
                }
                switch (operation) {
                    case 1: {
                        lastResult = "Union Answer: " + sets.union("" + first, "" + second);
                        break;
                    }
                    case 2: {
                        lastResult = "Intersection Answer: " + sets.intersection("" + first, "" + second);
                        break;
                    }
                    case 4: {
                        lastResult = "Difference Answer: " + sets.difference("" + first, "" + second);
                        break;
                    }
                    default: {
                        System.out.println("You shouldn't be here???");
                    }
                }
                clearConsole();
                continue;
            }
            while (true) {
                System.out.println("Choose a set (ex: 1 ): ");
                if (operation == 6) {
                    System.out.println("0. (Universe) " + sets.getUniverse());
                }
                for (int i = 1; i <= numberOfSets; ++i) {
                    System.out.println(i + ". " + sets.getSetFromString("" + i));
                }
                choice = scanner.nextLine().trim();
                try {
                    first = Integer.parseInt(choice);
                }
                catch (Exception exception) {
                    clearConsole();
                    System.out.println("Invalid Input!");
                }
                if (first > 0 && first <= numberOfSets || operation == 6 && first >= 0 && first <= numberOfSets) break;
                clearConsole();
                System.out.println("Invalid Input!");
            }
            switch (operation) {
                case 3: {
                    lastResult = "Complement Answer: " + sets.complement("" + first);
                    break;
                }
                case 5: {
                    lastResult = "Cardinality Answer: " + sets.cardinality("" + first);
                    break;
                }
                case 6: {
                    if (first == 0) {
                        lastResult = "Print Answer: " + sets.getUniverse();
                        break;
                    }
                    lastResult = "Print Answer: " + sets.getSetFromString("" + first);
                    break;
                }
                default: {
                    System.out.println("You shouldn't be here???");
                }
            }
            clearConsole();
        }
        scanner.close();
    }
}
