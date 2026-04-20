package org.example.Service.Impl;

import org.example.Model.Page;
import org.example.Service.PageLookupService;

import java.util.Optional;

public class PageLookupServiceImpl implements PageLookupService {

    @Override
    public Optional<Page> findByPath(Page root, String path) {
        if (root == null || path == null) {
            return Optional.empty();
        }
        String normalized = path.strip();
        if (normalized.isEmpty()) {
            return Optional.empty();
        }

        if (normalized.equals(root.getPath())) {
            return Optional.of(root);
        }

        for (Page child : root.getChildren()) {
            Optional<Page> found = findByPath(child, normalized);
            if (found.isPresent()) {
                return found;
            }
        }
        return Optional.empty();
    }
}
