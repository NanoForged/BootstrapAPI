package io.github.nanoforged.api.bootstrap.capability;

public record Namespace(String name, String path){

    public static Namespace of(String name, String path){
        return new Namespace(name, path);
    }

    @Override
    public String toString() {
        return String.format("%s:%s", name, path);
    }
}