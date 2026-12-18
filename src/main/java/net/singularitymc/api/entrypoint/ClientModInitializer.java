package net.singularitymc.api.entrypoint;

@FunctionalInterface
public interface ClientModInitializer {
    void onInitializeClient();
}
