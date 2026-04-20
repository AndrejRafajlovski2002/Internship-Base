package org.example.Components;

import lombok.Getter;
import org.example.Model.Component;
import org.example.Model.Page;
import org.example.Service.SectionOverviewService;

import java.util.Objects;

@Getter
public class SectionOverviewComponent extends Component {

    private final String title;
    private final Page sectionRoot;
    private final SectionOverviewService sectionOverviewService;

    public SectionOverviewComponent(String title, Page sectionRoot, SectionOverviewService sectionOverviewService) {
        Objects.requireNonNull(title, "title");
        String normalized = title.strip();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        this.title = normalized;
        this.sectionRoot = Objects.requireNonNull(sectionRoot, "sectionRoot");
        this.sectionOverviewService = Objects.requireNonNull(sectionOverviewService, "sectionOverviewService");
    }

    public int getTotalPageCount() {
        return sectionOverviewService.countPages(sectionRoot);
    }
}
