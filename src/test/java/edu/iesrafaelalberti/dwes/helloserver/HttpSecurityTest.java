package edu.iesrafaelalberti.dwes.helloserver;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HttpSecurityTest {

    @LocalServerPort
    private int port;

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    @AfterEach
    void closeClient() {
        client.close();
    }

    @Test
    void addsNoSniffToHtml() throws Exception {
        HttpResponse<String> response = send("GET", "/", "text/html");

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.headers().firstValue("Content-Type").orElse(""))
                .startsWith("text/html");
        assertThat(response.body()).contains("Hola desde el servidor");
        assertNoSniff(response);
    }

    @Test
    void addsNoSniffToApplicationInfo() throws Exception {
        HttpResponse<String> response = send("GET", "/api/info", "application/json");

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.headers().firstValue("Content-Type").orElse(""))
                .startsWith("application/json");
        assertThat(response.body()).contains("\"application\":\"hello-server\"",
                "\"purpose\":\"observe-server-execution\"");
        assertNoSniff(response);
    }

    @Test
    void returnsNotFoundWithoutInternalDetails() throws Exception {
        HttpResponse<String> response = send("GET", "/ruta-inexistente", "application/json");

        assertThat(response.statusCode()).isEqualTo(404);
        assertThat(response.headers().firstValue("Content-Type").orElse(""))
                .startsWith("application/json");
        assertThat(response.body()).contains("\"status\":404", "\"error\":\"Not Found\"",
                "\"path\":\"/ruta-inexistente\"");
        assertNoInternalDetails(response);
        assertNoSniff(response);
    }

    @Test
    void rejectsUnsupportedMethodWithoutInternalDetails() throws Exception {
        HttpResponse<String> response = send("POST", "/api/info", "application/json");

        assertThat(response.statusCode()).isEqualTo(405);
        assertThat(response.headers().firstValue("Allow").orElse("")).contains("GET");
        assertThat(response.headers().firstValue("Content-Type").orElse(""))
                .startsWith("application/json");
        assertThat(response.body()).contains("\"status\":405",
                "\"error\":\"Method Not Allowed\"", "\"path\":\"/api/info\"");
        assertNoInternalDetails(response);
        assertNoSniff(response);
    }

    private HttpResponse<String> send(String method, String path, String accept) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:" + port + path))
                .timeout(Duration.ofSeconds(10))
                .header("Accept", accept)
                .method(method, HttpRequest.BodyPublishers.noBody())
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private void assertNoSniff(HttpResponse<String> response) {
        assertThat(response.headers().firstValue("X-Content-Type-Options"))
                .contains("nosniff");
    }

    private void assertNoInternalDetails(HttpResponse<String> response) {
        assertThat(response.body()).doesNotContain("\"trace\"", "\"exception\"", "\"message\"",
                "edu.iesrafaelalberti", "java.lang.", "HelloController");
    }
}
