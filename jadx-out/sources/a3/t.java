package a3;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzk;

/* JADX INFO: loaded from: classes.dex */
public final class t implements y3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f147e;

    public t(c cVar, int i3, a aVar, long j2, long j5) {
        this.f143a = cVar;
        this.f144b = i3;
        this.f145c = aVar;
        this.f146d = j2;
        this.f147e = j5;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    public static ConnectionTelemetryConfiguration b(o oVar, c3.c cVar, int i3) {
        zzk zzkVar = cVar.f2830u;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar == null ? null : zzkVar.f3485d;
        if (connectionTelemetryConfiguration != null && connectionTelemetryConfiguration.f3435b) {
            int[] iArr = connectionTelemetryConfiguration.f3437d;
            int i6 = 0;
            if (iArr == null) {
                int[] iArr2 = connectionTelemetryConfiguration.f;
                if (iArr2 != null) {
                    while (i6 < iArr2.length) {
                        if (iArr2[i6] != i3) {
                            i6++;
                        }
                    }
                    if (oVar.f134l < connectionTelemetryConfiguration.f3438e) {
                        return connectionTelemetryConfiguration;
                    }
                } else if (oVar.f134l < connectionTelemetryConfiguration.f3438e) {
                    return connectionTelemetryConfiguration;
                }
            } else {
                while (i6 < iArr.length) {
                    if (iArr[i6] != i3) {
                        i6++;
                    } else if (oVar.f134l < connectionTelemetryConfiguration.f3438e) {
                        return connectionTelemetryConfiguration;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088 A[PHI: r10
  0x0088: PHI (r10v4 int) = (r10v0 int), (r10v3 int) binds: [B:38:0x0086, B:48:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // y3.a
    public final void a(y3.b bVar) {
        int i3;
        int i6;
        int i7;
        Exception exc;
        int i8;
        long j2;
        long j5;
        if (this.f143a.b()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) c3.e.b().f2836a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.f3462b) {
                o oVar = (o) this.f143a.f96j.get(this.f145c);
                if (oVar != null) {
                    com.google.android.gms.common.api.c cVar = oVar.f125b;
                    if (cVar instanceof c3.c) {
                        c3.c cVar2 = (c3.c) cVar;
                        int i9 = 0;
                        boolean z4 = this.f146d > 0;
                        int i10 = cVar2.f2825p;
                        int i11 = 100;
                        if (rootTelemetryConfiguration != null) {
                            z4 &= rootTelemetryConfiguration.f3463c;
                            int i12 = rootTelemetryConfiguration.f3464d;
                            int i13 = rootTelemetryConfiguration.f3465e;
                            i3 = rootTelemetryConfiguration.f3461a;
                            if (cVar2.f2830u != null && !cVar2.isConnecting()) {
                                ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(oVar, cVar2, this.f144b);
                                if (connectionTelemetryConfigurationB == null) {
                                    return;
                                }
                                boolean z6 = connectionTelemetryConfigurationB.f3436c && this.f146d > 0;
                                i13 = connectionTelemetryConfigurationB.f3438e;
                                z4 = z6;
                            }
                            i7 = i12;
                            i6 = i13;
                        } else {
                            i3 = 0;
                            i6 = 100;
                            i7 = 5000;
                        }
                        c cVar3 = this.f143a;
                        int iElapsedRealtime = -1;
                        if (bVar.b()) {
                            i8 = 0;
                        } else {
                            y3.j jVar = (y3.j) bVar;
                            if (jVar.f10907d) {
                                i8 = i11;
                                i9 = -1;
                            } else {
                                synchronized (jVar.f10904a) {
                                    exc = jVar.f;
                                }
                                if (exc instanceof ApiException) {
                                    Status statusA = ((ApiException) exc).a();
                                    i11 = statusA.f3400a;
                                    ConnectionResult connectionResult = statusA.f3403d;
                                    if (connectionResult == null) {
                                        i8 = i11;
                                        i9 = -1;
                                    } else {
                                        i9 = connectionResult.f3386b;
                                        i8 = i11;
                                    }
                                } else {
                                    i8 = 101;
                                    i9 = -1;
                                }
                            }
                        }
                        if (z4) {
                            long j6 = this.f146d;
                            long j7 = this.f147e;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j7);
                            j5 = jCurrentTimeMillis;
                            j2 = j6;
                        } else {
                            j2 = 0;
                            j5 = 0;
                        }
                        u uVar = new u(new MethodInvocation(this.f144b, i8, i9, j2, j5, null, null, i10, iElapsedRealtime), i3, i7, i6);
                        p3.e eVar = cVar3.f99n;
                        eVar.sendMessage(eVar.obtainMessage(18, uVar));
                    }
                }
            }
        }
    }
}
