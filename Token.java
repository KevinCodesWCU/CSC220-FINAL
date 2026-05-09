public class Token {
  enum TokenType {
    LPAREN,
    RPAREN,
    NUMBER,
    OPERATOR
  }

  TokenType type;
  String value;

  public Token(TokenType type, String value) {
    this.type = type;
    this.value = value;
  }

  public String toString() {
    return value;

  }
}
