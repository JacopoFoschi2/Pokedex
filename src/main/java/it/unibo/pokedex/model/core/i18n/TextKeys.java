package it.unibo.pokedex.model.core.i18n;

/**
 * Provides all currently supported keys of localization.
 * These keys are to be used with {@code getKey()} method of {@link Localization} class.
 */
public enum TextKeys {
    CHARMANDER("charmander"),
    ;

    private final String key;

    TextKeys(final String key) {
        this.key = key;
    }

    /**
     * @return the string associated to the key to make the request to the resource bundle
     */
    public String getKey() {
        return key;
    }
}
