package b2;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2627a = a0.u.w("x", "y");

    public static int a(com.airbnb.lottie.parser.moshi.a aVar) {
        aVar.b();
        int iZ = (int) (aVar.z() * 255.0d);
        int iZ2 = (int) (aVar.z() * 255.0d);
        int iZ3 = (int) (aVar.z() * 255.0d);
        while (aVar.t()) {
            aVar.T();
        }
        aVar.m();
        return Color.argb(255, iZ, iZ2, iZ3);
    }

    public static PointF b(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        int iOrdinal = aVar.K().ordinal();
        if (iOrdinal == 0) {
            aVar.b();
            float fZ = (float) aVar.z();
            float fZ2 = (float) aVar.z();
            while (aVar.K() != JsonReader$Token.f3050b) {
                aVar.T();
            }
            aVar.m();
            return new PointF(fZ * f, fZ2 * f);
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 6) {
                throw new IllegalArgumentException("Unknown point starts with " + aVar.K());
            }
            float fZ3 = (float) aVar.z();
            float fZ4 = (float) aVar.z();
            while (aVar.t()) {
                aVar.T();
            }
            return new PointF(fZ3 * f, fZ4 * f);
        }
        aVar.d();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (aVar.t()) {
            int iR = aVar.R(f2627a);
            if (iR == 0) {
                fD = d(aVar);
            } else if (iR != 1) {
                aVar.S();
                aVar.T();
            } else {
                fD2 = d(aVar);
            }
        }
        aVar.n();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.K() == JsonReader$Token.f3049a) {
            aVar.b();
            arrayList.add(b(aVar, f));
            aVar.m();
        }
        aVar.m();
        return arrayList;
    }

    public static float d(com.airbnb.lottie.parser.moshi.a aVar) {
        JsonReader$Token jsonReader$TokenK = aVar.K();
        int iOrdinal = jsonReader$TokenK.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 6) {
                return (float) aVar.z();
            }
            throw new IllegalArgumentException("Unknown value for token of type " + jsonReader$TokenK);
        }
        aVar.b();
        float fZ = (float) aVar.z();
        while (aVar.t()) {
            aVar.T();
        }
        aVar.m();
        return fZ;
    }
}
