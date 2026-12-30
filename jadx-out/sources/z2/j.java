package z2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f11154d;

    public j(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f11154d = bArr;
    }

    @Override // z2.i
    public final byte[] h() {
        return this.f11154d;
    }
}
