package org.example.Model;

import lombok.AccessLevel;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Getter
public class Page {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private final Long id;
    private final String name;

    private String path;
    private Page parent;

    @Getter(AccessLevel.NONE)
    private final List<Page> children = new ArrayList<>();
    @Getter(AccessLevel.NONE)
    private final List<Component> components = new ArrayList<>();

    public Page(String name) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.name = name;
    }

    public List<Page> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public List<Component> getComponents() {
        return Collections.unmodifiableList(components);
    }

    public void addChild(Page child) {
        if (child == null) {
            throw new IllegalArgumentException("Child cannot be null");
        }
        child.parent = this;
        children.add(child);
        refreshPaths(child);
    }

    public void addComponent(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("Component cannot be null");
        }
        components.add(component);
    }

    private void refreshPaths(Page node) {
        node.updatePath();
        for (Page child : node.children) {
            refreshPaths(child);
        }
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
