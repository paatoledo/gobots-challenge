# Desafio Técnico — GoBots

Implementação de duas APIs integradas via webhook para processamento de eventos de pedidos.

O projeto simula um fluxo real de marketplace → webhook → receiver com enriquecimento de dados e persistência em banco.

---

## 📌 Visão Geral

O sistema é composto por duas APIs:

### 🛒 Marketplace API
Responsável por:

- Criar pedidos
- Atualizar status
- Registrar webhooks por loja
- Disparar eventos para os webhooks cadastrados

### 📥 Receiver API
Responsável por:

- Receber eventos via webhook
- Buscar dados do pedido na Marketplace API
- Enriquecer o evento com snapshot do pedido
- Garantir idempotência
- Salvar o evento enriquecido no banco

---

## 🧱 Arquitetura


Marketplace API
↓ webhook
Receiver API
↓
PostgreSQL


Fluxo:

1. Pedido é criado na Marketplace
2. Evento é disparado para webhook
3. Receiver recebe evento
4. Receiver busca pedido na Marketplace
5. Receiver salva evento + snapshot no banco

---

## 🧰 Tecnologias

- Kotlin
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker
- Docker Compose

---

## 🚀 Como subir o projeto

### Pré-requisitos

- Docker
- Docker Compose

### Subir tudo


docker-compose up --build


Isso irá subir:

- Marketplace API
- Receiver API
- Banco PostgreSQL

---

## 🔁 Fluxo de Teste Completo

### 1. Registrar webhook

bash
curl -X POST http://localhost:8080/webhooks \
-H "Content-Type: application/json" \
-d '{
"storeId": "store-1",
"callbackUrl": "http://receiver:8081/events"
}'


---

### 2. Criar pedido

bash
curl -X POST http://localhost:8080/orders \
-H "Content-Type: application/json" \
-d '{
"storeId": "store-1"
}'


Resposta:


{
"id": "order-id-gerado",
"storeId": "store-1"
"status": "CREATED"
}


Guarde o orderId.

---

### 3. Atualizar status do pedido

bash
curl -X PATCH http://localhost:8080/orders/{orderId}/status \
-H "Content-Type: application/json" \
-d '{
"status": "PAID"
}'


Isso dispara evento para o Receiver.

---

### 4. Enviar evento para Receiver

postman request POST 'http://localhost:8081/events' \
--header 'Content-Type: application/json' \
--body '{
"eventId": "evt-01",
"event": "order.created",
"orderId": "47465682-6a27-422a-ba93-4c9637c9f724",
"storeId": "Pedido-hoje",
"timestamp": "2026-02-10T11:34:00Z"
}'

### 4. Verificar Receiver

Receiver recebe:

- evento
- busca pedido
- salva snapshot no banco

---

## 🗄️ Validar no Banco

Entrar no container:

bash
docker exec -it postgres psql -U postgres


Selecionar banco:

sql
\c receiver


Consultar eventos:

sql
select * from tb_event;


Você verá:

- eventId
- eventType
- payload enriquecido
- snapshot do pedido

---

## 🔒 Idempotência

O Receiver garante que:

- eventos duplicados não são processados
- eventId é único
- duplicatas retornam HTTP 409

---

## 📦 Estrutura do Projeto


repo/
├ marketplace/
├ receiver/
├ docker-compose.yml
└ README.md


---

## ✅ Escopo Implementado

✔ Criação de pedidos  
✔ Atualização de status  
✔ Webhook por loja  
✔ Envio de eventos  
✔ Receiver com idempotência  
✔ Enriquecimento com snapshot  
✔ Persistência em banco  
✔ Dockerização completa  
✔ README de validação

---

## 🎯 Objetivo

Demonstrar:

- integração entre serviços
- arquitetura baseada em eventos
- idempotência
- persistência confiável
- organização de código
- boas práticas de API

---

## 👨‍💻 Autor

Desafio técnico implementado para avaliação GoBots.