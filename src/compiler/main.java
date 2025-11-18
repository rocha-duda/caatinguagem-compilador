package compiler;

import compiler.io.SourceReader;
import compiler.lexical.Lexer;
import compiler.symbols.ReservedTable;
import compiler.symbols.SymbolTable;
import compiler.io.LexReport;
import compiler.io.SymbolReport;

public class Main {

    public static void main(String[] args) {
     
        String baseName = askFileName();
        
        SourceReader reader = new SourceReader(baseName + ".252");
        
        ReservedTable reserved = new ReservedTable();
        SymbolTable symbols = new SymbolTable();

        Lexer lexer = new Lexer(reader, reserved, symbols);

        ScopeManager scope = new ScopeManager();

        LexReport lexReport = new LexReport(baseName);
        while (!reader.isEOF()) {
            Token t = lexer.nextToken(scope); // chama o léxico
            lexReport.add(t);
        }

        lexReport.save();
        new SymbolReport(baseName, symbols).save();
    }
}

