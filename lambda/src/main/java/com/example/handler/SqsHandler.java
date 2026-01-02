package com.example.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;
import org.jboss.logging.MDC;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

import java.time.Duration;
import java.util.Map;
import java.util.UUID;

public class SqsHandler implements RequestHandler<SQSEvent, Void> {

    private static final Logger LOG = Logger.getLogger(SqsHandler.class);

    @Inject
    UsuarioService service;

    @Inject
    ObjectMapper mapper;

    @Inject
    @RestClient
    ViaCepClient viaCepClient;

    @Inject
    S3StorageService s3StorageService;
    @Override
    public Void handleRequest(SQSEvent event, Context context) {
        LOG.infof("Mensagem SQS recebida: %s", "teste");
        MDC.put("requestId", context.getAwsRequestId());
        LOG.info(event.getRecords().get(0).getBody());
        try {
            UsuarioRequest usuario = mapper.readValue(event.getRecords().get(0).getBody(), UsuarioRequest.class);
            LOG.infof("Buscando endereço do CEP %s", usuario.getCep());

            Endereco endereco = viaCepClient.buscar(usuario.getCep());

            LOG.infof("Endereço encontrado: %s - %s/%s",
                    endereco.getLogradouro(),
                    endereco.getLocalidade(),
                    endereco.getUf());
            String jsonResultado = mapper.writeValueAsString(endereco);

// salva no S3
            String s3Key = "processados/" + UUID.randomUUID() + ".json";
            String s3Url = s3StorageService.salvarJson("meu-bucket", s3Key, jsonResultado);
            service.salvar(usuario, endereco, s3Url);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public String gerarUrlPublica(String bucket, String key) {
        S3Presigner presigner = S3Presigner.create();

        GetObjectPresignRequest presignRequest =
                GetObjectPresignRequest.builder()
                        .signatureDuration(Duration.ofHours(1))
                        .getObjectRequest(r -> r.bucket(bucket).key(key))
                        .build();

        PresignedGetObjectRequest presigned = presigner.presignGetObject(presignRequest);

        return presigned.url().toString();
    }

}