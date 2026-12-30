package p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtendedFloatingActionButton f9805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9806c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2.b f9807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a4.f f9808e;
    public a4.f f;

    public a(ExtendedFloatingActionButton extendedFloatingActionButton, a2.b bVar) {
        this.f9805b = extendedFloatingActionButton;
        this.f9804a = extendedFloatingActionButton.getContext();
        this.f9807d = bVar;
    }

    public AnimatorSet a() {
        a4.f fVar = this.f;
        if (fVar == null) {
            if (this.f9808e == null) {
                this.f9808e = a4.f.b(this.f9804a, c());
            }
            fVar = this.f9808e;
            fVar.getClass();
        }
        return b(fVar);
    }

    public final AnimatorSet b(a4.f fVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = fVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9805b;
        if (zG) {
            arrayList.add(fVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (fVar.g("scale")) {
            arrayList.add(fVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(fVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (fVar.g("width")) {
            arrayList.add(fVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.F));
        }
        if (fVar.g("height")) {
            arrayList.add(fVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.G));
        }
        if (fVar.g("paddingStart")) {
            arrayList.add(fVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.H));
        }
        if (fVar.g("paddingEnd")) {
            arrayList.add(fVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.I));
        }
        if (fVar.g("labelOpacity")) {
            arrayList.add(fVar.d("labelOpacity", extendedFloatingActionButton, new a4.e(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        no.nordicsemi.android.support.v18.scanner.b.Q(animatorSet, arrayList);
        return animatorSet;
    }

    public abstract int c();

    public void d() {
        this.f9807d.f65b = null;
    }

    public abstract void e();

    public abstract void f(Animator animator);

    public abstract void g();

    public abstract boolean h();
}
