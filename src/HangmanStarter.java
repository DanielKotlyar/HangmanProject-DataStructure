import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Paths;
public class HangmanStarter{

    public HashMap<String, ArrayList<String>> level = new HashMap<>();
    private String secretWord;
    public char[] currentBlanks;

    // use our hashmap put to add a key (level) and the value (arraylist)
    public HangmanStarter(){
        level.put("easy", new ArrayList<>());
        level.put("medium", new ArrayList<>());
        level.put("difficult", new ArrayList<>());
    }

    // calls the addWords method which is passed the file name and the value
    // which is the arraylist for the level chosen using get
    public void wordLoader(){
       addWords("src/resources/easy.txt", level.get("easy"));
       addWords("src/resources/medium.txt", level.get("medium"));
       addWords("src/resources/difficult.txt", level.get("difficult"));
    }
    //side note for me: if you need to find the path for a file write where its located not just the name

    // most efficient way to add lines from a file to a list
    // takes the list and says list.addAll(Files.readAllLines(Paths.get(name)))
    // this adds all lines from the file using the File class method readAllLines
    // and Paths.get(name) which finds the name of the file
    public void addWords(String file, ArrayList<String> targetList){
        try{
          targetList.addAll(Files.readAllLines(Paths.get(file)));
        }
        catch(Exception e){
            System.out.println("Invalid file, could not load " + file);
        }
    }

    // takes the array list and uses a random index which then is used to get the word
    public String getRandomWord(ArrayList<String> list){
        if(list == null || list.isEmpty()){
            return null;
        }
        Random randword = new Random();
        int index = randword.nextInt(list.size());
        secretWord = list.get(index);
        return secretWord;
    }

    // prints the array of characters as a string spaced
    public String displayBlanks(){
        String blanks = "";
        for(int i = 0;i < currentBlanks.length;i++){
            blanks += currentBlanks[i] + " ";
        }
        return blanks.trim();
    }

    public void init(String word){ // set up array with all blanks by length of word
        secretWord = word;
        currentBlanks = new char[word.length()];
        for(int i = 0; i < word.length(); i++){
            currentBlanks[i] = '_';
        }
    }

// checks if your word has the letter at a specific index and returns the array with the indexes as the letter
    public char[] checkAndFill(char letter){

        for(int i = 0; i < secretWord.length(); i++){
            if(secretWord.charAt(i) == letter){
                currentBlanks[i] = letter;
            }
        }
        return currentBlanks;
    }
// checks if arraylist has the letter, if yes return true, if not its false ad main adds the letter
    public boolean wasLetterGuessed(char letter, ArrayList<Character> list){
        if(list.contains(letter)){
            return true;
            }
        return false;
    }

    public void printHangman(int strikes){
        String file = "";
        switch(strikes) {
            case 6:
                file = "src/resources/Standard.txt";
                break;
            case 5:
                file = "src/resources/Head.txt";
                break;
            case 4:
                file = "src/resources/Body.txt";
                break;
            case 3:
                file = "src/resources/LeftArm.txt";
                break;
            case 2:
                file = "src/resources/RightArm.txt";
                break;
            case 1:
                file = "src/resources/LeftLeg.txt";
                break;
            case 0:
                file = "src/resources/RightLeg.txt";
                break;
        }
        try {
            for (String line : Files.readAllLines(Paths.get(file))){
                System.out.println(line);
            }
        }
        catch(Exception e){
            System.out.println("File not found");
        }

    }

}

/*public ArrayList<String> easyWordList = new ArrayList<>();
    public ArrayList<String> mediumWordList = new ArrayList<>();
    public ArrayList<String> difficultWordList = new ArrayList<>();

     */
/*
        easyWordList.add("computer");
        easyWordList.add("phone");
        easyWordList.add("architecture");
        easyWordList.add("technology");

        mediumWordList.add("protocol");
        mediumWordList.add("wireless");
        mediumWordList.add("encryption");
        mediumWordList.add("program");

        difficultWordList.add("hypervisorhost");
        difficultWordList.add("computationalism");
        difficultWordList.add("technologization");*/