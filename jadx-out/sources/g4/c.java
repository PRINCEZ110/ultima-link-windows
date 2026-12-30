package g4;

import a0.u;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.search.k;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import y4.e;
import y4.j;
import y4.m;
import y4.n;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final double f8483y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ColorDrawable f8484z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f8485a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f8487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f8488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8489e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f8492i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f8493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f8494k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f8495l;
    public p m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f8496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RippleDrawable f8497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f8498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f8499q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8501s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f8502t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f8503u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8504v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8505w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f8486b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8500r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f8506x = 0.0f;

    static {
        f8484z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public c(MaterialCardView materialCardView, AttributeSet attributeSet, int i3) {
        this.f8485a = materialCardView;
        j jVar = new j(materialCardView.getContext(), attributeSet, i3, R.style.Widget_MaterialComponents_CardView);
        this.f8487c = jVar;
        jVar.k(materialCardView.getContext());
        jVar.p();
        n nVarG = jVar.f10934a.f10917a.g();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, z3.a.f11173h, i3, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            nVarG.b(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.f8488d = new j();
        h(nVarG.a());
        this.f8503u = no.nordicsemi.android.support.v18.scanner.b.g0(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, a4.a.f172a);
        this.f8504v = no.nordicsemi.android.support.v18.scanner.b.f0(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.f8505w = no.nordicsemi.android.support.v18.scanner.b.f0(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(m2.a aVar, float f) {
        if (aVar instanceof m) {
            return (float) ((1.0d - f8483y) * ((double) f));
        }
        if (aVar instanceof e) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        m2.a aVar = this.m.f10968a;
        j jVar = this.f8487c;
        return Math.max(Math.max(b(aVar, jVar.i()), b(this.m.f10969b, jVar.f10934a.f10917a.f.a(jVar.g()))), Math.max(b(this.m.f10970c, jVar.f10934a.f10917a.f10973g.a(jVar.g())), b(this.m.f10971d, jVar.f10934a.f10917a.f10974h.a(jVar.g()))));
    }

    public final LayerDrawable c() {
        if (this.f8497o == null) {
            int[] iArr = w4.a.f10735a;
            this.f8499q = new j(this.m);
            this.f8497o = new RippleDrawable(this.f8494k, null, this.f8499q);
        }
        if (this.f8498p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f8497o, this.f8488d, this.f8493j});
            this.f8498p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f8498p;
    }

    public final b d(Drawable drawable) {
        int iCeil;
        int i3;
        MaterialCardView materialCardView = this.f8485a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f));
            i3 = iCeil2;
        } else {
            iCeil = 0;
            i3 = 0;
        }
        return new b(drawable, iCeil, i3, iCeil, i3);
    }

    public final void e(int i3, int i6) {
        int iCeil;
        int iCeil2;
        int i7;
        int i8;
        if (this.f8498p != null) {
            MaterialCardView materialCardView = this.f8485a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i9 = this.f8490g;
            int i10 = (i9 & 8388613) == 8388613 ? ((i3 - this.f8489e) - this.f) - iCeil2 : this.f8489e;
            int i11 = (i9 & 80) == 80 ? this.f8489e : ((i6 - this.f8489e) - this.f) - iCeil;
            int i12 = (i9 & 8388613) == 8388613 ? this.f8489e : ((i3 - this.f8489e) - this.f) - iCeil2;
            int i13 = (i9 & 80) == 80 ? ((i6 - this.f8489e) - this.f) - iCeil : this.f8489e;
            WeakHashMap weakHashMap = a1.f9068a;
            if (j0.d(materialCardView) == 1) {
                i8 = i12;
                i7 = i10;
            } else {
                i7 = i12;
                i8 = i10;
            }
            this.f8498p.setLayerInset(2, i8, i13, i7, i11);
        }
    }

    public final void f(boolean z4, boolean z6) {
        Drawable drawable = this.f8493j;
        if (drawable != null) {
            if (!z6) {
                drawable.setAlpha(z4 ? 255 : 0);
                this.f8506x = z4 ? 1.0f : 0.0f;
                return;
            }
            float f = z4 ? 1.0f : 0.0f;
            float f3 = z4 ? 1.0f - this.f8506x : this.f8506x;
            ValueAnimator valueAnimator = this.f8502t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f8502t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f8506x, f);
            this.f8502t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new k(3, this));
            this.f8502t.setInterpolator(this.f8503u);
            this.f8502t.setDuration((long) ((z4 ? this.f8504v : this.f8505w) * f3));
            this.f8502t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f8493j = drawableMutate;
            f0.b.h(drawableMutate, this.f8495l);
            f(this.f8485a.f4164j, false);
        } else {
            this.f8493j = f8484z;
        }
        LayerDrawable layerDrawable = this.f8498p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f8493j);
        }
    }

    public final void h(p pVar) {
        this.m = pVar;
        j jVar = this.f8487c;
        jVar.setShapeAppearanceModel(pVar);
        jVar.f10953v = !jVar.f10934a.f10917a.f(jVar.g());
        j jVar2 = this.f8488d;
        if (jVar2 != null) {
            jVar2.setShapeAppearanceModel(pVar);
        }
        j jVar3 = this.f8499q;
        if (jVar3 != null) {
            jVar3.setShapeAppearanceModel(pVar);
        }
    }

    public final boolean i() {
        MaterialCardView materialCardView = this.f8485a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        j jVar = this.f8487c;
        return jVar.f10934a.f10917a.f(jVar.g()) && materialCardView.getUseCompatPadding();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public final void j() {
        float fA;
        MaterialCardView materialCardView = this.f8485a;
        float cardViewRadius = 0.0f;
        if (materialCardView.getPreventCornerOverlap()) {
            j jVar = this.f8487c;
            if (!jVar.f10934a.f10917a.f(jVar.g())) {
                fA = a();
            } else if (i()) {
                fA = a();
            } else {
                fA = 0.0f;
            }
        } else if (i()) {
            fA = a();
        } else {
            fA = 0.0f;
        }
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f8483y) * ((double) materialCardView.getCardViewRadius()));
        }
        int i3 = (int) (fA - cardViewRadius);
        Rect rect = this.f8486b;
        materialCardView.f1038c.set(rect.left + i3, rect.top + i3, rect.right + i3, rect.bottom + i3);
        u uVar = materialCardView.f1040e;
        CardView cardView = (CardView) uVar.f39c;
        if (!cardView.getUseCompatPadding()) {
            uVar.y(0, 0, 0, 0);
            return;
        }
        o.a aVar = (o.a) ((Drawable) uVar.f38b);
        float f = aVar.f9353e;
        float f3 = aVar.f9349a;
        int iCeil = (int) Math.ceil(o.b.a(f, f3, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(o.b.b(f, f3, cardView.getPreventCornerOverlap()));
        uVar.y(iCeil, iCeil2, iCeil, iCeil2);
    }

    public final void k() {
        boolean z4 = this.f8500r;
        MaterialCardView materialCardView = this.f8485a;
        if (!z4) {
            materialCardView.setBackgroundInternal(d(this.f8487c));
        }
        materialCardView.setForeground(d(this.f8492i));
    }
}
