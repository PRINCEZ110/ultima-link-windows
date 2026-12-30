package androidx.room;

import androidx.appcompat.app.u0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2370a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f2372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f2373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2374e;

    public /* synthetic */ g() {
    }

    public String a() {
        com.blankj.utilcode.util.b.j("");
        return "";
    }

    public int[] b() {
        synchronized (this) {
            try {
                if (!this.f2371b) {
                    return null;
                }
                long[] jArr = (long[]) this.f2372c;
                int length = jArr.length;
                int i3 = 0;
                int i6 = 0;
                while (i3 < length) {
                    int i7 = i6 + 1;
                    int i8 = 1;
                    boolean z4 = jArr[i3] > 0;
                    boolean[] zArr = (boolean[]) this.f2373d;
                    if (z4 != zArr[i6]) {
                        int[] iArr = (int[]) this.f2374e;
                        if (!z4) {
                            i8 = 2;
                        }
                        iArr[i6] = i8;
                    } else {
                        ((int[]) this.f2374e)[i6] = 0;
                    }
                    zArr[i6] = z4;
                    i3++;
                    i6 = i7;
                }
                this.f2371b = false;
                return (int[]) ((int[]) this.f2374e).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.f2370a) {
            case 1:
                StringBuilder sb = new StringBuilder("process: ");
                String str = (String) this.f2373d;
                sb.append(str == null ? "" : str.replace(":", "_"));
                String str2 = com.blankj.utilcode.util.e.f3180b;
                sb.append(str2);
                sb.append("logSwitch: true");
                sb.append(str2);
                sb.append("consoleSwitch: true");
                sb.append(str2);
                sb.append("tag: ");
                a();
                sb.append("null");
                sb.append(str2);
                sb.append("headSwitch: true");
                sb.append(str2);
                sb.append("fileSwitch: ");
                sb.append(this.f2371b);
                sb.append(str2);
                sb.append("dir: ");
                sb.append((String) this.f2372c);
                sb.append(str2);
                sb.append("filePrefix: util");
                sb.append(str2);
                sb.append("borderSwitch: true");
                sb.append(str2);
                sb.append("singleTagSwitch: true");
                sb.append(str2);
                sb.append("consoleFilter: ");
                char[] cArr = com.blankj.utilcode.util.e.f3179a;
                sb.append(cArr[0]);
                sb.append(str2);
                sb.append("fileFilter: ");
                sb.append(cArr[0]);
                sb.append(str2);
                sb.append("stackDeep: 1");
                sb.append(str2);
                sb.append("stackOffset: 0");
                sb.append(str2);
                sb.append("saveDays: -1");
                sb.append(str2);
                sb.append("formatter: ");
                sb.append(com.blankj.utilcode.util.e.f);
                sb.append(str2);
                sb.append("fileWriter: null");
                sb.append(str2);
                sb.append("onConsoleOutputListener: null");
                sb.append(str2);
                sb.append("onFileOutputListener: null");
                sb.append(str2);
                sb.append("fileExtraHeader: ");
                sb.append(((u0) this.f2374e).u());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean[], java.io.Serializable] */
    public g(int i3) {
        this.f2372c = new long[i3];
        this.f2373d = new boolean[i3];
        this.f2374e = new int[i3];
    }
}
