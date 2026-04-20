package org.example.Components;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import org.example.Model.Component;


@Getter
public class QuoteComponent extends Component {

    @NotBlank(message = "Attribution is required")
    private final String attribution;

    @NotBlank(message = "Body is required")
    private final String body;

    @Pattern(
            regexp = "^(https?://.*)?$",
            message = "sourceUrl must start with http:// or https://"
    )
    private final String sourceUrl;

    public QuoteComponent(String attribution, String body, String sourceUrl) {
        this.attribution = attribution;
        this.body = body;
        this.sourceUrl = sourceUrl;
    }
}