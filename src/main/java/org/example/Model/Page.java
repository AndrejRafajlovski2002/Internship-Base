package org.example.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class Page {

    private Long id;
    private String name;
    private String path;
    private Page parent;
    private List<Page> children;
    private List<Component> components;

    public void addChild(Page child) {
        child.setParent(this);
        this.children.add(child);
        child.updatePath();
    }

    public void addComponent(Component component) {
        this.components.add(component);
    }

    public void updatePath() {
        if (parent == null || parent.getPath() == null) {
            this.path = "/" + name;
        } else {
            this.path = parent.getPath() + "/" + name;
        }
    }
}