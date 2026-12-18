package net.singularitymc.api.entrypoint;

@FunctionalInterface
public interface ServerModInitializer {
    void onInitializeServer();
}
