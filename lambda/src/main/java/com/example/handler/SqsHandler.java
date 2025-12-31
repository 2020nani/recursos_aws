package com.example.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;
import org.jboss.logging.MDC;

import java.util.Map;

public class SqsHandler implements RequestHandler<SQSEvent, Void> {

    private static final Logger LOG = Logger.getLogger(SqsHandler.class);

    @Inject
    UsuarioService service;

    @Inject
    ObjectMapper mapper;
    @Override
    public Void handleRequest(SQSEvent event, Context context) {
        LOG.infof("Mensagem SQS recebida: %s", "teste");
        MDC.put("requestId", context.getAwsRequestId());
        LOG.info(event.getRecords().get(0).getBody());
        try {
            Usuario usuario = mapper.readValue(event.getRecords().get(0).getBody(), Usuario.class);
            service.salvar(usuario);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}