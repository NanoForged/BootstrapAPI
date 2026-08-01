package io.github.nanoforged.api.bootstrap;



/**
 * Global Property BlackBoard, like LaunchWrapper。
 * in NanoForge's Use case, we use it to Bridging LW's Blackboard
 * But most MixinServices Impl also need something similar
 * Basically this is Abstract of Map<String,Object>
 */
public interface IBlackboard {

    void put(String key, Object value);

    <T> T get(String key);

    <T> T get(String key, T defaultValue);

    void remove(String key);

    boolean contains(String key);

    void clear();
}
