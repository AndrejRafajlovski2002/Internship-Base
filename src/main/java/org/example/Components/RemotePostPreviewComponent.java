package org.example.Components;

import lombok.Getter;
import org.example.Model.Component;
import org.example.Service.RemotePostPreviewService;

import java.util.Objects;

@Getter
public class RemotePostPreviewComponent extends Component {

    private final RemotePostPreviewService previewService;

    public RemotePostPreviewComponent(RemotePostPreviewService previewService) {
        this.previewService = Objects.requireNonNull(previewService, "previewService");
    }

    public String loadFormattedPreview() {
        return previewService.loadFormattedPreview();
    }
}
