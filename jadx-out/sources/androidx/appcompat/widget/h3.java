package androidx.appcompat.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class h3 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f813e;
    public boolean f;

    public h3(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f813e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f810b = rect3;
        Rect rect4 = new Rect();
        this.f812d = rect4;
        Rect rect5 = new Rect();
        this.f811c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i3 = -scaledTouchSlop;
        rect4.inset(i3, i3);
        rect5.set(rect2);
        this.f809a = view;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean z6;
        int x6 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z7 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z6 = this.f;
                if (z6 && !this.f812d.contains(x6, y6)) {
                    z7 = z6;
                    z4 = false;
                }
            } else if (action != 3) {
                z4 = true;
                z7 = false;
            } else {
                z6 = this.f;
                this.f = false;
            }
            z7 = z6;
            z4 = true;
        } else if (this.f810b.contains(x6, y6)) {
            this.f = true;
            z4 = true;
        } else {
            z4 = true;
            z7 = false;
        }
        if (!z7) {
            return false;
        }
        Rect rect = this.f811c;
        View view = this.f809a;
        if (!z4 || rect.contains(x6, y6)) {
            motionEvent.setLocation(x6 - rect.left, y6 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
