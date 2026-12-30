package androidx.recyclerview.widget;

import com.jieli.bluetooth.constant.ErrorCode;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2108e;

    public final boolean a() {
        int i3;
        int i6;
        int i7;
        int i8 = this.f2104a;
        int i9 = 2;
        if ((i8 & 7) != 0) {
            int i10 = this.f2107d;
            int i11 = this.f2105b;
            if (i10 > i11) {
                i7 = 1;
            } else {
                i7 = i10 == i11 ? 2 : 4;
            }
            if ((i7 & i8) == 0) {
                return false;
            }
        }
        if ((i8 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) != 0) {
            int i12 = this.f2107d;
            int i13 = this.f2106c;
            if (i12 > i13) {
                i6 = 1;
            } else {
                i6 = i12 == i13 ? 2 : 4;
            }
            if (((i6 << 4) & i8) == 0) {
                return false;
            }
        }
        if ((i8 & 1792) != 0) {
            int i14 = this.f2108e;
            int i15 = this.f2105b;
            if (i14 > i15) {
                i3 = 1;
            } else {
                i3 = i14 == i15 ? 2 : 4;
            }
            if (((i3 << 8) & i8) == 0) {
                return false;
            }
        }
        if ((i8 & ErrorCode.SUB_ERR_BROADCAST_NAME) != 0) {
            int i16 = this.f2108e;
            int i17 = this.f2106c;
            if (i16 > i17) {
                i9 = 1;
            } else if (i16 != i17) {
                i9 = 4;
            }
            if ((i8 & (i9 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
