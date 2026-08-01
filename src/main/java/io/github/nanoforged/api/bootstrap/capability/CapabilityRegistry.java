package io.github.nanoforged.api.bootstrap.capability;

import lombok.experimental.UtilityClass;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@UtilityClass
public class CapabilityRegistry {

    private static final Map<String, Function<ICapabilityProvider, ?>> HANDLERS = new ConcurrentHashMap<>();


    public static <T> void register(Capability<T> capability, Function<ICapabilityProvider, Optional<T>> providerFunction) {
        HANDLERS.put(capability.name(), providerFunction);
    }


    @SuppressWarnings("unchecked")
    public static <T> Optional<T> resolve(Capability<T> capability, ICapabilityProvider provider) {
        Function<ICapabilityProvider, ?> handler = HANDLERS.get(capability.name());
        if (handler != null) {
            return (Optional<T>) handler.apply(provider);
        }
        return Optional.empty();
    }

}
