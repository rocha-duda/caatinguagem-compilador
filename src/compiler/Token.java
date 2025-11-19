public class Token {

    private final int line;
    private final String lexeme;
    private final TokenType type;
    private final int column;

    public Token(TokenType type, String lexeme, int line, int column) {
        this.column = column;
        this.lexeme = lexeme;
        this.line = line;
        this.type = type;
       
    }

      public int getColumn() {
        return column;
    }
    public int getLine() {
        return line;
    }
public String getLexeme() {
        return lexeme;
    }
 
 public TokenType getType() {
        return type;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Token{type=%s, lexeme='%s', line=%d, column=%d}",
            type, lexeme, line, column
        );
    }
}
