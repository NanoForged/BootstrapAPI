package io.github.nanoforged.api.bootstrap;

import io.github.nanoforged.api.bootstrap.capability.ICapabilityProvider;

public interface IBootstrap extends ICapabilityProvider {

    String id();

    boolean isAvailable();

    String getInstallInstructions();

    IModClassloader getModClassLoader();

    IBlackboard getBlackboard();
}
