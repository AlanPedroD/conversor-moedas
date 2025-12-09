// File: ConversorMoeda.java
import java.io.IOException;
import java.net.URLEncoder;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class ConversorMoeda {

    private static final String API_KEY = System.getenv("EXCHANGE_API_KEY");
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair";

    private static final Gson gson = new Gson();
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final Locale LOCALE_PTBR = new Locale("pt", "BR");
    private static final NumberFormat numberFormatter = NumberFormat.getNumberInstance(LOCALE_PTBR);

    static {
        if (API_KEY == null || API_KEY.isBlank()) {
            System.err.println("ERRO: variável de ambiente EXCHANGE_API_KEY não definida.");
            System.err.println("Defina-a antes de executar, ex (Linux/Mac): export EXCHANGE_API_KEY=suachave");
            System.err.println("Ou (Windows PowerShell): $env:EXCHANGE_API_KEY=\"suachave\"");
            System.exit(1);
        }
        numberFormatter.setMinimumFractionDigits(2);
        numberFormatter.setMaximumFractionDigits(6);
    }

    private static class Option {
        String base;
        String target;
        String label;

        Option(String base, String target, String label) {
            this.base = base;
            this.target = target;
            this.label = label;
        }
    }

    private static final Map<String, Option> opcoes = new HashMap<>();
    static {
        opcoes.put("1", new Option("USD", "ARS", "Dólar ⇒ Peso argentino (USD → ARS)"));
        opcoes.put("2", new Option("ARS", "USD", "Peso argentino ⇒ Dólar (ARS → USD)"));
        opcoes.put("3", new Option("USD", "BRL", "Dólar ⇒ Real brasileiro (USD → BRL)"));
        opcoes.put("4", new Option("BRL", "USD", "Real brasileiro ⇒ Dólar (BRL → USD)"));
        opcoes.put("5", new Option("USD", "COP", "Dólar ⇒ Peso colombiano (USD → COP)"));
        opcoes.put("6", new Option("COP", "USD", "Peso colombiano ⇒ Dólar (COP → USD)"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        String opcao = null;

        while (true) {
            System.out.println(
                    "Seja bem vindo(a) ao conversor de moeda (API):\n" +
                            "Escolha uma opção:\n" +
                            "1) Dólar ⇒ Peso argentino (USD → ARS)\n" +
                            "2) Peso argentino ⇒ Dólar (ARS → USD)\n" +
                            "3) Dólar ⇒ Real brasileiro (USD → BRL)\n" +
                            "4) Real brasileiro ⇒ Dólar (BRL → USD)\n" +
                            "5) Dólar ⇒ Peso colombiano (USD → COP)\n" +
                            "6) Peso colombiano ⇒ Dólar (COP → USD)\n" +
                            "7) Sair\n"
            );

            System.out.print("Opção: ");
            if (!sc.hasNextLine()) break;
            opcao = sc.nextLine().trim();

            if (opcao.equals("7")) {
                System.out.println("Saindo... Obrigado por usar o conversor!");
                break;
            }

            Option escolhido = opcoes.get(opcao);
            if (escolhido == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                continue;
            }

            System.out.printf("Digite o valor em %s que deseja converter para %s: ", escolhido.base, escolhido.target);
            if (!sc.hasNextLine()) {
                System.out.println("\nOperação cancelada.");
                break;
            }
            String raw = sc.nextLine().trim();
            if (raw.isEmpty()) {
                System.out.println("Operação cancelada.\n");
                continue;
            }

            raw = raw.replace(",", ".");
            double valor;
            try {
                valor = Double.parseDouble(raw);
                if (!Double.isFinite(valor)) throw new NumberFormatException("not finite");
            } catch (NumberFormatException ex) {
                System.out.println("Valor inválido. Use apenas números (ex: 12.34).\n");
                continue;
            }

            try {
                JsonObject result = converterPair(escolhido.base, escolhido.target, valor);
                String resultStatus = getAsString(result, "result");
                if ("error".equalsIgnoreCase(resultStatus)) {
                    String errorType = getAsString(result, "error-type");
                    System.out.println("API retornou erro: " + (errorType.isEmpty() ? result.toString() : errorType));
                    continue;
                }

                double taxa = getAsDouble(result, "conversion_rate", Double.NaN);
                double convertido = Double.NaN;
                if (result.has("conversion_result")) {
                    convertido = getAsDouble(result, "conversion_result", Double.NaN);
                } else {
                    convertido = valor * taxa;
                }

                String baseCode = getAsString(result, "base_code");
                String targetCode = getAsString(result, "target_code");
                String updated = getAsString(result, "time_last_update_utc");

                System.out.println("\n------------------------------");
                System.out.println(escolhido.label);
                System.out.printf("Taxa (%s → %s): %s%n", baseCode, targetCode, numberFormatter.format(taxa));
                System.out.printf("Valor inserido: %s %s%n", numberFormatter.format(valor), baseCode);
                System.out.printf("Resultado: %s %s%n", numberFormatter.format(convertido), targetCode);
                System.out.printf("Última atualização: %s%n", (updated.isEmpty() ? "desconhecida" : updated));
                System.out.println("------------------------------\n");

            } catch (Exception e) {
                System.out.println("Ocorreu um erro ao consultar a API: " + e.getMessage());
                System.err.println("Detalhes para depuração:");
                e.printStackTrace();
            }
        }

        sc.close();
    }

    private static JsonObject converterPair(String base, String target, Double amount) throws IOException, InterruptedException {
        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + encode(base) + "/" + encode(target);
        if (amount != null) {
            url += "/" + encode(String.valueOf(amount));
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int status = response.statusCode();
        String body = response.body();

        if (status < 200 || status >= 300) {
            throw new IOException("HTTP " + status + " - resposta: " + (body == null ? "sem corpo" : body));
        }

        JsonObject data = gson.fromJson(body, JsonObject.class);
        return data;
    }

    private static String encode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }

    private static String getAsString(JsonObject obj, String prop) {
        JsonElement el = obj.get(prop);
        if (el == null || el.isJsonNull()) return "";
        return el.getAsString();
    }

    private static double getAsDouble(JsonObject obj, String prop, double fallback) {
        try {
            JsonElement el = obj.get(prop);
            if (el == null || el.isJsonNull()) return fallback;
            return el.getAsDouble();
        } catch (Exception e) {
            return fallback;
        }
    }
}
