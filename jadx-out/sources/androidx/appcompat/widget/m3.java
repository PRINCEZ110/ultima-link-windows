package androidx.appcompat.widget;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class m3 extends androidx.emoji2.text.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f887a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f888b;

    public m3(EditText editText) {
        this.f888b = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.i
    public void a() {
        switch (this.f887a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f888b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    @Override // androidx.emoji2.text.i
    public final void b() {
        switch (this.f887a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f888b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
            default:
                y0.i.a((EditText) this.f888b.get(), 1);
                break;
        }
    }

    public m3(SwitchCompat switchCompat) {
        this.f888b = new WeakReference(switchCompat);
    }
}
