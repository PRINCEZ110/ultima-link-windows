package u1;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y1.k f10498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f10499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f10500k;

    public n(List list) {
        super(list);
        this.f10498i = new y1.k();
        this.f10499j = new Path();
    }

    @Override // u1.e
    public final Object g(e2.a aVar, float f) {
        int i3;
        float f3;
        y1.k kVar = (y1.k) aVar.f8399b;
        y1.k kVar2 = (y1.k) aVar.f8400c;
        y1.k kVar3 = this.f10498i;
        ArrayList arrayList = kVar3.f10869a;
        if (kVar3.f10870b == null) {
            kVar3.f10870b = new PointF();
        }
        boolean z4 = kVar.f10871c;
        ArrayList arrayList2 = kVar.f10869a;
        boolean z6 = true;
        kVar3.f10871c = z4 || kVar2.f10871c;
        int size = arrayList2.size();
        ArrayList arrayList3 = kVar2.f10869a;
        if (size != arrayList3.size()) {
            d2.c.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new w1.a());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = kVar.f10870b;
        PointF pointF2 = kVar2.f10870b;
        kVar3.a(d2.f.d(pointF.x, pointF2.x, f), d2.f.d(pointF.y, pointF2.y, f));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            w1.a aVar2 = (w1.a) arrayList2.get(size4);
            w1.a aVar3 = (w1.a) arrayList3.get(size4);
            PointF pointF3 = aVar2.f10702a;
            PointF pointF4 = aVar2.f10703b;
            PointF pointF5 = aVar2.f10704c;
            PointF pointF6 = aVar3.f10702a;
            PointF pointF7 = aVar3.f10703b;
            PointF pointF8 = aVar3.f10704c;
            ((w1.a) arrayList.get(size4)).f10702a.set(d2.f.d(pointF3.x, pointF6.x, f), d2.f.d(pointF3.y, pointF6.y, f));
            ((w1.a) arrayList.get(size4)).f10703b.set(d2.f.d(pointF4.x, pointF7.x, f), d2.f.d(pointF4.y, pointF7.y, f));
            ((w1.a) arrayList.get(size4)).f10704c.set(d2.f.d(pointF5.x, pointF8.x, f), d2.f.d(pointF5.y, pointF8.y, f));
            size4--;
            z6 = z6;
        }
        boolean z7 = z6;
        ArrayList arrayList4 = this.f10500k;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            while (true) {
                ArrayList arrayList5 = kVar3.f10869a;
                if (size5 < 0) {
                    break;
                }
                t1.r rVar = (t1.r) this.f10500k.get(size5);
                rVar.getClass();
                if (arrayList5.size() > 2) {
                    float fFloatValue = ((Float) rVar.f10312b.f()).floatValue();
                    if (fFloatValue != 0.0f) {
                        boolean z8 = kVar3.f10871c;
                        int size6 = arrayList5.size() - 1;
                        int i6 = 0;
                        while (size6 >= 0) {
                            w1.a aVar4 = (w1.a) arrayList5.get(size6);
                            w1.a aVar5 = (w1.a) arrayList5.get(t1.r.d(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z8) ? aVar5.f10704c : kVar3.f10870b;
                            i6 = (((size6 != 0 || z8) ? aVar5.f10703b : pointF9).equals(pointF9) && aVar4.f10702a.equals(pointF9) && !((kVar3.f10871c || size6 != 0 || size6 != arrayList5.size() + (-1)) ? false : z7)) ? i6 + 2 : i6 + 1;
                            size6--;
                        }
                        y1.k kVar4 = rVar.f10313c;
                        if (kVar4 == null || kVar4.f10869a.size() != i6) {
                            ArrayList arrayList6 = new ArrayList(i6);
                            for (int i7 = 0; i7 < i6; i7++) {
                                arrayList6.add(new w1.a());
                            }
                            i3 = 0;
                            rVar.f10313c = new y1.k(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i3 = 0;
                        }
                        y1.k kVar5 = rVar.f10313c;
                        kVar5.f10871c = z8;
                        PointF pointF10 = kVar3.f10870b;
                        kVar5.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = kVar5.f10869a;
                        boolean z9 = kVar3.f10871c;
                        int i8 = i3;
                        int i9 = i8;
                        while (i8 < arrayList5.size()) {
                            w1.a aVar6 = (w1.a) arrayList5.get(i8);
                            w1.a aVar7 = (w1.a) arrayList5.get(t1.r.d(i8 - 1, arrayList5.size()));
                            w1.a aVar8 = (w1.a) arrayList5.get(t1.r.d(i8 - 2, arrayList5.size()));
                            PointF pointF11 = (i8 != 0 || z9) ? aVar7.f10704c : kVar3.f10870b;
                            PointF pointF12 = (i8 != 0 || z9) ? aVar7.f10703b : pointF11;
                            PointF pointF13 = aVar6.f10702a;
                            PointF pointF14 = aVar8.f10704c;
                            int i10 = size5;
                            PointF pointF15 = aVar6.f10704c;
                            ArrayList arrayList8 = arrayList5;
                            boolean z10 = (!kVar3.f10871c && i8 == 0 && i8 == arrayList8.size() + (-1)) ? z7 : false;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z10) {
                                float f7 = pointF11.x;
                                float f8 = f7 - pointF14.x;
                                float f9 = pointF11.y;
                                float f10 = f9 - pointF14.y;
                                float f11 = pointF15.x - f7;
                                float f12 = pointF15.y - f9;
                                f3 = fFloatValue;
                                float fHypot = (float) Math.hypot(f8, f10);
                                float fHypot2 = (float) Math.hypot(f11, f12);
                                float fMin = Math.min(f3 / fHypot, 0.5f);
                                float fMin2 = Math.min(f3 / fHypot2, 0.5f);
                                float f13 = pointF11.x;
                                float fA = a3.n.a(pointF14.x, f13, fMin, f13);
                                float f14 = pointF11.y;
                                float fA2 = a3.n.a(pointF14.y, f14, fMin, f14);
                                float fA3 = a3.n.a(pointF15.x, f13, fMin2, f13);
                                float fA4 = a3.n.a(pointF15.y, f14, fMin2, f14);
                                float f15 = fA - ((fA - f13) * 0.5519f);
                                float f16 = fA2 - ((fA2 - f14) * 0.5519f);
                                float f17 = fA3 - ((fA3 - f13) * 0.5519f);
                                float f18 = fA4 - ((fA4 - f14) * 0.5519f);
                                w1.a aVar9 = (w1.a) arrayList7.get(t1.r.d(i9 - 1, arrayList7.size()));
                                w1.a aVar10 = (w1.a) arrayList7.get(i9);
                                aVar9.f10703b.set(fA, fA2);
                                aVar9.f10704c.set(fA, fA2);
                                if (i8 == 0) {
                                    kVar5.a(fA, fA2);
                                }
                                aVar10.f10702a.set(f15, f16);
                                w1.a aVar11 = (w1.a) arrayList7.get(i9 + 1);
                                aVar10.f10703b.set(f17, f18);
                                aVar10.f10704c.set(fA3, fA4);
                                aVar11.f10702a.set(fA3, fA4);
                                i9 += 2;
                            } else {
                                f3 = fFloatValue;
                                w1.a aVar12 = (w1.a) arrayList7.get(t1.r.d(i9 - 1, arrayList7.size()));
                                w1.a aVar13 = (w1.a) arrayList7.get(i9);
                                PointF pointF16 = aVar7.f10703b;
                                aVar12.f10703b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = aVar7.f10704c;
                                aVar12.f10704c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = aVar6.f10702a;
                                aVar13.f10702a.set(pointF18.x, pointF18.y);
                                i9++;
                            }
                            i8++;
                            size5 = i10;
                            arrayList5 = arrayList8;
                            kVar3 = kVar3;
                            fFloatValue = f3;
                            z9 = z9;
                        }
                        kVar3 = kVar5;
                    }
                }
                size5--;
            }
        }
        Path path = this.f10499j;
        path.reset();
        PointF pointF19 = kVar3.f10870b;
        ArrayList arrayList9 = kVar3.f10869a;
        path.moveTo(pointF19.x, pointF19.y);
        PointF pointF20 = d2.f.f8336a;
        pointF20.set(pointF19.x, pointF19.y);
        for (int i11 = 0; i11 < arrayList9.size(); i11++) {
            w1.a aVar14 = (w1.a) arrayList9.get(i11);
            PointF pointF21 = aVar14.f10702a;
            PointF pointF22 = aVar14.f10703b;
            PointF pointF23 = aVar14.f10704c;
            if (pointF21.equals(pointF20) && pointF22.equals(pointF23)) {
                path.lineTo(pointF23.x, pointF23.y);
            } else {
                path.cubicTo(pointF21.x, pointF21.y, pointF22.x, pointF22.y, pointF23.x, pointF23.y);
            }
            pointF20.set(pointF23.x, pointF23.y);
        }
        if (kVar3.f10871c) {
            path.close();
        }
        return path;
    }
}
