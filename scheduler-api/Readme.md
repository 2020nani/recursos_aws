Criar fila dlq
aws --endpoint-url=http://localhost:4566 sqs create-queue --queue-name send-message-dlq

Criar a fila com dlq e retry 3 vezes
aws --endpoint-url=http://localhost:4566 sqs create-queue \
--queue-name send-message \
--attributes file://redrive.json

pegar arn da fila
aws --endpoint-url=http://localhost:4566 sqs get-queue-attributes \
--queue-url http://localhost:4566/000000000000/send-message \
--attribute-names QueueArn

Criar role
crie um arquivo json nome role-policy.json e coloque o json abaixo
{
"Version": "2012-10-17",
"Statement": [
{
"Effect": "Allow",
"Principal": { "Service": "scheduler.amazonaws.com" },
"Action": "sts:AssumeRole"
}
]
}

aws --endpoint-url=http://localhost:4566 iam create-role \
--role-name EventBridgeInvokeSQSScheduleRole \
--assume-role-policy-document file://role-policy.json

Dar permissão de enviar mensagem na fila:

Crie um arquivo sqs-policy.json

{
"Version": "2012-10-17",
"Statement": [
{
"Effect": "Allow",
"Action": ["sqs:SendMessage"],
"Resource": "arn:aws:sqs:us-east-1:000000000000:send-message"
}
]
}

Attach da policy

aws --endpoint-url=http://localhost:4566 iam put-role-policy \
--role-name EventBridgeInvokeSQSScheduleRole \
--policy-name SQSSendMessagePolicy \
--policy-document file://sqs-policy.json


