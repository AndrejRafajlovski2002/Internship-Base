package org.example.Model;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicLong;

@Getter
public abstract class Component {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private final Long id;

    protected Component() {
        this.id = ID_GENERATOR.getAndIncrement();
    }
}