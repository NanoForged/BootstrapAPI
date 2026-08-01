package io.github.nanoforged.api.bootstrap.capability;

import lombok.experimental.UtilityClass;

import java.lang.instrument.Instrumentation;

@UtilityClass
public final class CommonCapabilities {

    public static final Capability<Instrumentation> INSTRUMENTATION =
            Capability.of(Namespace.of("agent",Instrumentation.class.getSimpleName().toLowerCase()), Instrumentation.class);

}
