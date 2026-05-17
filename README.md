# Exercício 4 – Computação em Nuvem e Serviços Cognitivos (Microsoft Azure)

## Estrutura do repositório

```
Exercicio4/
├── produto2_banco.sql       # Script SQL – Banco PostgreSQL no Azure
├── AnaliseSentimentos.java  # Código Java – Serviço Cognitivo (Análise de Sentimentos)
└── README.md                # Este arquivo
```

---

## Produto 1 – Conta no Azure

- Acesse: https://azure.microsoft.com/pt-br/free/students/
- Use o e-mail `@sga.pucminas.br` para ativar os **$100 USD de crédito** sem precisar de cartão de crédito.
- Salve um print do Portal Azure com seu usuário logado.

---

## Produto 2 – Banco de Dados PostgreSQL no Azure

### Como criar o servidor no Portal Azure

1. No Portal Azure, clique em **"Criar um recurso"**.
2. Pesquise por **"Azure Database for PostgreSQL"** e selecione **Servidor Flexível**.
3. Preencha as configurações (nome do servidor, região, usuário admin, senha).
4. Clique em **Revisar + Criar** e aguarde o provisionamento.
5. Vá em **"Rede"** e permita acesso ao seu IP para conectar externamente.

### Como executar o script SQL

Conecte-se ao banco usando um cliente como **pgAdmin** ou **DBeaver**:

- **Host:** `<nome-do-servidor>.postgres.database.azure.com`
- **Porta:** `5432`
- **Usuário:** `<seu-admin>@<nome-do-servidor>`
- **Banco:** `postgres` (padrão)

Com a conexão ativa, execute o arquivo `produto2_banco.sql` que irá:
1. Criar a tabela `filmes`.
2. Inserir 10 registros de filmes.
3. Executar 3 queries de seleção (SELECT).

### Prints necessários para entrega
- Print das informações do recurso no Portal Azure (nome do servidor + sua conta).
- Print da conexão ativa + resultado de um SELECT.

---

## Produto 3 – Serviço Cognitivo: Análise de Sentimentos

**Serviço utilizado:** Azure AI Language – Text Analytics (Análise de Sentimentos)

### Como criar o recurso no Portal Azure

1. Clique em **"Criar um recurso"**.
2. Pesquise por **"Language"** (Azure AI Language) e clique em **Criar**.
3. Preencha os campos e confirme a criação.
4. Após criado, vá em **"Chaves e Ponto de Extremidade"**.
5. Copie a **Key 1** e o **Endpoint**.

### Como configurar e rodar o código Java

1. Abra `AnaliseSentimentos.java`.
2. Substitua os valores:
   ```java
   private static final String AZURE_ENDPOINT = "https://SEU_RECURSO.cognitiveservices.azure.com";
   private static final String AZURE_KEY       = "SUA_CHAVE_AQUI";
   ```
3. Compile e execute (requer Java 11+):
   ```bash
   javac AnaliseSentimentos.java
   java AnaliseSentimentos
   ```

### Saída esperada no console

```
=== Análise de Sentimentos - Azure Text Analytics ===

Texto: "Esse filme foi incrível, adorei cada cena!"
Status HTTP: 200
Sentimento detectado: Positivo 😄
---------------------------------------------------
Texto: "O atendimento foi péssimo, nunca mais volto."
Status HTTP: 200
Sentimento detectado: Negativo 😞
---------------------------------------------------
Texto: "O produto chegou dentro do prazo, dentro do esperado."
Status HTTP: 200
Sentimento detectado: Neutro 😐
---------------------------------------------------
```

### Print necessário para entrega
- Print do recurso **Azure AI Language** criado no Portal, com seus detalhes visíveis.

---

## Referências

- [Azure Database for PostgreSQL](https://learn.microsoft.com/pt-br/azure/postgresql/)
- [Azure AI Language – Text Analytics](https://learn.microsoft.com/pt-br/azure/ai-services/language-service/sentiment-opinion-mining/quickstart)
- [Azure Cognitive Services](https://azure.microsoft.com/pt-br/products/cognitive-services/)
