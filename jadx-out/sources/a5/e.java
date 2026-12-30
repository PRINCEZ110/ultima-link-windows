package a5;

import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f192b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f193a;

    public e() {
        this.f193a = new Object();
        new Handler(Looper.getMainLooper(), new d(this));
    }

    public static e a(int i3, int i6, int i7, int i8, boolean z4, boolean z6) {
        return new e(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, i6, i7, i8, z4, z6));
    }

    public e(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f193a = collectionItemInfo;
    }
}
