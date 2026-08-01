package io.github.nanoforged.api.bootstrap.capability;

import lombok.ToString;

import java.util.Objects;

@ToString
public final class Capability<T> {
    private final Namespace namespace;
    private final String name;
    private final Class<T> type;

    private Capability(Namespace namespace, Class<T> type) {
        this.namespace = Objects.requireNonNull(namespace);
        this.name = namespace.toString();
        this.type = Objects.requireNonNull(type);
    }

    public static <T> Capability<T> of(Namespace namespace, Class<T> type) {
        return new Capability<>(namespace, type);
    }

    public String name() {
        return name;
    }

    public Class<T> type() {
        return type;
    }

    public Namespace namespace() {
        return namespace;
    }

    public int hashCode(){
     return name.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Capability<?> capability) {
            return name.equals(capability.name());
        }
        return false;
    }
}
