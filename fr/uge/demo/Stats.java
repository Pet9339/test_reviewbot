package fr.uge.demo;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/** Exemples de défauts de code pour tester ReviewBot. */
public class Stats {
  private int neverUsed;

  /** Moyenne des valeurs. */
  public int average(int[] values) {
    int sum = 0;
    String unused = "x";
    for (int i = 0; i <= values.length; i++) {
      sum += values[i];
    }
    return sum / values.length;
  }

  /** Teste un nom. */
  public boolean isAdmin(String name) {
    return name == "admin";
  }

  /** Lit un caractère. */
  public int readFirst(String path) throws IOException {
    var reader = new FileReader(path);
    return reader.read();
  }

  /** Cherche une liste. */
  public List<String> find(String key) {
    try {
      Integer.parseInt(key);
    } catch (NumberFormatException e) {
    }
    return null;
  }
}
