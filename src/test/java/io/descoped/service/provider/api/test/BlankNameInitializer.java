package io.descoped.service.provider.api.test;

import io.descoped.service.provider.api.ProviderInitializer;
import io.descoped.service.provider.api.ProviderName;

import java.util.Map;

/** Test service with a provider whose @ProviderName is blank. */
public interface BlankNameInitializer extends ProviderInitializer<String> {

    @ProviderName(" ")
    final class Blank implements BlankNameInitializer {
        public Blank() {
            // ServiceLoader needs a public no-argument constructor
        }

        @Override
        public String initialize(Map<String, String> configuration) {
            return "blank";
        }
    }
}
