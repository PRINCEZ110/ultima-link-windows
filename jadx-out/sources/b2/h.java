package b2;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f2605a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.u f2606b = a0.u.w(bc.aO, "f", bc.aH, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // b2.f0
    public final Object a(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        aVar.d();
        String strH = null;
        DocumentData$Justification documentData$Justification = DocumentData$Justification.f3007a;
        float fZ = 0.0f;
        float fZ2 = 0.0f;
        float fZ3 = 0.0f;
        float fZ4 = 0.0f;
        DocumentData$Justification documentData$Justification2 = documentData$Justification;
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        boolean zX = true;
        String strH2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (aVar.t()) {
            switch (aVar.R(f2606b)) {
                case 0:
                    strH = aVar.H();
                    break;
                case 1:
                    strH2 = aVar.H();
                    break;
                case 2:
                    fZ = (float) aVar.z();
                    iA3 = iA3;
                    zX = zX;
                    break;
                case 3:
                    PointF pointF3 = pointF;
                    int i3 = iA3;
                    zX = zX;
                    int iA4 = aVar.A();
                    documentData$Justification2 = (iA4 > 2 || iA4 < 0) ? documentData$Justification : DocumentData$Justification.values()[iA4];
                    iA3 = i3;
                    pointF = pointF3;
                    zX = zX;
                    break;
                case 4:
                    iA = aVar.A();
                    break;
                case 5:
                    fZ2 = (float) aVar.z();
                    iA3 = iA3;
                    zX = zX;
                    break;
                case 6:
                    fZ3 = (float) aVar.z();
                    iA3 = iA3;
                    zX = zX;
                    break;
                case 7:
                    iA2 = p.a(aVar);
                    break;
                case 8:
                    iA3 = p.a(aVar);
                    break;
                case 9:
                    fZ4 = (float) aVar.z();
                    iA3 = iA3;
                    zX = zX;
                    break;
                case 10:
                    zX = aVar.x();
                    break;
                case 11:
                    aVar.b();
                    pointF = new PointF(((float) aVar.z()) * f, ((float) aVar.z()) * f);
                    aVar.m();
                    iA3 = iA3;
                    zX = zX;
                    break;
                case 12:
                    aVar.b();
                    pointF2 = new PointF(((float) aVar.z()) * f, ((float) aVar.z()) * f);
                    aVar.m();
                    documentData$Justification = documentData$Justification;
                    pointF = pointF;
                    break;
                default:
                    aVar.S();
                    aVar.T();
                    break;
            }
        }
        aVar.n();
        w1.b bVar = new w1.b();
        bVar.f10705a = strH;
        bVar.f10706b = strH2;
        bVar.f10707c = fZ;
        bVar.f10708d = documentData$Justification2;
        bVar.f10709e = iA;
        bVar.f = fZ2;
        bVar.f10710g = fZ3;
        bVar.f10711h = iA2;
        bVar.f10712i = iA3;
        bVar.f10713j = fZ4;
        bVar.f10714k = zX;
        bVar.f10715l = pointF;
        bVar.m = pointF2;
        return bVar;
    }
}
