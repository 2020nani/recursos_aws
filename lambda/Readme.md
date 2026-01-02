Criar s3 para armazenar zip da lambda

aws --endpoint-url=http://localhost:4566 s3 mb s3://lambda-artifacts

Subir zip para s3

aws --endpoint-url=http://localhost:4566 s3 cp target/function.zip s3://lambda-artifacts/function.zip

Criar Lambda buscando zip s3  (LocalStack)

aws --endpoint-url=http://localhost:4566 lambda create-function \
--function-name processador-sqs \
--runtime java17 \
--handler io.quarkus.amazon.lambda.runtime.QuarkusStreamHandler::handleRequest \
--role arn:aws:iam::000000000000:role/scheduler-role \
--code S3Bucket=lambda-artifacts,S3Key=function.zip \
--timeout 30

Conectar SQS → Lambda (mágica acontece aqui)

aws --endpoint-url=http://localhost:4566 lambda create-event-source-mapping \
--function-name processador-sqs \
--event-source-arn arn:aws:sqs:us-east-1:000000000000:send-message \
--batch-size 10

validar estado da lambda

aws --endpoint-url=http://localhost:4566 lambda get-function \
--function-name processador-sqs

estado vinculo sqs->lambda
aws --endpoint-url=http://localhost:4566 lambda list-event-source-mappings

visualizar logs lambda
aws --endpoint-url=http://localhost:4566 logs describe-log-groups
aws --endpoint-url=http://localhost:4566 logs tail /aws/lambda/processador-sqs --follow

logs localstack
docker logs localstack --tail 100

testar envio lambda manual

aws --endpoint-url=http://localhost:4566 sqs send-message   --queue-url http://localhost:4566/000000000000/send-message   --message-body '{"hello":"world"}'

visualizar log
docker logs localstack --tail 200

aws --endpoint-url=http://localhost:4566 logs tail /aws/lambda/processador-sqs --follow

An error occurred (InternalFailure) when calling the FilterLogEvents operation: Service 'logs' is not enabled. Please check your 'SERVICES' configuration variable.

aws --endpoint-url=http://localhost:4566 sqs get-queue-attributes `
--queue-url http://localhost:4566/000000000000/send-message `
--attribute-names ApproximateNumberOfMessages

aws --endpoint-url=http://localhost:4566 sqs get-queue-attributes --queue-url http://localhost:4566/000000000000/send-message --attribute-names ApproximateNumberOfMessages

Criando PostgreSQL no LocalStack (RDS)

aws --endpoint-url=http://localhost:4566 rds create-db-instance \
--db-instance-identifier quarkus-db \
--engine postgres \
--master-username admin \
--master-user-password admin123 \
--allocated-storage 20 \
--db-instance-class db.t3.micro

criar bucket para adicionar json
aws --endpoint-url=http://localhost:4566 s3 mb s3://endereco-bucket


