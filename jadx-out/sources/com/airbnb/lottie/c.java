package com.airbnb.lottie;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g5.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2969a;

    public static c a(Context context) {
        c cVar = new c();
        cVar.f2969a = context;
        return cVar;
    }

    public int b() {
        Configuration configuration = this.f2969a.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600) {
            return 5;
        }
        if (i3 > 960 && i6 > 720) {
            return 5;
        }
        if (i3 > 720 && i6 > 960) {
            return 5;
        }
        if (i3 >= 500) {
            return 4;
        }
        if (i3 > 640 && i6 > 480) {
            return 4;
        }
        if (i3 <= 480 || i6 <= 640) {
            return i3 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int c() {
        Context context = this.f2969a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, e.a.f8347a, R.attr.actionBarStyle, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(13, 0);
        Resources resources = context.getResources();
        if (!context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public void d(Intent intent) {
        this.f2969a.startActivity(intent);
    }

    @Override // g5.v
    public void startActivityForResult(Intent intent, int i3) {
        Activity activityG = g5.u.g(this.f2969a);
        if (activityG != null) {
            activityG.startActivityForResult(intent, i3);
        } else {
            d(intent);
        }
    }
}
