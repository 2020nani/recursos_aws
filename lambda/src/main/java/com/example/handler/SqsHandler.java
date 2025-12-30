package com.example.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import org.jboss.logging.Logger;
import org.jboss.logging.MDC;

public class SqsHandler implements RequestHandler<SQSEvent, Void> {

    private static final Logger LOG = Logger.getLogger(SqsHandler.class);
    @Override
    public Void handleRequest(SQSEvent event, Context context) {
        event.getRecords().forEach(msg -> {
            LOG.infof("Mensagem SQS recebida: %s", msg.getBody());
            MDC.put("requestId", context.getAwsRequestId());
        });
        return null;
    }
}