/**
 * Selects a {@link java.util.ServiceLoader} provider by name and initializes it from a configuration map. Start with
 * {@link io.descoped.service.provider.api.ProviderConfigurator}.
 */
module io.descoped.service.provider.api {
    // The nullness annotations: needed only to compile this module (static). Not transitive: users compile without
    // JSpecify, and Kotlin reads the annotations from this module's class files.
    requires static org.jspecify;

    exports io.descoped.service.provider.api;
}
