package j4;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements TypeEvaluator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8846b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8847a = new d();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        float f3 = dVar.f8850a;
        float f7 = 1.0f - f;
        float f8 = (dVar2.f8850a * f) + (f3 * f7);
        float f9 = dVar.f8851b;
        float f10 = (dVar2.f8851b * f) + (f9 * f7);
        float f11 = dVar.f8852c;
        float f12 = (f * dVar2.f8852c) + (f7 * f11);
        d dVar3 = this.f8847a;
        dVar3.f8850a = f8;
        dVar3.f8851b = f10;
        dVar3.f8852c = f12;
        return dVar3;
    }
}
