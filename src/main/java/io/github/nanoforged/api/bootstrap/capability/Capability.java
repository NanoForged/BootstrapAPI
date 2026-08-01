package io.github.nanoforged.api.bootstrap.capability;

import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Objects;

@ToString
@EqualsAndHashCode
public final class Capability<T> {
    private final Namespace name;
    private final Class<T> type;

    private Capability(Namespace name, Class<T> type) {
        this.name = Objects.requireNonNull(name);
        this.type = Objects.requireNonNull(type);
    }

    public static <T> Capability<T> of(Namespace name, Class<T> type) {
        return new Capability<>(name, type);
    }

    public String name() { return name.toString(); }
    public Class<T> type() { return type; }

}
