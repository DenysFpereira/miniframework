package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class PotenciaCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {

        if (request.getArgs().size() < 2) {
            return Response.ok("Informe dois números: base e expoente.");
        }

        try {
            int base = Integer.parseInt(request.getArgs().get(0));
            int expoente = Integer.parseInt(request.getArgs().get(1));

            if (expoente < 0) {
                return Response.ok("Expoente negativo não é suportado.");
            }

            long resultado = 1;

            for (int i = 0; i < expoente; i++) {
                resultado *= base;
            }

            return Response.ok("Potência de " + base + " elevado a " + expoente + " = " + resultado);

        } catch (NumberFormatException e) {
            return Response.ok("Informe números inteiros válidos.");
        }
    }
}