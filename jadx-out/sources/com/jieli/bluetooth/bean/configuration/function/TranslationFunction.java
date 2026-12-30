package com.jieli.bluetooth.bean.configuration.function;

import a3.n;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class TranslationFunction extends LtvData {
    public boolean isSupportCallTranslationWithStereo;
    public boolean isSupportTranslation;
    public boolean isUseA2dpPlay;

    public int getFunction() {
        return 3;
    }

    public boolean isSupportCallTranslationWithStereo() {
        return this.isSupportCallTranslationWithStereo;
    }

    public boolean isSupportTranslation() {
        return this.isSupportTranslation;
    }

    public boolean isUseA2dpPlay() {
        return this.isUseA2dpPlay;
    }

    @Override // com.jieli.bluetooth.bean.base.LtvData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] data;
        int data2 = super.parseData(bArr);
        if (data2 <= 0) {
            return data2;
        }
        if (getType() != getFunction() || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        byte b3 = data[0];
        this.isSupportTranslation = CHexConver.checkBitValue(b3, 0);
        this.isUseA2dpPlay = CHexConver.checkBitValue(b3, 1);
        this.isSupportCallTranslationWithStereo = CHexConver.checkBitValue(b3, 2);
        return data2;
    }

    @Override // com.jieli.bluetooth.bean.base.LtvData
    public String toString() {
        StringBuilder sb = new StringBuilder("TranslationFunction{isSupportTranslation=");
        sb.append(this.isSupportTranslation);
        sb.append(", isUseA2dpPlay=");
        sb.append(this.isUseA2dpPlay);
        sb.append(", isSupportCallTranslationWithStereo=");
        return n.n(sb, this.isSupportCallTranslationWithStereo, '}');
    }
}
