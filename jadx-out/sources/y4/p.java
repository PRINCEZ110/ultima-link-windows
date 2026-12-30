package y4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final l m = new l(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m2.a f10968a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m2.a f10969b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m2.a f10970c = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m2.a f10971d = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f10972e = new a(0.0f);
    public d f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f10973g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f10974h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f10975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f10976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f10977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f10978l;

    public p() {
        int i3 = 0;
        this.f10975i = new f(i3);
        this.f10976j = new f(i3);
        this.f10977k = new f(i3);
        this.f10978l = new f(i3);
    }

    public static n a(Context context, int i3, int i6) {
        return b(context, i3, i6, new a(0));
    }

    public static n b(Context context, int i3, int i6, d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i3);
        if (i6 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i6);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(z3.a.V);
        try {
            int i7 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i8 = typedArrayObtainStyledAttributes.getInt(3, i7);
            int i9 = typedArrayObtainStyledAttributes.getInt(4, i7);
            int i10 = typedArrayObtainStyledAttributes.getInt(2, i7);
            int i11 = typedArrayObtainStyledAttributes.getInt(1, i7);
            d dVarE = e(typedArrayObtainStyledAttributes, 5, dVar);
            d dVarE2 = e(typedArrayObtainStyledAttributes, 8, dVarE);
            d dVarE3 = e(typedArrayObtainStyledAttributes, 9, dVarE);
            d dVarE4 = e(typedArrayObtainStyledAttributes, 7, dVarE);
            d dVarE5 = e(typedArrayObtainStyledAttributes, 6, dVarE);
            n nVar = new n();
            nVar.f10957a = no.nordicsemi.android.support.v18.scanner.b.q(i8);
            nVar.f10961e = dVarE2;
            nVar.f10958b = no.nordicsemi.android.support.v18.scanner.b.q(i9);
            nVar.f = dVarE3;
            nVar.f10959c = no.nordicsemi.android.support.v18.scanner.b.q(i10);
            nVar.f10962g = dVarE4;
            nVar.f10960d = no.nordicsemi.android.support.v18.scanner.b.q(i11);
            nVar.f10963h = dVarE5;
            return nVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static n c(Context context, AttributeSet attributeSet, int i3, int i6, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.G, i3, i6);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, dVar);
    }

    public static n d(Context context, AttributeSet attributeSet, int i3, int i6) {
        return c(context, attributeSet, i3, i6, new a(0));
    }

    public static d e(TypedArray typedArray, int i3, d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        if (typedValuePeekValue != null) {
            int i6 = typedValuePeekValue.type;
            if (i6 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i6 == 6) {
                return new l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    public final boolean f(RectF rectF) {
        boolean z4 = this.f10978l.getClass().equals(f.class) && this.f10976j.getClass().equals(f.class) && this.f10975i.getClass().equals(f.class) && this.f10977k.getClass().equals(f.class);
        float fA = this.f10972e.a(rectF);
        return z4 && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10974h.a(rectF) > fA ? 1 : (this.f10974h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10973g.a(rectF) > fA ? 1 : (this.f10973g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f10969b instanceof m) && (this.f10968a instanceof m) && (this.f10970c instanceof m) && (this.f10971d instanceof m));
    }

    public final n g() {
        n nVar = new n();
        nVar.f10957a = this.f10968a;
        nVar.f10958b = this.f10969b;
        nVar.f10959c = this.f10970c;
        nVar.f10960d = this.f10971d;
        nVar.f10961e = this.f10972e;
        nVar.f = this.f;
        nVar.f10962g = this.f10973g;
        nVar.f10963h = this.f10974h;
        nVar.f10964i = this.f10975i;
        nVar.f10965j = this.f10976j;
        nVar.f10966k = this.f10977k;
        nVar.f10967l = this.f10978l;
        return nVar;
    }

    public final p h(o oVar) {
        n nVarG = g();
        nVarG.f10961e = oVar.a(this.f10972e);
        nVarG.f = oVar.a(this.f);
        nVarG.f10963h = oVar.a(this.f10974h);
        nVarG.f10962g = oVar.a(this.f10973g);
        return nVarG.a();
    }
}
