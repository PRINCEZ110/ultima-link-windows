package s;

import android.util.Log;
import android.view.View;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3.f f9989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f9991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9993e;
    public float f;

    public i0() {
        this.f9991c = new float[3];
        this.f9992d = false;
        this.f = Float.NaN;
    }

    public final float a(float f, long j2, View view, t tVar) {
        float[] fArr = this.f9991c;
        this.f9989a.y(f, fArr);
        boolean z4 = true;
        float f3 = fArr[1];
        if (f3 == 0.0f) {
            this.f9992d = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f)) {
            String str = this.f9990b;
            HashMap map = (HashMap) tVar.f10056a;
            float f7 = Float.NaN;
            if (map.containsKey(view)) {
                HashMap map2 = (HashMap) map.get(view);
                if (map2.containsKey(str)) {
                    float[] fArr2 = (float[]) map2.get(str);
                    if (fArr2.length > 0) {
                        f7 = fArr2[0];
                    }
                }
            }
            this.f = f7;
            if (Float.isNaN(f7)) {
                this.f = 0.0f;
            }
        }
        float f8 = (float) (((((j2 - this.f9993e) * 1.0E-9d) * ((double) f3)) + ((double) this.f)) % 1.0d);
        this.f = f8;
        String str2 = this.f9990b;
        HashMap map3 = (HashMap) tVar.f10056a;
        if (map3.containsKey(view)) {
            HashMap map4 = (HashMap) map3.get(view);
            if (map4.containsKey(str2)) {
                float[] fArrCopyOf = (float[]) map4.get(str2);
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f8;
                map4.put(str2, fArrCopyOf);
            } else {
                map4.put(str2, new float[]{f8});
                map3.put(view, map4);
            }
        } else {
            HashMap map5 = new HashMap();
            map5.put(str2, new float[]{f8});
            map3.put(view, map5);
        }
        this.f9993e = j2;
        float f9 = fArr[0];
        float fSin = (((float) Math.sin(this.f * 6.2831855f)) * f9) + fArr[2];
        if (f9 == 0.0f && f3 == 0.0f) {
            z4 = false;
        }
        this.f9992d = z4;
        return fSin;
    }

    public abstract boolean b(float f, long j2, View view, t tVar);

    public void c(int i3) {
        Log.e("SplineSet", "Error no points added to " + this.f9990b);
    }

    public final String toString() {
        String str = this.f9990b;
        new DecimalFormat("##.##");
        return str;
    }
}
