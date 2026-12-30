package d;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8249a;

    public /* synthetic */ a(Object obj) {
        this.f8249a = obj;
    }

    public static a a(int i3, int i6, int i7) {
        return new a(AccessibilityNodeInfo.CollectionInfo.obtain(i3, i6, false, i7));
    }
}
