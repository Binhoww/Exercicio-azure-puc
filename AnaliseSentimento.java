import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AnaliseSentimento {

    static final String ENDPOINT = "https://language-puc.cognitiveservices.azure.com/";
    static final String KEY = "2H2MRF8gdj91wHRI25QaBn6ApFBOiX11aEsTpU2Oiaik8VAHc72kJQQJ99CFACZoyfiXJ3w3AAAaACOGLE3b"; 

    public static void main(String[] args) throws Exception {

        String url = ENDPOINT + "language/:analyze-text?api-version=2023-04-01";

        String body = """
        {
            "kind": "SentimentAnalysis",
            "analysisInput": {
                "documents": [
                    {"id": "1", "language": "pt", "text": "Eu adorei esse produto, é incrível!"},
                    {"id": "2", "language": "pt", "text": "Péssima experiência, nunca mais compro."},
                    {"id": "3", "language": "pt", "text": "O produto é razoável, nada especial."}
                ]
            }
        }
        """;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Ocp-Apim-Subscription-Key", KEY)
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body))
            .build();

        HttpResponse<String> response = client.send(request,
            HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());
        System.out.println("Resposta: " + response.body());
    }
}