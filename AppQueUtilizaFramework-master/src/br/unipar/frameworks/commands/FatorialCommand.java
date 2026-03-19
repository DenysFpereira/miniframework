package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class FatorialCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {

        if (request.getArgs().isEmpty()) {
            return Response.ok("Informe um número para calcular o fatorial.");
        }

        try {
            int numero = Integer.parseInt(request.getArgs().get(0));

            if (numero < 0) {
                return Response.ok("Não existe fatorial de número negativo.");
            }

            long fatorial = 1;

            for (int i = 1; i <= numero; i++) {
                fatorial *= i;
            }

            return Response.ok("Fatorial de " + numero + " = " + fatorial);

        } catch (NumberFormatException e) {
            return Response.ok("Informe um número inteiro válido.");
        }
    }
}