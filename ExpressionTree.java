import java.util.Stack;
import java.util.ArrayList;

public class ExpressionTree {
  private Node<String> root;

  public ExpressionTree() {
    root = null;
  }

  public void initialization(ArrayList<Token> t) {
    Stack<Node<String>> num = new Stack<Node<String>>();
    Stack<String> op = new Stack<String>();
    Node<String> current = null;

    for (int i = 0; i < t.size(); i++) {
      Token tok = t.get(i);
      String val = tok.value;
      char ch = val.charAt(0);
      switch (ch) {

        case '(':
          op.push(val);
          break;
        case '+':
        case '-':
        case '*':
        case '/':
          boolean unaryMinus = val.equals("-") &&
              (i == 0 ||
                  t.get(i - 1).type == Token.TokenType.OPERATOR ||
                  t.get(i - 1).type == Token.TokenType.LPAREN);
          if (unaryMinus) {
            num.push(new Node<String>("0"));
          }

          while (!op.empty() && !op.peek().equals("(") && lowerPriority(val, op.peek())) {
            Node<String> right = num.pop();
            Node<String> left = num.pop();
            current = new Node<String>(op.pop(), left, right);
            num.push(current);
          }
          op.push(val);
          break;
        case ')':
          while (!op.empty() && !op.peek().equals("(")) {
            Node<String> right = num.pop();
            Node<String> left = num.pop();
            current = new Node<String>(op.pop(), left, right);
            num.push(current);
          }

          if (!op.empty()) {
            op.pop();
          }
          break;
        default:
          current = new Node<String>(val);
          num.push(current);
          break;
      }

    }

    while (!op.empty()) {
      Node<String> right = num.pop();
      Node<String> left = num.pop();
      current = new Node<String>(op.pop(), left, right);
      num.push(current);
    }
    root = num.pop();
  }

  private void traverseTree(Node<String> r, StringBuilder s, int l) {
    if (r == null)
      return;

    traverseTree(r.left, s, l + 1);

    for (int i = 0; i < l; i++)
      s.append("\t");
    s.append(r.data).append("\n");

    traverseTree(r.right, s, l + 1);
  }

  public String toString() {
    if (root == null)
      return "";

    ArrayList<Node<String>> currentLevel = new ArrayList<>();
    currentLevel.add(root);

    int height = height(root);
    StringBuilder s = new StringBuilder();

    for (int level = 0; level < height; level++) {
      ArrayList<Node<String>> nextLevel = new ArrayList<>();

      int slots = (int) Math.pow(2, level);
      int slotWidth = (int) Math.pow(2, height - level) * 2;

      for (Node<String> node : currentLevel) {
        int pad = slotWidth / 2;

        String val = (node == null) ? " " : node.data.toString();

        for (int i = 0; i < pad - 1; i++)
          s.append(" ");
        s.append(val);
        for (int i = 0; i < pad; i++)
          s.append(" ");

        if (node == null) {
          nextLevel.add(null);
          nextLevel.add(null);
        } else {
          nextLevel.add(node.left);
          nextLevel.add(node.right);
        }
      }

      s.append("\n");
      currentLevel = nextLevel;

      boolean allNull = true;
      for (Node<String> n : currentLevel) {
        if (n != null) {
          allNull = false;
          break;
        }
      }
      if (allNull)
        break;
    }

    return s.toString();
  }

  private int height(Node<String> node) {
    if (node == null)
      return 0;
    return 1 + Math.max(height(node.left), height(node.right));
  }

  private boolean lowerPriority(String upper, String lower) {
    if (lower == null)
      return false;

    char hi = upper.charAt(0);
    char lo = lower.charAt(0);

    switch (hi) {
      case '+':
      case '-':
        return lo != '(';

      case '*':
      case '/':
        return lo == '*' || lo == '/';
    }
    return false;
  }

  private double realCal(Node<String> n) {
    if (n.left == null && n.right == null) {
      return Double.parseDouble(n.data);
    }

    double l = realCal(n.left);
    double r = realCal(n.right);

    char op = n.data.charAt(0);

    if (op == '+')
      return l + r;
    if (op == '-')
      return l - r;
    if (op == '*')
      return l * r;
    if (op == '/')
      return l / r;

    return 0;
  }

  public double cal() {
    return realCal(root);
  }

  private static class Node<E> {
    private E data;
    private Node<E> left;
    private Node<E> right;

    private Node(E item) {
      data = item;
      left = null;
      right = null;
    }

    private Node(E item, Node<E> left, Node<E> right) {
      data = item;
      this.left = left;
      this.right = right;
    }
  }
}
