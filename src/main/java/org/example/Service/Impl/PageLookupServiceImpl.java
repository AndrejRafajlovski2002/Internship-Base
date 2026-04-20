package org.example.Service.Impl;

import org.example.Model.Page;
import org.example.Service.PageLookupService;

import java.util.Optional;

public class PageLookupServiceImpl implements PageLookupService {
    @Override
    public Optional<Page> findByPath(Page root, String path) {
        if (root == null || path == null || path.isBlank()) {
            return Optional.empty();
        }

        if (path.equals(root.getPath())) {
            return Optional.of(root);
        }

        for (Page child : root.getChildren()) {
            Optional<Page> result = findByPath(child, path);
            if (result.isPresent()) {
                return result;
            }
        }

        return Optional.empty();
    }
}
