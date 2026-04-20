package org.example.Service;

import org.example.Model.Page;

import java.util.Optional;

public interface PageLookupService {

    Optional<Page> findByPath(Page root, String path);

}
