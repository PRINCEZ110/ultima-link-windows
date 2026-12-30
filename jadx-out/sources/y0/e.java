package y0;

import a0.u;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyListener f10811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z2.e f10812b;

    public e(KeyListener keyListener) {
        z2.e eVar = new z2.e(24);
        this.f10811a = keyListener;
        this.f10812b = eVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i3) {
        this.f10811a.clearMetaKeyState(view, editable, i3);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f10811a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i3, KeyEvent keyEvent) {
        boolean zQ;
        boolean z4;
        this.f10812b.getClass();
        if (i3 != 67) {
            zQ = i3 != 112 ? false : u.q(editable, keyEvent, true);
        } else {
            zQ = u.q(editable, keyEvent, false);
        }
        if (zQ) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z4 = true;
        } else {
            z4 = false;
        }
        return z4 || this.f10811a.onKeyDown(view, editable, i3, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f10811a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i3, KeyEvent keyEvent) {
        return this.f10811a.onKeyUp(view, editable, i3, keyEvent);
    }
}
