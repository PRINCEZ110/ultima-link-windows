package b2;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;

/* JADX INFO: loaded from: classes.dex */
public final class f implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f2598b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f2599c = new f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f2600d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f2601e = new f(3);
    public static final f f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f2602g = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2603a;

    public /* synthetic */ f(int i3) {
        this.f2603a = i3;
    }

    @Override // b2.f0
    public final Object a(com.airbnb.lottie.parser.moshi.a aVar, float f3) {
        switch (this.f2603a) {
            case 0:
                boolean z4 = aVar.K() == JsonReader$Token.f3049a;
                if (z4) {
                    aVar.b();
                }
                double dZ = aVar.z();
                double dZ2 = aVar.z();
                double dZ3 = aVar.z();
                double dZ4 = aVar.K() == JsonReader$Token.f3054g ? aVar.z() : 1.0d;
                if (z4) {
                    aVar.m();
                }
                if (dZ <= 1.0d && dZ2 <= 1.0d && dZ3 <= 1.0d) {
                    dZ *= 255.0d;
                    dZ2 *= 255.0d;
                    dZ3 *= 255.0d;
                    if (dZ4 <= 1.0d) {
                        dZ4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dZ4, (int) dZ, (int) dZ2, (int) dZ3));
            case 1:
                return Float.valueOf(p.d(aVar) * f3);
            case 2:
                return Integer.valueOf(Math.round(p.d(aVar) * f3));
            case 3:
                return p.b(aVar, f3);
            case 4:
                JsonReader$Token jsonReader$TokenK = aVar.K();
                if (jsonReader$TokenK == JsonReader$Token.f3049a) {
                    return p.b(aVar, f3);
                }
                if (jsonReader$TokenK == JsonReader$Token.f3051c) {
                    return p.b(aVar, f3);
                }
                if (jsonReader$TokenK != JsonReader$Token.f3054g) {
                    throw new IllegalArgumentException("Cannot convert json to point. Next token is " + jsonReader$TokenK);
                }
                PointF pointF = new PointF(((float) aVar.z()) * f3, ((float) aVar.z()) * f3);
                while (aVar.t()) {
                    aVar.T();
                }
                return pointF;
            default:
                boolean z6 = aVar.K() == JsonReader$Token.f3049a;
                if (z6) {
                    aVar.b();
                }
                float fZ = (float) aVar.z();
                float fZ2 = (float) aVar.z();
                while (aVar.t()) {
                    aVar.T();
                }
                if (z6) {
                    aVar.m();
                }
                return new e2.c((fZ / 100.0f) * f3, (fZ2 / 100.0f) * f3);
        }
    }
}
