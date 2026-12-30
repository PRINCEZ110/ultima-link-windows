package y4;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class i extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f10917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n4.a f10918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f10919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f10920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f10921e;
    public PorterDuff.Mode f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f10922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10927l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10930p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10931q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Paint.Style f10932r;

    public i(p pVar) {
        this.f10919c = null;
        this.f10920d = null;
        this.f10921e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.f10922g = null;
        this.f10923h = 1.0f;
        this.f10924i = 1.0f;
        this.f10926k = 255;
        this.f10927l = 0.0f;
        this.m = 0.0f;
        this.f10928n = 0;
        this.f10929o = 0;
        this.f10930p = 0;
        this.f10931q = 0;
        this.f10932r = Paint.Style.FILL_AND_STROKE;
        this.f10917a = pVar;
        this.f10918b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        j jVar = new j(this);
        jVar.f10938e = true;
        return jVar;
    }

    public i(i iVar) {
        this.f10919c = null;
        this.f10920d = null;
        this.f10921e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.f10922g = null;
        this.f10923h = 1.0f;
        this.f10924i = 1.0f;
        this.f10926k = 255;
        this.f10927l = 0.0f;
        this.m = 0.0f;
        this.f10928n = 0;
        this.f10929o = 0;
        this.f10930p = 0;
        this.f10931q = 0;
        this.f10932r = Paint.Style.FILL_AND_STROKE;
        this.f10917a = iVar.f10917a;
        this.f10918b = iVar.f10918b;
        this.f10925j = iVar.f10925j;
        this.f10919c = iVar.f10919c;
        this.f10920d = iVar.f10920d;
        this.f = iVar.f;
        this.f10921e = iVar.f10921e;
        this.f10926k = iVar.f10926k;
        this.f10923h = iVar.f10923h;
        this.f10930p = iVar.f10930p;
        this.f10928n = iVar.f10928n;
        this.f10924i = iVar.f10924i;
        this.f10927l = iVar.f10927l;
        this.m = iVar.m;
        this.f10929o = iVar.f10929o;
        this.f10931q = iVar.f10931q;
        this.f10932r = iVar.f10932r;
        if (iVar.f10922g != null) {
            this.f10922g = new Rect(iVar.f10922g);
        }
    }
}
