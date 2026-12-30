package com.jieli.bluetooth.bean.configuration.function;

import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.interfaces.IDataOp;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FunctionConfiguration implements IDataOp {
    public static final int TYPE_AURCAST = 1;
    public static final int TYPE_TRANSLATION = 3;
    public static final int TYPE_TWS = 2;
    private AuracastFunction auracastFunction;
    private TranslationFunction translationFunction;
    private TwsFunction twsFunction;

    public AuracastFunction getAuracastFunction() {
        return this.auracastFunction;
    }

    public TranslationFunction getTranslationFunction() {
        return this.translationFunction;
    }

    public TwsFunction getTwsFunction() {
        return this.twsFunction;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int length = 0;
        if (bArr != null && bArr.length >= 1) {
            List<LtvData> lTVData = LtvData.parseLTVData(bArr);
            if (lTVData.isEmpty()) {
                return 0;
            }
            for (LtvData ltvData : lTVData) {
                byte[] data = ltvData.toData();
                int type = ltvData.getType();
                if (type == 1) {
                    if (this.auracastFunction == null) {
                        this.auracastFunction = new AuracastFunction();
                    }
                    this.auracastFunction.parseData(data);
                } else if (type == 2) {
                    if (this.twsFunction == null) {
                        this.twsFunction = new TwsFunction();
                    }
                    this.twsFunction.parseData(data);
                } else if (type == 3) {
                    if (this.translationFunction == null) {
                        this.translationFunction = new TranslationFunction();
                    }
                    this.translationFunction.parseData(data);
                }
                length += data.length;
            }
        }
        return length;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            AuracastFunction auracastFunction = this.auracastFunction;
            if (auracastFunction != null) {
                byteArrayOutputStream.write(auracastFunction.toData());
            }
            TwsFunction twsFunction = this.twsFunction;
            if (twsFunction != null) {
                byteArrayOutputStream.write(twsFunction.toData());
            }
            TranslationFunction translationFunction = this.translationFunction;
            if (translationFunction != null) {
                byteArrayOutputStream.write(translationFunction.toData());
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "FunctionConfiguration{auracastFunction=" + this.auracastFunction + ",\ntwsFunction=" + this.twsFunction + ",\ntranslationFunction=" + this.translationFunction + '}';
    }
}
