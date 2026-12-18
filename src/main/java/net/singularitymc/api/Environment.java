package net.singularitymc.api;

public enum Environment {
    CLIENT,
    SERVER;

    public String id() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }
}