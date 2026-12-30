package b2;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class z implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f2644a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.u f2645b = a0.u.w(bc.aL, bc.aK, bc.aI, "o");

    @Override // b2.f0
    public final Object a(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        if (aVar.K() == JsonReader$Token.f3049a) {
            aVar.b();
        }
        aVar.d();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zX = false;
        while (aVar.t()) {
            int iR = aVar.R(f2645b);
            if (iR == 0) {
                zX = aVar.x();
            } else if (iR == 1) {
                arrayListC = p.c(aVar, f);
            } else if (iR == 2) {
                arrayListC2 = p.c(aVar, f);
            } else if (iR != 3) {
                aVar.S();
                aVar.T();
            } else {
                arrayListC3 = p.c(aVar, f);
            }
        }
        aVar.n();
        if (aVar.K() == JsonReader$Token.f3050b) {
            aVar.m();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new y1.k(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 1; i3 < size; i3++) {
            PointF pointF2 = (PointF) arrayListC.get(i3);
            int i6 = i3 - 1;
            arrayList.add(new w1.a(d2.f.a((PointF) arrayListC.get(i6), (PointF) arrayListC3.get(i6)), d2.f.a(pointF2, (PointF) arrayListC2.get(i3)), pointF2));
        }
        if (zX) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i7 = size - 1;
            arrayList.add(new w1.a(d2.f.a((PointF) arrayListC.get(i7), (PointF) arrayListC3.get(i7)), d2.f.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new y1.k(pointF, zX, arrayList);
    }
}
