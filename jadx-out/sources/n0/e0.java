package n0;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9085e;

    public e0(int i3, Class cls, int i6, int i7, int i8) {
        this.f9085e = i8;
        this.f9091a = i3;
        this.f9094d = cls;
        this.f9093c = i6;
        this.f9092b = i7;
    }

    @Override // n0.g0
    public final Object b(View view) {
        switch (this.f9085e) {
            case 0:
                return Boolean.valueOf(t0.d(view));
            case 1:
                return t0.b(view);
            case 2:
                return v0.a(view);
            default:
                return Boolean.valueOf(t0.c(view));
        }
    }

    @Override // n0.g0
    public final void c(View view, Object obj) {
        switch (this.f9085e) {
            case 0:
                t0.i(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                t0.h(view, (CharSequence) obj);
                break;
            case 2:
                v0.c(view, (CharSequence) obj);
                break;
            default:
                t0.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // n0.g0
    public final boolean e(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f9085e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
