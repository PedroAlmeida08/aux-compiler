package compiler;

import java.io.FileReader;
import java_cup.runtime.Symbol;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("      COMPILADOR COOL - MODE: PARSER     ");
        System.out.println("=========================================");

        // 1. Pede o número ao usuário
        System.out.print("Digite o número do teste que deseja executar (ex: 1): ");
        String input = console.nextLine().trim();

        int testNumber;
        try {
            testNumber = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.err.println("❌ Entrada inválida. O programa espera um número inteiro.");
            return;
        }

        // 2. Constrói o caminho do arquivo automaticamente
        // Ex: se digitou 3, vira "src/test/resources/cool/test3.cl"
        String fileName = "test" + testNumber + ".cl";
        Path inputPath = Paths.get("src", "test", "resources", "cool", fileName);

        // 3. Verifica se o arquivo existe antes de tentar abrir
        if (!Files.exists(inputPath)) {
            System.err.println("❌ Arquivo não encontrado: " + inputPath.toAbsolutePath());
            System.err.println("Verifique se você criou o arquivo " + fileName + " na pasta src/test/resources/cool/");
            return;
        }

        System.out.println("\n-----------------------------------------");
        System.out.println("Lendo arquivo: " + fileName);
        System.out.println("-----------------------------------------");

        try {
            // 4. Inicializa Scanner e Parser
            Lexer scanner = new Lexer(new FileReader(inputPath.toFile()));
            Parser parser = new Parser(scanner);

            System.out.println("Iniciando análise sintática...");

            // 5. Executa a análise
            // Se houver erro fatal, o System.exit(1) do Cool.cup vai encerrar o programa aqui.
            Symbol result = parser.parse();

            System.out.println("\n✅ SUCESSO: O código é válido sintaticamente!");
            System.out.println("-----------------------------------------");

        } catch (Exception e) {
            // Captura erros que não chamam System.exit
            System.err.println("\n❌ FALHA: Erro encontrado durante a execução.");
            e.printStackTrace();
        } finally {
            console.close();
        }
    }
}