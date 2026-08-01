package io.github.nanoforged.api.bootstrap;

import java.net.URLClassLoader;

public interface IModClassloader {
    URLClassLoader getAsURLClassLoader();
    ClassLoader getAsClassLoader();
}