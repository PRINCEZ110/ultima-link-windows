package w1;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DocumentData$Justification f10708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10709e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f10715l;
    public PointF m;

    public final int hashCode() {
        int iOrdinal = ((this.f10708d.ordinal() + (((int) (((this.f10706b.hashCode() + (this.f10705a.hashCode() * 31)) * 31) + this.f10707c)) * 31)) * 31) + this.f10709e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f10711h;
    }
}
