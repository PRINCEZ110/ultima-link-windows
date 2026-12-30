package com.jieli.bluetooth.bean.configuration;

import com.jieli.bluetooth.bean.configuration.function.AuracastFunction;
import com.jieli.bluetooth.bean.configuration.function.FunctionConfiguration;
import com.jieli.bluetooth.bean.configuration.function.TranslationFunction;
import com.jieli.bluetooth.bean.configuration.function.TwsFunction;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class TwsHeadsetConfiguration extends DeviceConfiguration {
    private FunctionConfiguration functionConfiguration;
    private boolean isSupportFunctionConfiguration;
    private boolean isSupportHealthData;
    private boolean isSupportReplaceTone;
    private boolean isSupportTranslation;
    private boolean isUseA2dpPlay;

    public TwsHeadsetConfiguration() {
        this(0, new byte[0]);
    }

    public FunctionConfiguration getFunctionConfiguration() {
        return this.functionConfiguration;
    }

    public boolean isSupportAuracast() {
        FunctionConfiguration functionConfiguration;
        AuracastFunction auracastFunction;
        return this.isSupportFunctionConfiguration && (functionConfiguration = this.functionConfiguration) != null && (auracastFunction = functionConfiguration.getAuracastFunction()) != null && auracastFunction.isSupportAuracast();
    }

    public boolean isSupportAuracastReceiver() {
        FunctionConfiguration functionConfiguration;
        AuracastFunction auracastFunction;
        return this.isSupportFunctionConfiguration && (functionConfiguration = this.functionConfiguration) != null && (auracastFunction = functionConfiguration.getAuracastFunction()) != null && auracastFunction.isSupportAuracastReceiver();
    }

    public boolean isSupportAuracastTransmitter() {
        FunctionConfiguration functionConfiguration;
        AuracastFunction auracastFunction;
        return this.isSupportFunctionConfiguration && (functionConfiguration = this.functionConfiguration) != null && (auracastFunction = functionConfiguration.getAuracastFunction()) != null && auracastFunction.isSupportAuracastTransmitter();
    }

    public boolean isSupportCallTranslationWithStereo() {
        FunctionConfiguration functionConfiguration;
        TranslationFunction translationFunction;
        return this.isSupportFunctionConfiguration && (functionConfiguration = this.functionConfiguration) != null && (translationFunction = functionConfiguration.getTranslationFunction()) != null && translationFunction.isSupportCallTranslationWithStereo();
    }

    public boolean isSupportFunctionConfiguration() {
        return this.isSupportFunctionConfiguration;
    }

    public boolean isSupportHealthData() {
        return this.isSupportHealthData;
    }

    public boolean isSupportModifyDeviceName() {
        FunctionConfiguration functionConfiguration;
        if (!this.isSupportFunctionConfiguration || (functionConfiguration = this.functionConfiguration) == null) {
            return true;
        }
        TwsFunction twsFunction = functionConfiguration.getTwsFunction();
        return twsFunction != null && twsFunction.isSupportModifyDeviceName();
    }

    public boolean isSupportReplaceTone() {
        return this.isSupportReplaceTone;
    }

    public boolean isSupportTranslation() {
        FunctionConfiguration functionConfiguration;
        if (!this.isSupportFunctionConfiguration || (functionConfiguration = this.functionConfiguration) == null) {
            return this.isSupportTranslation;
        }
        TranslationFunction translationFunction = functionConfiguration.getTranslationFunction();
        return translationFunction != null && translationFunction.isSupportTranslation();
    }

    public boolean isSupportTws() {
        FunctionConfiguration functionConfiguration;
        if (!this.isSupportFunctionConfiguration || (functionConfiguration = this.functionConfiguration) == null) {
            return true;
        }
        TwsFunction twsFunction = functionConfiguration.getTwsFunction();
        return twsFunction != null && twsFunction.isSupportTws();
    }

    public boolean isUseA2dpPlay() {
        FunctionConfiguration functionConfiguration;
        if (!this.isSupportFunctionConfiguration || (functionConfiguration = this.functionConfiguration) == null) {
            return this.isUseA2dpPlay;
        }
        TranslationFunction translationFunction = functionConfiguration.getTranslationFunction();
        return translationFunction != null && translationFunction.isUseA2dpPlay();
    }

    @Override // com.jieli.bluetooth.bean.configuration.DeviceConfiguration
    public int parsePayload(byte[] bArr) {
        int iPosition = 0;
        if (bArr != null && bArr.length != 0) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (byteBufferWrap.hasRemaining()) {
                byte b3 = byteBufferWrap.get();
                byteArrayOutputStream.write(b3);
                if (!CHexConver.checkBitValue(b3, 7)) {
                    break;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray.length == 0) {
                return 0;
            }
            byte b5 = byteArray[0];
            this.isSupportReplaceTone = CHexConver.checkBitValue(b5, 0);
            this.isSupportTranslation = CHexConver.checkBitValue(b5, 1);
            this.isUseA2dpPlay = CHexConver.checkBitValue(b5, 2);
            this.isSupportHealthData = CHexConver.checkBitValue(b5, 3);
            this.isSupportFunctionConfiguration = CHexConver.checkBitValue(b5, 4);
            iPosition = byteBufferWrap.position();
            if (this.isSupportFunctionConfiguration && byteBufferWrap.hasRemaining()) {
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr2);
                if (this.functionConfiguration == null) {
                    this.functionConfiguration = new FunctionConfiguration();
                }
                return this.functionConfiguration.parseData(bArr2) + iPosition;
            }
        }
        return iPosition;
    }

    public String toString() {
        return "TwsHeadsetConfiguration{version=" + getVersion() + ", isSupportReplaceTone=" + this.isSupportReplaceTone + ", isSupportTranslation=" + this.isSupportTranslation + ", isUseA2dpPlay=" + this.isUseA2dpPlay + ", isSupportHealthData=" + this.isSupportHealthData + ", isSupportFunctionConfiguration=" + this.isSupportFunctionConfiguration + ",\nfunctionConfiguration=" + this.functionConfiguration + '}';
    }

    public TwsHeadsetConfiguration(int i3, byte[] bArr) {
        super(1, i3, bArr);
        parsePayload(bArr);
    }
}
