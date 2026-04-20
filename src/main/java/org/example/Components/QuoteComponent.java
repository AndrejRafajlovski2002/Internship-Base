package org.example.Components;

import lombok.Getter;
import org.example.Model.Component;

import java.util.Objects;

@Getter
public class QuoteComponent extends Component {

    private final String attribution;
    private final String body;
    private final String sourceUrl;

    public QuoteComponent(String attribution, String body, String sourceUrl) {
        this.attribution = requireNonBlank(attribution, "attribution");
        this.body = requireNonBlank(body, "body");
        this.sourceUrl = normalizeSourceUrl(sourceUrl);
        if (!this.sourceUrl.isEmpty() && !this.sourceUrl.startsWith("http://") && !this.sourceUrl.startsWith("https://")) {
            throw new IllegalArgumentException("sourceUrl must use http:// or https:// when present");
        }
    }

    private static String requireNonBlank(String value, String field) {
        Objects.requireNonNull(value, field);
        String s = value.strip();
        if (s.isEmpty()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return s;
    }

    private static String normalizeSourceUrl(String sourceUrl) {
        if (sourceUrl == null || sourceUrl.isBlank()) {
            return "";
        }
        return sourceUrl.strip();
    }
}
