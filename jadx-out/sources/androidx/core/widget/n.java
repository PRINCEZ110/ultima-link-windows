package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static void a(PopupWindow popupWindow, View view, int i3, int i6, int i7) {
        popupWindow.showAsDropDown(view, i3, i6, i7);
    }
}
