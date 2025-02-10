package comp1721.cwk1;

import java.util.List;
import java.io.IOException;
import java.nio.file.*;

public class WordList {
  private List<String> Words;

  public WordList(String filename) throws IOException {
    Path path = Paths.get(filename);
      Words = Files.readAllLines(path);
  }

  public int size() {
    return Words.size();
    }

  public String getWord(int n) {
    return Words.get(n);
    }
}