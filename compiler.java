import java.util.ArrayList;
import java.util.Scanner;

public class compiler {
  private static int p = 0;
  private static String errorMessage = "";

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Equation: ");
    String eq = scanner.nextLine();
    System.out.println();

    ArrayList<Token> finalEq = new ArrayList<>();

    for (int i = 0; i < eq.length(); i++) {
      char symbol = eq.charAt(i);

      if (Character.isDigit(symbol)) {
        String curr_num = "";
        int j = i;

        while (j < eq.length() && Character.isDigit(eq.charAt(j))) {
          curr_num += eq.charAt(j);
          j++;
        }

        finalEq.add(new Token(Token.TokenType.NUMBER, curr_num));
        i = j - 1;
      }

      if (symbol == '+' || symbol == '-' || symbol == '*' || symbol == '/') {
        finalEq.add(new Token(Token.TokenType.OPERATOR, "" + symbol));
      }

      if (symbol == '(') {
        finalEq.add(new Token(Token.TokenType.LPAREN, "" + symbol));
      }

      if (symbol == ')') {
        finalEq.add(new Token(Token.TokenType.RPAREN, "" + symbol));
      }
    }

    boolean valid = e(finalEq);

    if (valid && p < finalEq.size()) {
      Token leftover = finalEq.get(p);
      errorMessage = "Unexpected token '" + leftover.value + "' at position " + p;
      valid = false;
    }

    if (valid) {
      ExpressionTree finalTree = new ExpressionTree();
      finalTree.initialization(finalEq);

      int finaleval = (int) finalTree.cal();

      System.out.println("Tokens:" + finalEq);
      System.out.println(finalTree);
      System.out.println("Evaluation Result: " + finaleval);
    } else {
      System.out.println(errorMessage);
    }

    scanner.close();
  }

  public static boolean e(ArrayList<Token> t) {
    if (!t(t)) {
      return false;
    }

    while (p < t.size()) {
      Token current = t.get(p);

      if (current.value.equals("+") || current.value.equals("-")) {
        int op = p;
        p++;

        if (!t(t)) {
          if (errorMessage.equals("") || errorMessage.startsWith("Unexpected token")) {
            errorMessage = "Invalid operator usage near position " + op;
          }
          return false;
        }

      } else {
        break;
      }
    }
    return true;
  }

  public static boolean t(ArrayList<Token> t) {
    if (!f(t)) {
      if (errorMessage.equals("")) {
        errorMessage = "Expected number or '(' at position " + p;
      }
      return false;
    }

    while (p < t.size()) {
      Token current = t.get(p);

      if (current.value.equals("*") || current.value.equals("/")) {
        int opPos = p;
        p++;

        if (!f(t)) {
          if (errorMessage.equals("") || errorMessage.startsWith("Unexpected token")) {
            errorMessage = "Invalid operator usage near position " + opPos;
          }
          return false;
        }

      } else if (current.type == Token.TokenType.LPAREN) {
        if (!f(t)) {
          errorMessage = "Invalid implicit multiplication near position " + p;
          return false;
        }

      } else {
        break;
      }
    }
    return true;
  }

  public static boolean f(ArrayList<Token> t) {
    if (p >= t.size()) {
      errorMessage = "Expected number or '(' at position " + p;
      return false;
    }

    Token current = t.get(p);

    if (current.type == Token.TokenType.NUMBER) {
      p++;
      return true;
    }

    if (current.type == Token.TokenType.OPERATOR && current.value.equals("-")) {
      int ep = p;
      p++;

      if (!f(t)) {
        errorMessage = "Invalid operator usage near position " + ep;
        return false;
      }

      return true;
    }

    if (current.type == Token.TokenType.LPAREN) {
      int op = p;
      p++;

      if (p < t.size() && t.get(p).type == Token.TokenType.RPAREN) {
        errorMessage = "Empty parentheses at position " + op;
        return false;
      }

      if (!e(t)) {
        return false;
      }

      if (p >= t.size()) {
        errorMessage = "Expected ')' at position " + p;
        return false;
      }

      current = t.get(p);

      if (current.type != Token.TokenType.RPAREN) {
        errorMessage = "Expected ')' at position " + p;
        return false;
      }

      if (current.type == Token.TokenType.RPAREN) {
        p++;
        return true;
      }
    }
    errorMessage = "Unexpected token '" + current.value + "' at position " + p;
    return false;
  }

}
