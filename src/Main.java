public static void main(String[]args) {
    Scanner sc = new Scanner(System.in);
    while (true) {
        HangmanStarter game = new HangmanStarter();
        game.wordLoader();


        System.out.println("Welcome to Hangman!, \nwhat type of difficulty would you like?");
        System.out.println("easy\nmedium\ndifficult");
        String in = sc.next().toLowerCase();
        String word;

        if (in.equals("easy")) {
            word = game.getRandomWord(game.level.get("easy"));
        } else if (in.equals("medium")) {
            word = game.getRandomWord(game.level.get("medium"));
        } else {
            word = game.getRandomWord(game.level.get("difficult"));
        }
        game.init(word);
        System.out.println(game.displayBlanks());
        System.out.println("\nYour word has " + word.length() + " letters");

        int strikes = 6;
        int tries = 0;
        String current = "";
        char[] currentBlanks;
        ArrayList<Character> guessedLetters = new ArrayList<>();
        boolean contained;
        char letter;

        while (strikes > 0 && !current.equals(word)) {
            tries++;
            while (true) {
                System.out.println("Please guess a letter: ");
                letter = sc.next().toLowerCase().charAt(0);
                contained = game.wasLetterGuessed(letter, guessedLetters);
                if (contained) {
                    System.out.println("Letter was already guessed, please say another letter");
                } else {
                    guessedLetters.add(letter);
                    break;
                }
            }
            char[] before = game.currentBlanks.clone(); // clone the previous
            current = ""; // reinitialize current each time
            currentBlanks = game.checkAndFill(letter); // returns array of the current placement of blanks and letters
            for (int i = 0; i < currentBlanks.length; i++) {
                current += currentBlanks[i]; // make current a string that holds the values of the array
            }
            System.out.println("Current word: " + game.displayBlanks());
            if (current.equals(word)) {
                System.out.println("You guessed the word correctly. It took " + tries + " tries");
                break;
            }
            if (Arrays.equals(before, currentBlanks)) { // if before and current array match nothing changed
                strikes--;
                game.printHangman(strikes);
                System.out.println("Not correct! You have " + strikes + " chances left");
            } else {
                System.out.println("Nice You have " + strikes + " chances left");
            }

        }
        if (!current.equals(word)) {
            System.out.println("Nice try. the word was " + word);
        }

        System.out.println("Do you want to play again?(yes/no)");
        String playAgain = sc.next().toLowerCase();
        if(!playAgain.startsWith("y")){
            System.out.println("Thanks for playing");
            break;
        }

    }
    sc.close();
}
