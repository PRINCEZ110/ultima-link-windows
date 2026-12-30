package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f271b;

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f8366v);
        this.f271b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f270a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
