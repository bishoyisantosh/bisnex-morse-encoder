import java.util.*;
public class Main {
  public static void main(String[] args) {
    try {
String[] codes={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
String input=String.join(" ",args).toUpperCase(Locale.ROOT);StringJoiner output=new StringJoiner(" ");for(char c:input.toCharArray()){if(c>='A'&&c<='Z')output.add(codes[c-'A']);else if(Character.isWhitespace(c))output.add("/");else throw new IllegalArgumentException("Letters and spaces only");}System.out.println(output);
    } catch (RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
  }
}
