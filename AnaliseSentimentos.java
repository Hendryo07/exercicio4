import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Produto 3 - Serviço Cognitivo: Análise de Sentimentos (Azure Text Analytics)
 *
 * Pré-requisitos:
 *   1. Criar um recurso "Language" (ou "Text Analytics") no Portal Azure.
 *   2. Copiar o Endpoint e a Key do recurso criado.
 *   3. Substituir AZURE_ENDPOINT e AZURE_KEY abaixo.
 *
 * Compilar:  javac AnaliseSentimentos.java
 * Executar:  java AnaliseSentimentos
 *
 * Documentação oficial:
 *   https://learn.microsoft.com/azure/ai-services/language-service/sentiment-opinion-mining/quickstart
 */
public class AnaliseSentimentos {

    // ---------------------------------------------------------------
    // CONFIGURAÇÃO - substitua com os dados do seu recurso no Azure
    // ---------------------------------------------------------------
    private static final String AZURE_ENDPOINT =
            "https://language-hendryo.cognitiveservices.azure.com";

    private static final String AZURE_KEY =
            "SUA_CHAVE_AQUI";
    // ---------------------------------------------------------------

    private static final String API_PATH =
            "/language/:analyze-text?api-version=2023-04-01";

    public static void main(String[] args) throws Exception {

        // Textos de exemplo para análise
        String[] textos = {
            "Esse filme foi incrível, adorei cada cena!",
            "O atendimento foi péssimo, nunca mais volto.",
            "O produto chegou dentro do prazo, dentro do esperado."
        };

        HttpClient client = HttpClient.newHttpClient();

        System.out.println("=== Análise de Sentimentos - Azure Text Analytics ===\n");

        for (int i = 0; i < textos.length; i++) {
            String texto = textos[i];

            // Monta o JSON no formato esperado pela API
            String requestBody = String.format("""
                {
                  "kind": "SentimentAnalysis",
                  "parameters": {
                    "modelVersion": "latest"
                  },
                  "analysisInput": {
                    "documents": [
                      {
                        "id": "%d",
                        "language": "pt",
                        "text": "%s"
                      }
                    ]
                  }
                }
                """, i + 1, escaparJson(texto));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(AZURE_ENDPOINT + API_PATH))
                    .header("Content-Type", "application/json")
                    .header("Ocp-Apim-Subscription-Key", AZURE_KEY)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Texto: \"" + texto + "\"");
            System.out.println("Status HTTP: " + response.statusCode());

            if (response.statusCode() == 200) {
                String sentimento = extrairSentimento(response.body());
                System.out.println("Sentimento detectado: " + sentimento);
            } else {
                System.out.println("Erro na requisição: " + response.body());
            }

            System.out.println("---------------------------------------------------");
        }
    }

    /**
     * Extrai o valor do campo "sentiment" da resposta JSON da API.
     * Exemplo de trecho da resposta:
     *   "sentiment":"positive"
     */
    private static String extrairSentimento(String json) {
        // Busca o sentimento do documento (campo raiz)
        String chave = "\"sentiment\":\"";
        int inicio = json.indexOf(chave);
        if (inicio == -1) return "Não identificado";
        inicio += chave.length();
        int fim = json.indexOf("\"", inicio);
        if (fim == -1) return "Não identificado";

        String sentimento = json.substring(inicio, fim);

        // Traduz para português
        return switch (sentimento) {
            case "positive" -> "Positivo \uD83D\uDE04";
            case "negative" -> "Negativo \uD83D\uDE1E";
            case "neutral"  -> "Neutro \uD83D\uDE10";
            case "mixed"    -> "Misto \uD83E\uDD14";
            default         -> sentimento;
        };
    }

    /** Escapa aspas duplas dentro de strings para JSON válido. */
    private static String escaparJson(String texto) {
        return texto.replace("\"", "\\\"");
    }
}
