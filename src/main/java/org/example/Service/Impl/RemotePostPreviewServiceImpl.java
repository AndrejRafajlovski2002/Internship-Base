package org.example.Service.Impl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.example.Service.RemotePostPreviewService;
import org.example.exception.RemotePostException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class RemotePostPreviewServiceImpl implements RemotePostPreviewService {

    static final URI DEFAULT_POST_URI = URI.create("https://jsonplaceholder.typicode.com/posts/1");
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);
    private static final int BODY_PREVIEW_LENGTH = 100;

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final URI postUri;

    public RemotePostPreviewServiceImpl() {
        this(DEFAULT_POST_URI, defaultHttpClient(), JsonMapper.builder().build());
    }

    RemotePostPreviewServiceImpl(URI postUri, HttpClient httpClient, ObjectMapper objectMapper) {
        this.postUri = postUri;
        this.httpClient = httpClient;
        this.objectMapper = objectMapper;
    }

    private static HttpClient defaultHttpClient() {
        return HttpClient.newBuilder()
                .connectTimeout(REQUEST_TIMEOUT)
                .build();
    }

    @Override
    public String loadFormattedPreview() {
        PostDto post = parsePost(fetchBody());
        return format(post);
    }

    private String fetchBody() {
        HttpRequest request = HttpRequest.newBuilder(postUri)
                .timeout(REQUEST_TIMEOUT)
                .GET()
                .build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            int status = response.statusCode();
            if (status < 200 || status >= 300) {
                throw new RemotePostException("HTTP " + status);
            }
            return response.body();
        } catch (java.net.http.HttpTimeoutException e) {
            throw new RemotePostException("Request timed out (limit " + REQUEST_TIMEOUT.toSeconds() + "s)", e);
        } catch (IOException e) {
            throw new RemotePostException("HTTP request failed", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RemotePostException("HTTP request interrupted", e);
        }
    }

    private PostDto parsePost(String json) {
        try {
            PostDto post = objectMapper.readValue(json, PostDto.class);
            if (post.userId() == null || post.id() == null || post.title() == null || post.body() == null) {
                throw new RemotePostException("Response missing userId, id, title, or body");
            }
            return post;
        } catch (JsonProcessingException e) {
            throw new RemotePostException("Response is not valid post JSON", e);
        }
    }

    private static String format(PostDto post) {
        String body = post.body();
        String bodyPreview = body.length() > BODY_PREVIEW_LENGTH
                ? body.substring(0, BODY_PREVIEW_LENGTH) + "..."
                : body;

        return "Title: Title: " + post.title()
                + System.lineSeparator()
                + "Body:"
                + System.lineSeparator()
                + bodyPreview
                + System.lineSeparator()
                + "User ID: userId=" + post.userId();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PostDto(
            @JsonProperty("userId") Integer userId,
            @JsonProperty("id") Integer id,
            String title,
            String body
    ) {
    }
}
