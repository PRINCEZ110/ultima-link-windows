package y0;

import android.text.Editable;
import androidx.emoji2.text.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f10802a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f10803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f10804c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f10804c;
        return cls != null ? new w(cls, charSequence) : super.newEditable(charSequence);
    }
}
