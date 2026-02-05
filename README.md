# Agendamento Service — Producer de Eventos (Spring Boot + Kafka)

Este repositório contém o microserviço responsável por receber requisições de agendamento via API REST e publicar eventos no Apache Kafka.

Ele representa o **serviço produtor (producer)** da arquitetura orientada a eventos do projeto.

---

# 🎯 Responsabilidade do serviço

O agendamento-service:

- expõe endpoint REST para criação de agendamentos
- recebe dados via HTTP POST
- gera metadados do evento
- publica o evento no Kafka
- não depende de consumidores ativos para funcionar

---

# 🧱 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Kafka
- Maven
- Apache Kafka
- Docker (infraestrutura externa)

---

# 📌 Pré-requisitos

Antes de rodar o serviço:

- Kafka rodando via Docker Compose
- Projeto de infraestrutura Kafka iniciado

---

# ▶️ Como rodar o projeto — IntelliJ (Windows e Mac)
## 1️⃣ Abrir projeto

Open → selecionar pasta agendamento-service

Aguardar indexação Maven

## 2️⃣ Executar aplicação

Localizar a classe principal:
```
AgendamentoServiceApplication
```


Executar:
```
Run → Run Application
```

Ou botão ▶️ ao lado da classe.

## 3️⃣ Porta padrão
```
http://localhost:8080
```

## 🧪 Testar API — criação de agendamento
Endpoint
```
POST /agendamentos
```

URL
```
http://localhost:8080/agendamentos
```

Body JSON exemplo
```json
{
  "paciente": {
    "nome": "João Silva",
    "email": "joao@email.com"
  },
  "consulta": {
    "clinica": "Clínica Central",
    "medico": "Dra. Maria",
    "especialidade": "Cardiologia",
    "dataHora": "2026-02-10T14:00:00"
  }
}
```

Ferramentas para teste
```
Postman
Insomnia
curl
```

# 📦 Estrutura de pacotes (resumo)

```
controller → endpoints REST
producer → envio Kafka
model → classes de evento
config → configuração Kafka
```

# 🔁 Fluxo de funcionamento
```
Cliente HTTP
↓
Controller REST
↓
Producer Kafka
↓
Topic Kafka
```