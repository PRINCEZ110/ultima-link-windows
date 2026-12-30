package androidx.appcompat.widget;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends f1 {
    @Override // androidx.appcompat.widget.f1, androidx.appcompat.widget.h1
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // androidx.appcompat.widget.h1
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
