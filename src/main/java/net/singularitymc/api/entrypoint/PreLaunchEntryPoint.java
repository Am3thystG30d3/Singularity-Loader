package net.singularitymc.api.entrypoint;

@FunctionalInterface
public interface PreLaunchEntryPoint {
    void onPreLaunch();
}