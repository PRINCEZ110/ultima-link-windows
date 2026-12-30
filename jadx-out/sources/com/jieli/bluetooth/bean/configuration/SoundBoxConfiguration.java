package com.jieli.bluetooth.bean.configuration;

import com.jieli.bluetooth.bean.configuration.function.AuracastFunction;
import com.jieli.bluetooth.bean.configuration.function.FunctionConfiguration;
import com.jieli.bluetooth.bean.configuration.function.TranslationFunction;
import com.jieli.bluetooth.bean.configuration.function.TwsFunction;

/* JADX INFO: loaded from: classes.dex */
public class SoundBoxConfiguration extends DeviceConfiguration {
    private final FunctionConfiguration functionConfiguration;

    public SoundBoxConfiguration() {
        this(0, new byte[0]);
    }

    public FunctionConfiguration getFunctionConfiguration() {
        return this.functionConfiguration;
    }

    public boolean isSupportAuracast() {
        AuracastFunction auracastFunction = this.functionConfiguration.getAuracastFunction();
        return auracastFunction != null && auracastFunction.isSupportAuracast();
    }

    public boolean isSupportAuracastReceiver() {
        AuracastFunction auracastFunction = this.functionConfiguration.getAuracastFunction();
        return auracastFunction != null && auracastFunction.isSupportAuracastReceiver();
    }

    public boolean isSupportAuracastTransmitter() {
        AuracastFunction auracastFunction = this.functionConfiguration.getAuracastFunction();
        return auracastFunction != null && auracastFunction.isSupportAuracastTransmitter();
    }

    public boolean isSupportCallTranslationWithStereo() {
        TranslationFunction translationFunction = this.functionConfiguration.getTranslationFunction();
        return translationFunction != null && translationFunction.isSupportCallTranslationWithStereo();
    }

    public boolean isSupportModifyDeviceName() {
        TwsFunction twsFunction = this.functionConfiguration.getTwsFunction();
        return twsFunction != null && twsFunction.isSupportModifyDeviceName();
    }

    public boolean isSupportTranslation() {
        TranslationFunction translationFunction = this.functionConfiguration.getTranslationFunction();
        return translationFunction != null && translationFunction.isSupportTranslation;
    }

    public boolean isSupportTws() {
        TwsFunction twsFunction = this.functionConfiguration.getTwsFunction();
        return twsFunction != null && twsFunction.isSupportTws();
    }

    public boolean isUseA2dpPlay() {
        TranslationFunction translationFunction = this.functionConfiguration.getTranslationFunction();
        return translationFunction != null && translationFunction.isUseA2dpPlay();
    }

    @Override // com.jieli.bluetooth.bean.configuration.DeviceConfiguration
    public int parsePayload(byte[] bArr) {
        return this.functionConfiguration.parseData(bArr);
    }

    public String toString() {
        return "SoundBoxConfiguration{functionConfiguration=" + this.functionConfiguration + '}';
    }

    public SoundBoxConfiguration(int i3, byte[] bArr) {
        super(2, i3, bArr);
        this.functionConfiguration = new FunctionConfiguration();
        parsePayload(bArr);
    }
}
