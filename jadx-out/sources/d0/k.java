package d0;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8274c;

    public k(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f8272a = colorStateList;
        this.f8273b = configuration;
        this.f8274c = theme == null ? 0 : theme.hashCode();
    }
}
