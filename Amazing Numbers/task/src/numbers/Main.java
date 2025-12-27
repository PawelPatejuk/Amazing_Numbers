package numbers;

import java.util.*;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void welcomeMessage() {
        System.out.println("Welcome to Amazing Numbers!\n");
        System.out.println("Supported requests:\n" +
                "- enter a natural number to know its properties;\n" +
                "- enter two natural numbers to obtain the properties of the list:\n" +
                "  * the first parameter represents a starting number;\n" +
                "  * the second parameter shows how many consecutive numbers are to be printed;\n" +
                "- two natural numbers and properties to search for;\n" +
                "- a property preceded by minus must not be present in numbers;\n" +
                "- separate the parameters with one space;\n" +
                "- enter 0 to exit.");
    }

    public static boolean isEven(String numString) {
        return isLastDigit(numString, '0') || isLastDigit(numString, '2') || isLastDigit(numString, '4') || isLastDigit(numString, '6') || isLastDigit(numString, '8');
    }

    public static boolean isOdd(String numString) {
        return isLastDigit(numString, '1') || isLastDigit(numString, '3') || isLastDigit(numString, '5') || isLastDigit(numString, '7') || isLastDigit(numString, '9');
    }

    public static boolean isDividedBy(long num, int divider) {
        return num % divider == 0;
    }

    public static boolean isLastDigit(String num, char digit) {
        return num.charAt(num.length() - 1) == digit;
    }

    public static boolean isBuzz(String numString) {
        long num = Long.parseLong(numString);

        boolean isDividedBySeven = isDividedBy(num, 7);
        boolean isLastDigitSeven = isLastDigit(numString, '7');

        return isDividedBySeven || isLastDigitSeven;
    }

    public static boolean isDuck(String numString) {
        return numString.contains("0");
    }

    public static boolean isPalindromic(String numString) {
        int i = 0;
        int j = numString.length() - 1;
        while (i < j) {
            if (numString.charAt(i) != numString.charAt(j)) {
                return false;
            }

            i++;
            j--;
        }
        return true;
    }

    public static boolean isGapful(String numString) {
        if (numString.length() < 3) {
            return false;
        }
        long numLong = Long.parseLong(numString);
        int divider = Integer.parseInt(
                "" + numString.charAt(0) + numString.charAt(numString.length() - 1)
        );
        return numLong % divider == 0;
    }

    public static boolean isSpy(String numString) {
        long sum = 0;
        long product = 1;
        for (String s: numString.split("")) {
            int current = Integer.parseInt(s);
            sum += current;
            product *= current;
        }
        return sum == product;
    }

    public static boolean isPerfectSquare(String numString) {
        long numLong = Long.parseLong(numString);
        double sqaure = Math.sqrt(numLong);
        return Math.floor(sqaure) == Math.ceil(sqaure);
    }

    public static boolean isSunny(String numString) {
        long numLong = Long.parseLong(numString) + 1;
        return isPerfectSquare(Long.toString(numLong));
    }

    public static boolean isJumping(String numString) {
        if (numString.length() == 1) return true;
        if (numString.length() == 2) return Math.abs(Integer.parseInt(String.valueOf(numString.charAt(0))) - Integer.parseInt(String.valueOf(numString.charAt(1)))) == 1;
        for (int i = 1; i < numString.length(); i++) {
            int prev = Integer.parseInt(String.valueOf(numString.charAt(i - 1)));
            int curr = Integer.parseInt(String.valueOf(numString.charAt(i)));
            if (Math.abs(curr - prev) != 1) {
                return false;
            }
        }
        return true;
    }

    public static boolean isHappy(String numString, String... arr) {
        long sum = 0;
        for (String s : numString.split("")) {
            int curr = Integer.parseInt(s);
            sum += (long) curr * curr;
        }
        if (sum == 1) return true;
        String sumString = Long.toString(sum);
        Set<String> set = new HashSet<>(List.of(arr));
        if (set.contains(sumString)) return false;
        set.add(sumString);
        return isHappy(sumString, set.toArray(new String[0]));
    }

    public static boolean isSad(String numString, String... arr) {
        return !isHappy(numString, arr);
    }

    public static void showPropertiesSingleNumber(String numString) {
        System.out.println("\nProperties of " + numString);
        System.out.println("\tbuzz: " + isBuzz(numString));
        System.out.println("\tduck: " + isDuck(numString));
        System.out.println("\tpalindromic: " + isPalindromic(numString));
        System.out.println("\tgapful: " + isGapful(numString));
        System.out.println("\tspy: " + isSpy(numString));
        System.out.println("\tsquare: " + isPerfectSquare(numString));
        System.out.println("\tsunny: " + isSunny(numString));
        System.out.println("\tjumping: " + isJumping(numString));
        System.out.println("\thappy: " + isHappy(numString));
        System.out.println("\tsad: " + isSad(numString));
        System.out.println("\teven: " + isEven(numString));
        System.out.println("\todd: " + isOdd(numString));
    }

    public static boolean isProperty(String numString, String property) {
        property = property.toLowerCase(Locale.ROOT);
        return switch (property) {
            case "buzz" -> isBuzz(numString);
            case "duck" -> isDuck(numString);
            case "palindromic" -> isPalindromic(numString);
            case "gapful" -> isGapful(numString);
            case "spy" -> isSpy(numString);
            case "square" -> isPerfectSquare(numString);
            case "sunny" -> isSunny(numString);
            case "jumping" -> isJumping(numString);
            case "happy" -> isHappy(numString);
            case "sad" -> isSad(numString);
            case "even" -> isEven(numString);
            case "odd" -> isOdd(numString);
            case "none" -> true;
            default -> false;
        };
    }

    public static boolean isNotProperty(String numString, String property) {
        return !isProperty(numString, property);
    }

    public static void showPropertiesMultipleNumbers(String numString, String occurrence, String[] includedProperties, String[] excludedProperties) {
        long numLong = Long.parseLong(numString);
        int occurrenceInt = Integer.parseInt(occurrence);
        while (occurrenceInt > 0) {
            numString = Long.toString(numLong++);
            boolean flag = false;
            for (String p : includedProperties) {
                if (!isProperty(numString, p)) {
                    flag = true;
                    break;
                }
            }
            if (flag) continue;
            for (String p : excludedProperties) {
                if (!isNotProperty(numString, p.replace("-", ""))) {
                    flag = true;
                    break;
                }
            }
            if (flag) continue;
            System.out.print("\n\t" + numString + " is ");
            if (isBuzz(numString)) System.out.print("buzz, ");
            if (isDuck(numString)) System.out.print("duck, ");
            if (isPalindromic(numString)) System.out.print("palindromic, ");
            if (isGapful(numString)) System.out.print("gapful, ");
            if (isSpy(numString)) System.out.print("spy, ");
            if (isPerfectSquare(numString)) System.out.print("square, ");
            if (isSunny(numString)) System.out.print("sunny, ");
            if (isJumping(numString)) System.out.print("jumping, ");
            if (isHappy(numString)) System.out.print("happy, ");
            if (isSad(numString)) System.out.print("sad, ");
            if (isEven(numString)) System.out.print("even\n");
            if (isOdd(numString)) System.out.print("odd\n");
            occurrenceInt--;
        }
    }

    public static boolean containsMutuallyExclusiveProperties(Set<String> set) {
        String[] good = {"even", "duck", "sunny", "happy"};
        String[] bad = {"odd", "spy", "square", "sad"};

        for (int i = 0; i < good.length; i++) {
            String g = good[i];
            String b = bad[i];
            if (set.contains(g) && set.contains(b)) {
                System.out.println("The request contains mutually exclusive properties: [" + g.toUpperCase() + ", " + b.toUpperCase() + "]\n" +
                        "There are no numbers with these properties.\n");
                return true;
            }
            g = "-" + g;
            b = "-" + b;
            if (set.contains(g) && set.contains(b)) {
                System.out.println("The request contains mutually exclusive properties: [" + g.toUpperCase() + ", " + b.toUpperCase() + "]\n" +
                        "There are no numbers with these properties.\n");
                return true;
            }
        }

        Set<String> propertiesOptions = Set.of("buzz", "duck", "palindromic", "gapful", "spy", "square", "sunny", "jumping","even", "odd");
        for (String p : propertiesOptions) {
            if (set.contains(p) && set.contains("-" + p)) {
                System.out.println("The request contains mutually exclusive properties: [" + p.toUpperCase() + ", -" + p.toUpperCase() + "]\n" +
                        "There are no numbers with these properties.\n");
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        welcomeMessage();

        for (;;) {
            System.out.print("\nEnter a request: > 0: ");
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                welcomeMessage();
                continue;
            };

            String[] arr = line.split(" ");
            String num = arr[0];

            if (num.equals("0")) {
                System.out.println("\nGoodbye!\n");
                return;
            }

            if (!num.matches("\\d+")) {
                System.out.println("\nThe first parameter should be a natural number or zero.");
                continue;
            }

            if (arr.length == 1) {
                showPropertiesSingleNumber(num);
                continue;
            }

            String occurrence = arr[1];

            if (!occurrence.matches("[1-9]\\d*")) {
                System.out.println("\nThe second parameter should be a natural number.");
                continue;
            }

            if (arr.length == 2) {
                showPropertiesMultipleNumbers(num, occurrence, new String[0], new String[0]);
                continue;
            }

            Set<String> propertiesOptions = Set.of("buzz", "duck", "palindromic", "gapful", "spy", "square", "sunny", "jumping", "happy", "sad", "even", "odd");

            Set<String> propertiesSet = new HashSet<>(Set.of());
            for (int i = 2; i < arr.length; i++) {
                propertiesSet.add(arr[i].toLowerCase());
            }


            Set<String> propertiesIncludedSet = new HashSet<>();
            Set<String> propertiesExcludedSet = new HashSet<>();
            for (String p : propertiesSet) {
                if (p.startsWith("-")) {
                    propertiesExcludedSet.add(p.toLowerCase());
                } else {
                    propertiesIncludedSet.add(p.toLowerCase());
                }
            }

            boolean flag = false;
            for (String p : propertiesSet) {
                if (!propertiesOptions.contains(p.replace("-", "").toLowerCase())) {
                    System.out.println("\nThe property [" + p.toUpperCase() + "] is wrong.\n" +
                            "Available properties: [BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, SQUARE, SUNNY, JUMPING, HAPPY, SAD, EVEN, ODD]");
                    flag = true;
                    break;
                }
            }
            if (flag) continue;

            flag = containsMutuallyExclusiveProperties(propertiesSet);

            if (!flag) showPropertiesMultipleNumbers(num, occurrence, propertiesIncludedSet.toArray(new String[0]), propertiesExcludedSet.toArray(new String[0]));
        }
    }
}
