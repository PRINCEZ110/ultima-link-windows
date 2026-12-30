package v1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f10633d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f10636c;

    public a(Drawable.Callback callback, String str, HashMap map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f10635b = str;
        } else {
            this.f10635b = str.concat("/");
        }
        this.f10636c = map;
        if (callback instanceof View) {
            this.f10634a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f10634a = null;
        }
    }
}
