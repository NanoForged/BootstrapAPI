package io.github.nanoforged.api.bootstrap.capability;

import java.util.Optional;

public interface ICapabilityProvider {
    <T> Optional<T> getCapability(Capability<T> capability);
}