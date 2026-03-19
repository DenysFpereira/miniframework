import br.unipar.framework.miniframework.Dispatcher;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;
import br.unipar.frameworks.commands.HelloCommand;
import br.unipar.frameworks.commands.SomaCommand;
import br.unipar.frameworks.commands.MediaCommand;
import br.unipar.frameworks.commands.FatorialCommand;
import br.unipar.frameworks.commands.PotenciaCommand;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Dispatcher dispatcher = new Dispatcher();

        dispatcher.register("hello", new HelloCommand());
        dispatcher.register("soma", new SomaCommand());
        dispatcher.register("media", new MediaCommand());
        dispatcher.register("fatorial", new FatorialCommand());
        dispatcher.register("potencia", new PotenciaCommand());

        Scanner scanner = new Scanner(System.in);

        System.out.println("App iniciado!");
        System.out.println("Comandos disponíveis:");
        System.out.println("hello [nome]");
        System.out.println("soma n1 n2");
        System.out.println("media n1 n2 n3 ...");
        System.out.println("fatorial n");
        System.out.println("potencia base expoente");
        System.out.println("Digite 'sair' para encerrar.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if ("sair".equalsIgnoreCase(input)) {
                System.out.println("Encerrando a aplicação. Até logo!");
                break;
            }

            Request request = Request.fromInput(input);
            Response response = dispatcher.dispatch(request);

            System.out.println(response);
        }

        scanner.close();
    }
}