package com.jieli.bluetooth.impl.rcsp.auracast;

import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import com.jieli.filebrowse.bean.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5407a;

    public /* synthetic */ g(int i3) {
        this.f5407a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5407a) {
            case 0:
                return Long.compare(((AuracastRecord) obj2).getUpdateTime(), ((AuracastRecord) obj).getUpdateTime());
            case 1:
                return Integer.compare(((File) obj).getFileNum(), ((File) obj2).getFileNum());
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    byte b3 = bArr[i3];
                    byte b5 = bArr2[i3];
                    if (b3 != b5) {
                        return b3 - b5;
                    }
                }
                return 0;
            default:
                return ((String) obj).compareTo((String) obj2);
        }
    }
}
