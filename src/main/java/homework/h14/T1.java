package homework.h14;

public class T1 {
  public String removeDuplicates(String s) {
    StringBuilder result = new StringBuilder();

    for (int i = 0; i < s.length(); i++) {
      char current = s.charAt(i);
      int length = result.length();

      if (length > 0 && result.charAt(length - 1) == current) {
        result.deleteCharAt(length - 1);
      } else {
        result.append(current);
      }
    }

    return result.toString();
  }
}
