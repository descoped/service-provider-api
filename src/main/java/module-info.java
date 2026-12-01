/**
 * Selects a {@link java.util.ServiceLoader} provider by name and initializes it from a configuration map. Start with
 * {@link io.descoped.service.provider.api.ProviderConfigurator}.
 */
module io.descoped.service.provider.api {
    // The nullness annotations: read by compilers (transitive, so modules that use this one see them), not needed
    // at run time (static).
    requires static transitive org.jspecify;

    exports io.descoped.service.provider.api;
}
