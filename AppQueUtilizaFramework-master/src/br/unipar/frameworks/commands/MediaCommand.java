package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class MediaCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {

        if (request.getArgs().isEmpty()) {
            return Response.ok("Informe números para calcular a média.");
        }

        double soma = 0;

        try {
            for (String arg : request.getArgs()) {
                soma += Double.parseDouble(arg);
            }

            double media = soma / request.getArgs().size();

            return Response.ok("Média: " + media);

        } catch (NumberFormatException e) {
            return Response.ok("Todos os argumentos devem ser números.");
        }
    }
}