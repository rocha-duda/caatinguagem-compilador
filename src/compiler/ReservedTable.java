import java.util.HashMap;

public class ReservedTable {

    private static final HashMap<String, TokenType> reserved = new HashMap<>();

    static {
        // Declarações
        reserved.put("varType", TokenType.VAR_TYPE);
        reserved.put("funcType", TokenType.FUNC_TYPE);
        reserved.put("functionName", TokenType.FUNCTION_NAME);
        reserved.put("paramType", TokenType.PARAM_TYPE);

        // Estrutura
        reserved.put("program", TokenType.PROGRAM);
        reserved.put("programName", TokenType.PROGRAM_NAME);
        reserved.put("declarations", TokenType.DECLARATIONS);
        reserved.put("endDeclaracions", TokenType.END_DECLARACIONS);
        reserved.put("functions", TokenType.FUNCTIONS);
        reserved.put("endFunctions", TokenType.END_FUNCTIONS);
        reserved.put("endProgram", TokenType.END_PROGRAM);
        // Tipos
        reserved.put("real", TokenType.REAL);
        reserved.put("integer", TokenType.INTEGER);
        reserved.put("string", TokenType.STRING);
        reserved.put("boolean", TokenType.BOOLEAN);
        reserved.put("character", TokenType.CHARACTER);
        reserved.put("void", TokenType.VOID);


        // Comandos
        reserved.put("if", TokenType.IF);
        reserved.put("else", TokenType.ELSE);
        reserved.put("endIf", TokenType.END_IF);
        reserved.put("while", TokenType.WHILE);
        reserved.put("endWhile", TokenType.END_WHILE);
        reserved.put("return", TokenType.RETURN);
        reserved.put("break", TokenType.BREAK);
        reserved.put("print", TokenType.PRINT);

        // booleanos
        reserved.put("true", TokenType.TRUE);
        reserved.put("false", TokenType.FALSE);
    }

    public static boolean isReserved(String lexeme) {
        return reserved.containsKey(lexeme);
    }

    public static TokenType getToken(String lexeme) {
        return reserved.get(lexeme);
    }
}
