public enum TokenType {

    // PALAVRAS-CHAVE
    PROGRAM,            // 'program'
    PROGRAM_NAME,       // 'programName'
    DECLARATIONS,       // 'declarations'
    END_DECLARACIONS,   // 'endDeclaracions'
    FUNCTIONS,          // 'functions'
    END_FUNCTIONS,      // 'endFunctions'
    END_PROGRAM,        // 'endProgram'
    

    // TIPOS
    REAL,
    INTEGER,
    STRING,
    BOOLEAN,
    CHARACTER,
    VOID,


    // DECLARAÇÕES
    VAR_TYPE,           // 'varType'
    FUNC_TYPE,          // 'funcType'
    FUNCTION_NAME,      // 'functionName'
    PARAM_TYPE,         // 'paramType'


    // CONSTANTES BOOLEANAS
    TRUE,
    FALSE,
    
    // COMANDOS
    IF,
    ELSE,
    END_IF,
    WHILE,
    END_WHILE,
    RETURN,
    BREAK,
    PRINT,


    // OPERADORES ARITMÉTICOS
    PLUS,       // +
    MINUS,      // -
    MULT,       // *
    DIV,        // /
    MOD,        // %

    
    // OPERADORES RELACIONAIS
    LTE,        // <=
    LT,         // <
    GT,         // >
    GTE,        // >=
    EQ,         // ==
    NEQ,        // !=
    DIF,        // #


    // SÍMBOLOS
    ASSIGN,     // :=
    COLON,      // :
    SEMICOLON,  // ;
    COMMA,      // ,
    LPAR,       // (
    RPAR,       // )
    LBRACE,     // {
    RBRACE,     // }
    LBRACK,     // [
    RBRACK,     // ]

    
    // IDENTIFICADORES E CONSTANTES
    VARIABLE,       // 'variable'
    IDENTIFIER,     // nome criado pelo usuário
    INT_CONST,      
    REAL_CONST,
    STRING_CONST,
    CHAR_CONST,

    // OUTROS
    EOF,
    UNKNOWN
}
