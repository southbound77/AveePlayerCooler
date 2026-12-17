package com.daaw;

/** Vizee extra: AveeCraft's "Audio Provider (AE)", an AudioProvider that starts with AESpectrum.
 *  Only offered while "Extra features" is on, see {@link ElementFactory#getTypeNames()}. */
public class AeAudioProviderElement extends AudioProviderElement {
    @Override
    protected String defaultSource() {
        return AeSpectrumSource.typeName;
    }

    @Override
    public String getTypeName() {
        return "AudioProviderAE";
    }

    @Override
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        propertyGroup.setName("Audio Provider (AE)");
    }
}
