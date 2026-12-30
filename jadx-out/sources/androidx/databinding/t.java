package androidx.databinding;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.appcompat.app.u0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1544b;

    public /* synthetic */ t(int i3, Object obj) {
        this.f1543a = i3;
        this.f1544b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x013d  */
    /* JADX WARN: Code duplicated, block: B:41:0x014a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0165  */
    /* JADX WARN: Code duplicated, block: B:48:0x017a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0180 A[LOOP:1: B:46:0x0174->B:50:0x0180, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0198  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        long j5;
        long j6;
        float f;
        float f3;
        float f7;
        w0.e eVar;
        boolean z4;
        ArrayList arrayList;
        ThreadLocal threadLocal;
        w0.a aVar;
        ArrayList arrayList2;
        int iIndexOf;
        int i3;
        int size;
        float f8;
        switch (this.f1543a) {
            case 0:
                ((x) this.f1544b).mRebindRunnable.run();
                return;
            default:
                w0.a aVar2 = (w0.a) ((a2.c) ((u0) this.f1544b).f422b).f68b;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList3 = aVar2.f10670b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i6 = 0;
                while (i6 < arrayList3.size()) {
                    w0.d dVar = (w0.d) arrayList3.get(i6);
                    if (dVar == null) {
                        i6 = i6;
                    } else {
                        p.k kVar = aVar2.f10669a;
                        Long l6 = (Long) kVar.getOrDefault(dVar, null);
                        if (l6 == null) {
                            j5 = dVar.f10687g;
                            if (j5 == 0) {
                                dVar.f10687g = jUptimeMillis;
                                dVar.a(dVar.f10683b);
                                i6 = i6;
                            } else {
                                j6 = jUptimeMillis - j5;
                                dVar.f10687g = jUptimeMillis;
                                if (dVar.m) {
                                    f8 = dVar.f10692l;
                                    if (f8 != Float.MAX_VALUE) {
                                        dVar.f10691k.f10700i = f8;
                                        dVar.f10692l = Float.MAX_VALUE;
                                    }
                                    dVar.f10683b = (float) dVar.f10691k.f10700i;
                                    dVar.f10682a = 0.0f;
                                    dVar.m = false;
                                    f = Float.MAX_VALUE;
                                } else {
                                    i6 = i6;
                                    if (dVar.f10692l != Float.MAX_VALUE) {
                                        w0.e eVar2 = dVar.f10691k;
                                        double d3 = eVar2.f10700i;
                                        long j7 = j6 / 2;
                                        w0.c cVarA = eVar2.a(dVar.f10683b, dVar.f10682a, j7);
                                        w0.e eVar3 = dVar.f10691k;
                                        eVar3.f10700i = dVar.f10692l;
                                        dVar.f10692l = Float.MAX_VALUE;
                                        w0.c cVarA2 = eVar3.a(cVarA.f10674a, cVarA.f10675b, j7);
                                        dVar.f10683b = cVarA2.f10674a;
                                        dVar.f10682a = cVarA2.f10675b;
                                        f = Float.MAX_VALUE;
                                        f3 = -3.4028235E38f;
                                    } else {
                                        f = Float.MAX_VALUE;
                                        f3 = -3.4028235E38f;
                                        w0.c cVarA3 = dVar.f10691k.a(dVar.f10683b, dVar.f10682a, j6);
                                        dVar.f10683b = cVarA3.f10674a;
                                        dVar.f10682a = cVarA3.f10675b;
                                    }
                                    float fMax = Math.max(dVar.f10683b, f3);
                                    dVar.f10683b = fMax;
                                    float fMin = Math.min(fMax, f);
                                    dVar.f10683b = fMin;
                                    f7 = dVar.f10682a;
                                    eVar = dVar.f10691k;
                                    eVar.getClass();
                                    if (Math.abs(f7) < eVar.f10697e) {
                                    }
                                    z4 = false;
                                    float fMin2 = Math.min(dVar.f10683b, f);
                                    dVar.f10683b = fMin2;
                                    float fMax2 = Math.max(fMin2, -3.4028235E38f);
                                    dVar.f10683b = fMax2;
                                    dVar.a(fMax2);
                                    if (z4) {
                                        arrayList = dVar.f10689i;
                                        dVar.f = false;
                                        threadLocal = w0.a.f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new w0.a());
                                        }
                                        aVar = (w0.a) threadLocal.get();
                                        aVar.f10669a.remove(dVar);
                                        arrayList2 = aVar.f10670b;
                                        iIndexOf = arrayList2.indexOf(dVar);
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            aVar.f10673e = true;
                                        }
                                        dVar.f10687g = 0L;
                                        dVar.f10684c = false;
                                        for (i3 = 0; i3 < arrayList.size(); i3++) {
                                            if (arrayList.get(i3) == null) {
                                                arrayList.get(i3).getClass();
                                                throw new ClassCastException();
                                            }
                                        }
                                        for (size = arrayList.size() - 1; size >= 0; size--) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                z4 = true;
                                float fMin3 = Math.min(dVar.f10683b, f);
                                dVar.f10683b = fMin3;
                                float fMax3 = Math.max(fMin3, -3.4028235E38f);
                                dVar.f10683b = fMax3;
                                dVar.a(fMax3);
                                if (z4) {
                                    arrayList = dVar.f10689i;
                                    dVar.f = false;
                                    threadLocal = w0.a.f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new w0.a());
                                    }
                                    aVar = (w0.a) threadLocal.get();
                                    aVar.f10669a.remove(dVar);
                                    arrayList2 = aVar.f10670b;
                                    iIndexOf = arrayList2.indexOf(dVar);
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        aVar.f10673e = true;
                                    }
                                    dVar.f10687g = 0L;
                                    dVar.f10684c = false;
                                    while (i3 < arrayList.size()) {
                                        if (arrayList.get(i3) == null) {
                                            arrayList.get(i3).getClass();
                                            throw new ClassCastException();
                                        }
                                    }
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (l6.longValue() < jUptimeMillis2) {
                            kVar.remove(dVar);
                            j5 = dVar.f10687g;
                            if (j5 == 0) {
                                dVar.f10687g = jUptimeMillis;
                                dVar.a(dVar.f10683b);
                                i6 = i6;
                            } else {
                                j6 = jUptimeMillis - j5;
                                dVar.f10687g = jUptimeMillis;
                                if (dVar.m) {
                                    f8 = dVar.f10692l;
                                    if (f8 != Float.MAX_VALUE) {
                                        dVar.f10691k.f10700i = f8;
                                        dVar.f10692l = Float.MAX_VALUE;
                                    }
                                    dVar.f10683b = (float) dVar.f10691k.f10700i;
                                    dVar.f10682a = 0.0f;
                                    dVar.m = false;
                                    f = Float.MAX_VALUE;
                                } else {
                                    i6 = i6;
                                    if (dVar.f10692l != Float.MAX_VALUE) {
                                        w0.e eVar4 = dVar.f10691k;
                                        double d7 = eVar4.f10700i;
                                        long j8 = j6 / 2;
                                        w0.c cVarA4 = eVar4.a(dVar.f10683b, dVar.f10682a, j8);
                                        w0.e eVar5 = dVar.f10691k;
                                        eVar5.f10700i = dVar.f10692l;
                                        dVar.f10692l = Float.MAX_VALUE;
                                        w0.c cVarA5 = eVar5.a(cVarA4.f10674a, cVarA4.f10675b, j8);
                                        dVar.f10683b = cVarA5.f10674a;
                                        dVar.f10682a = cVarA5.f10675b;
                                        f = Float.MAX_VALUE;
                                        f3 = -3.4028235E38f;
                                    } else {
                                        f = Float.MAX_VALUE;
                                        f3 = -3.4028235E38f;
                                        w0.c cVarA6 = dVar.f10691k.a(dVar.f10683b, dVar.f10682a, j6);
                                        dVar.f10683b = cVarA6.f10674a;
                                        dVar.f10682a = cVarA6.f10675b;
                                    }
                                    float fMax4 = Math.max(dVar.f10683b, f3);
                                    dVar.f10683b = fMax4;
                                    float fMin4 = Math.min(fMax4, f);
                                    dVar.f10683b = fMin4;
                                    f7 = dVar.f10682a;
                                    eVar = dVar.f10691k;
                                    eVar.getClass();
                                    if (Math.abs(f7) < eVar.f10697e || Math.abs(fMin4 - ((float) eVar.f10700i)) >= eVar.f10696d) {
                                        z4 = false;
                                    } else {
                                        dVar.f10683b = (float) dVar.f10691k.f10700i;
                                        dVar.f10682a = 0.0f;
                                    }
                                    float fMin5 = Math.min(dVar.f10683b, f);
                                    dVar.f10683b = fMin5;
                                    float fMax5 = Math.max(fMin5, -3.4028235E38f);
                                    dVar.f10683b = fMax5;
                                    dVar.a(fMax5);
                                    if (z4) {
                                        arrayList = dVar.f10689i;
                                        dVar.f = false;
                                        threadLocal = w0.a.f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new w0.a());
                                        }
                                        aVar = (w0.a) threadLocal.get();
                                        aVar.f10669a.remove(dVar);
                                        arrayList2 = aVar.f10670b;
                                        iIndexOf = arrayList2.indexOf(dVar);
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            aVar.f10673e = true;
                                        }
                                        dVar.f10687g = 0L;
                                        dVar.f10684c = false;
                                        while (i3 < arrayList.size()) {
                                            if (arrayList.get(i3) == null) {
                                                arrayList.get(i3).getClass();
                                                throw new ClassCastException();
                                            }
                                        }
                                        while (size >= 0) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                z4 = true;
                                float fMin6 = Math.min(dVar.f10683b, f);
                                dVar.f10683b = fMin6;
                                float fMax6 = Math.max(fMin6, -3.4028235E38f);
                                dVar.f10683b = fMax6;
                                dVar.a(fMax6);
                                if (z4) {
                                    arrayList = dVar.f10689i;
                                    dVar.f = false;
                                    threadLocal = w0.a.f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new w0.a());
                                    }
                                    aVar = (w0.a) threadLocal.get();
                                    aVar.f10669a.remove(dVar);
                                    arrayList2 = aVar.f10670b;
                                    iIndexOf = arrayList2.indexOf(dVar);
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        aVar.f10673e = true;
                                    }
                                    dVar.f10687g = 0L;
                                    dVar.f10684c = false;
                                    while (i3 < arrayList.size()) {
                                        if (arrayList.get(i3) == null) {
                                            arrayList.get(i3).getClass();
                                            throw new ClassCastException();
                                        }
                                    }
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            i6 = i6;
                        }
                    }
                    i6++;
                }
                if (aVar2.f10673e) {
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (arrayList3.get(size2) == null) {
                            arrayList3.remove(size2);
                        }
                    }
                    aVar2.f10673e = false;
                }
                if (arrayList3.size() > 0) {
                    if (aVar2.f10672d == null) {
                        aVar2.f10672d = new u0(aVar2.f10671c);
                    }
                    u0 u0Var = aVar2.f10672d;
                    ((Choreographer) u0Var.f423c).postFrameCallback((t) u0Var.f424d);
                    return;
                }
                return;
        }
    }
}
