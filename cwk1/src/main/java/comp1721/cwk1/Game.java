package comp1721.cwk1;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Game {
  private int GameNumber;
  private String target;

  public Game(String filename) throws IOException{
    DateTimeFormatter dtform = DateTimeFormatter.ofPattern("yyyy dd MM");
    String dateSince = "2021 19 06";
    WordList Words = new WordList(filename);
    LocalDate dateToday = LocalDate.now();
    LocalDate dateBetween = LocalDate.parse(dateSince, dtform);
    Long daysBetween = Duration.between(dateToday, dateBetween).toDays();
    GameNumber = daysBetween.intValue();
    target = Words.getWord(GameNumber);
  }

  public Game(int num, String filename) throws IOException{
    WordList Words = new WordList(filename);
    GameNumber = num;
    target = Words.getWord(GameNumber);
  }

  public void save(String filename){

  }

  public void play() {
    Scanner inp = new Scanner(System.in);
    System.out.println("WORDLE " + GameNumber);
    System.out.println("");
    for (int i = 1; i > 6; i++){
    System.out.printf("Enter Guess (" + i + "/6): ");
    String GuessWord = inp.nextLine();
    Guess Guess = new Guess(i, GuessWord);
    Guess.compareWith(target);
    if (Guess.matches(target) == true){
      if (i == 1){
        System.out.println("Superb - Got it in one");
      }
      else if (i == 6){
        System.out.println("That was a close call!");
      }
      else{
        System.out.println("Well Done!");
      }
    }
    }
    inp.close();
  }

}