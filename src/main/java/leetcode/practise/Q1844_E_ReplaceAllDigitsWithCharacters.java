package leetcode.practise;

public class Q1844_E_ReplaceAllDigitsWithCharacters {

  public String replaceDigits(String s) { // 1ms, beats 50.75%
    StringBuilder data = new StringBuilder(s);
    for (int i = 1; i < data.length(); i += 2)
      data.setCharAt(i, (char) (data.charAt(i - 1) + data.charAt(i) - '0'));
    return data.toString();
  }

  public static void main(String[] args) {
    Q1844_E_ReplaceAllDigitsWithCharacters q1844EReplaceAllDigitsWithCharacters =
        new Q1844_E_ReplaceAllDigitsWithCharacters();
    System.out.println(q1844EReplaceAllDigitsWithCharacters.replaceDigits("a1c1e1"));
    System.out.println(q1844EReplaceAllDigitsWithCharacters.replaceDigits("a1b2c3d4e"));
  }
}
