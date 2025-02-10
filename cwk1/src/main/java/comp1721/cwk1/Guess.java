package comp1721.cwk1;

import java.util.Scanner;


public class Guess {
  private int GuessNumber;
  private String chosenWord; 
  // Use this to get player input in readFromPlayer()
  private static final Scanner INPUT = new Scanner(System.in);

  public Guess(int num) throws GameException{
    if (num < 1 || num > 6){
      throw new GameException("Invalid Guess Number");}
  }
  
  public Guess(int num, String word){
    if (num < 1 || num > 6){
      throw new GameException("Invalid Guess Number");
    }

    if (!(word.matches("[a-zA-Z]+"))){
      throw new GameException("Invalid Word");
    }
    
  }

  public int GetGuessNumber(){
    return GuessNumber;
  }

  public String GetChosenWord(){
    return chosenWord;
  }

  public void ReadFromPlayer(){
    chosenWord = INPUT.nextLine();
  }

  public String compareWith(String target){
    String finalReturn = "";
    Character charToCheck = ' ';
    for (int i = 0; i < 5; i++){
      charToCheck = chosenWord.charAt(i);
      if (chosenWord.charAt(i) == charToCheck) {
        finalReturn += "\033[30;102m" + charToCheck + "\033[0m";
      }
      else if (target.contains("" + charToCheck)){
        finalReturn += "\033[30;103m" + charToCheck + "\033[0m";
      }
      else {
        finalReturn += "\033[30;107m" + charToCheck + "\033[0m";
      }
    }
    
    return finalReturn;
  }

  public boolean matches(String target){
    if (target == chosenWord){
      return true;
  }
    else {
      return false;
    }
  }

}