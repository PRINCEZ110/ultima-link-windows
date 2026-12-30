package okio;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static p f9667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f9668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f9669c = {65, Command.COMMAND_LDAC_MODE, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, Command.COMMAND_ONE_DRAG_TWO, 52, 53, 54, 55, 56, 57, Command.COMMAND_AUTO_ANSWER, Command.COMMAND_CLEAR_PAIR_RECORD};

    public static void a(p pVar) {
        if (pVar.f != null || pVar.f9666g != null) {
            throw new IllegalArgumentException();
        }
        if (pVar.f9664d) {
            return;
        }
        synchronized (q.class) {
            try {
                long j2 = f9668b + 8192;
                if (j2 > 65536) {
                    return;
                }
                f9668b = j2;
                pVar.f = f9667a;
                pVar.f9663c = 0;
                pVar.f9662b = 0;
                f9667a = pVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static p b() {
        synchronized (q.class) {
            try {
                p pVar = f9667a;
                if (pVar == null) {
                    return new p();
                }
                f9667a = pVar.f;
                pVar.f = null;
                f9668b -= 8192;
                return pVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
