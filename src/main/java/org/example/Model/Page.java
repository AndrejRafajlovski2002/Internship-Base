package org.example.Model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Getter
public class Page {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private final Long id;
    private final String name;

    private String path;
    private Page parent;

    private final List<Page> children = new ArrayList<>();
    private final List<Component> components = new ArrayList<>();

    public Page(String name) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.name = name;
    }

    public void addChild(Page child) {
        if (child == null) {
            throw new IllegalArgumentException("Child cannot be null");
        }

        child.parent = this;
        this.children.add(child);

        refreshPaths(child);
    }

    private void refreshPaths(Page node) {
        node.updatePath();

        for (Page child : node.children) {
            refreshPaths(child);
        }
    }

    public void addComponent(Component component) {
        this.components.add(component);
    }

    public void updatePath() {
        if (parent == null) {
            this.path = "/" + name;
        } else {
            if (parent.path == null) {
                parent.updatePath();
            }
            this.path = parent.path + "/" + name;
        }
    }
}