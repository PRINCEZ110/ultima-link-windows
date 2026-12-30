package l4;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f8943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8946d;

    public a(Dialog dialog, Rect rect) {
        this.f8943a = dialog;
        this.f8944b = rect.left;
        this.f8945c = rect.top;
        this.f8946d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f8944b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f8945c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i3 = this.f8946d;
            motionEventObtain.setLocation((-i3) - 1, (-i3) - 1);
        }
        view.performClick();
        return this.f8943a.onTouchEvent(motionEventObtain);
    }
}
