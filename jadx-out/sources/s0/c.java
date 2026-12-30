package s0;

import android.graphics.Rect;
import java.util.Comparator;
import o0.h;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10101a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f10102b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f10104d;

    public c(boolean z4, f fVar) {
        this.f10103c = z4;
        this.f10104d = fVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f10104d.getClass();
        Rect rect = this.f10101a;
        ((h) obj).d(rect);
        Rect rect2 = this.f10102b;
        ((h) obj2).d(rect2);
        int i3 = rect.top;
        int i6 = rect2.top;
        if (i3 < i6) {
            return -1;
        }
        if (i3 > i6) {
            return 1;
        }
        int i7 = rect.left;
        int i8 = rect2.left;
        boolean z4 = this.f10103c;
        if (i7 < i8) {
            return z4 ? 1 : -1;
        }
        if (i7 > i8) {
            return z4 ? -1 : 1;
        }
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        if (i9 < i10) {
            return -1;
        }
        if (i9 > i10) {
            return 1;
        }
        int i11 = rect.right;
        int i12 = rect2.right;
        if (i11 < i12) {
            return z4 ? 1 : -1;
        }
        if (i11 > i12) {
            return z4 ? -1 : 1;
        }
        return 0;
    }
}
