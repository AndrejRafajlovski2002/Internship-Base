package org.example.Service.Impl;

import org.example.Model.Page;
import org.example.Service.SectionOverviewService;

import java.util.Objects;

public class SectionOverviewServiceImpl implements SectionOverviewService {

    @Override
    public int countPages(Page sectionRoot) {
        Objects.requireNonNull(sectionRoot, "sectionRoot");
        int total = 1;
        for (Page child : sectionRoot.getChildren()) {
            total += countPages(child);
        }
        return total;
    }
}
