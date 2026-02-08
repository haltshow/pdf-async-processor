# Processador de PDF Assíncrono

Objetivo: receber a request contendo o pdf (documento) que iremos manusear. 
A ideia é pegar o request e jogar em uma fila para que a aplicação faça esse processamento de forma assíncrona. 
Caso a aplicação de processamento estiver offline não tem problema, as informações ficam salvas na fila e quando 
a aplicação voltar ao ar, irá consumir tudo que estava na fila realizando o processamento.
Pode trabalhar com OCR. 
Criar um microsserviço que irá receber o documento de um usuário e vai ter que identificar se o documento vai ter o nome dele. 
(Envio de identidade, CNH e etc…). 
Através de OCR extrair o nome do usuário.

Ferramentas: Kafka ou RabbitMQ para mensagerias. Ou AWS SQS.

Para a parte do OCR.

Trabalhar com Tess4J um wrapper do Tesseract (modelo para fazer OCR para Java ou Python).

Pode usar Google Vision OCR ou Azure OCR.

Pimentinha: trabalhar com dead letter queue (DLQ)



# Linha de raciocinio para resolver o problema:
1. [x] Criar um endpoint para receber o PDF.
2. [x] Receber o PDF e enviar para a fila de mensagens.
3. [x] Criar um consumidor para consumir as mensagens da fila.
4. [ ] O consumidor irá processar o PDF utilizando OCR para extrair o nome do usuário.
5. [ ] Salvar o resultado do processamento em um banco de dados ou enviar para outro serviço.
6. [ ] Implementar uma dead letter queue para lidar com mensagens que não puderam ser processadas